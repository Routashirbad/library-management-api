package com.management.library.service;

import com.management.library.dto.BorrowRequest;
import com.management.library.dto.BorrowResponse;
import com.management.library.entity.Book;
import com.management.library.entity.BorrowRecord;
import com.management.library.entity.BorrowStatus;
import com.management.library.entity.Member;
import com.management.library.repository.BookRepository;
import com.management.library.repository.BorrowRecordRepository;
import com.management.library.repository.MemberRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BorrowServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private MemberRepository memberRepository;

    @Mock
    private BorrowRecordRepository borrowRecordRepository;

    @InjectMocks
    private BorrowService borrowService;


    @Test
    void returnBookTest() throws Exception {

        Book book = new Book();
        Member member = new Member();
        member.setName("Ash");
        BorrowRecord record = new BorrowRecord();

        record.setBook(book);
        record.setMember(member);

        when(borrowRecordRepository.findById(1L)).thenReturn(Optional.of(record));
        BorrowResponse response = borrowService.returnBook(1L);

        assertEquals(BorrowStatus.RETURNED, response.getStatus());
    }
}