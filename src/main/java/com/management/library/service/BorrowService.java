package com.management.library.service;

import com.management.library.dto.BorrowRequest;
import com.management.library.dto.BorrowResponse;
import com.management.library.entity.Book;
import com.management.library.entity.BorrowRecord;
import com.management.library.entity.BorrowStatus;
import com.management.library.entity.Member;
import com.management.library.exception.BadRequestException;
import com.management.library.exception.ResourceNotFoundException;
import com.management.library.repository.BookRepository;
import com.management.library.repository.BorrowRecordRepository;
import com.management.library.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BorrowService {

    public final BookRepository bookRepository;
    public final MemberRepository memberRepository;
    public final BorrowRecordRepository borrowRecordRepository;

    public BorrowService(BookRepository bookRepository, MemberRepository memberRepository, BorrowRecordRepository borrowRecordRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.borrowRecordRepository = borrowRecordRepository;
    }

    @Value("${library.loan-period-days}")
    private Integer loanPeriodDays;
    @Value("${library.max-active-borrows-per-member}")
    private Integer maxActiveBorrowsPerMember;

    public BorrowResponse borrowBook(BorrowRequest request) throws Exception {

        Long bookId = request.getBookId();
        Long memberId = request.getMemberId();

        Book book = bookRepository.findById(bookId).orElseThrow(() ->
                                new Exception("Book not found"));
        Member member = memberRepository.findById(memberId).orElseThrow(() ->
                                new Exception("Member not found"));

        if(!book.getAvailable()){
            throw new BadRequestException("Book already borrowed");
        }
        long activeBorrows = borrowRecordRepository.countByMemberIdAndStatus(memberId, BorrowStatus.ACTIVE);

        if(activeBorrows >= maxActiveBorrowsPerMember){
            throw new BadRequestException("Maximum borrow limit reached");
        }

        BorrowRecord record = new BorrowRecord();

        record.setBook(book);
        record.setMember(member);
        record.setBorrowedAt(LocalDate.now());
        record.setDueDate(LocalDate.now().plusDays(loanPeriodDays));
        record.setStatus(BorrowStatus.ACTIVE);

        book.setAvailable(false);
        borrowRecordRepository.save(record);
        bookRepository.save(book);

        BorrowResponse response = new BorrowResponse();

        response.setId(record.getId());
        response.setBookTitle(book.getTitle());
        response.setMemberName(member.getName());
        response.setBorrowedAt(record.getBorrowedAt());
        response.setDueDate(record.getDueDate());
        response.setStatus(record.getStatus());

        return response;
    }

    public BorrowResponse returnBook(Long borrowId) throws Exception {

        BorrowRecord record = borrowRecordRepository.findById(borrowId).orElseThrow(() ->
                                new ResourceNotFoundException("Borrow record not found"));

        Book book = record.getBook();
        record.setReturnedAt(LocalDate.now());
        record.setStatus(BorrowStatus.RETURNED);
        book.setAvailable(true);

        borrowRecordRepository.save(record);
        bookRepository.save(book);

        BorrowResponse response = new BorrowResponse();
        response.setId(record.getId());
        response.setBookTitle(book.getTitle());
        response.setMemberName(record.getMember().getName());
        response.setBorrowedAt(record.getBorrowedAt());
        response.setDueDate(record.getDueDate());
        response.setReturnedAt(record.getReturnedAt());
        response.setStatus(record.getStatus());

        return response;
    }

}
