package com.management.library.service;

import com.management.library.dto.BorrowResponse;
import com.management.library.dto.MemberRequest;
import com.management.library.dto.MemberResponse;
import com.management.library.entity.BorrowRecord;
import com.management.library.entity.Member;
import com.management.library.repository.BorrowRecordRepository;
import com.management.library.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MemberService {

    public final MemberRepository memberRepository;
    public final BorrowRecordRepository borrowRecordRepository;

    public MemberService(MemberRepository memberRepository, BorrowRecordRepository borrowRecordRepository) {
        this.memberRepository = memberRepository;
        this.borrowRecordRepository = borrowRecordRepository;
    }

    public MemberResponse createMember(MemberRequest request) throws Exception {

        String name = request.getName();
        String email = request.getEmail();
        String phone = request.getPhone();

        if(name == null || name.isBlank()){
            throw new Exception("Name cannot be null");
        }
        if(email == null || email.isBlank()){
            throw new Exception("Email cannot be null");
        }

        Member member = new Member();
        member.setName(name);
        member.setEmail(email);
        member.setPhone(phone);

        Member savedMember = memberRepository.save(member);

        MemberResponse response = new MemberResponse();
        response.setId(savedMember.getId());
        response.setName(savedMember.getName());
        response.setEmail(savedMember.getEmail());
        response.setPhone(savedMember.getPhone());

        return response;
    }

    public List<MemberResponse> getAllMembers() {

        List<Member> members = memberRepository.findAll();
        List<MemberResponse> responseList = new ArrayList<>();

        for(Member member : members){
            MemberResponse response = new MemberResponse();
            response.setId(member.getId());
            response.setName(member.getName());
            response.setEmail(member.getEmail());
            response.setPhone(member.getPhone());
            responseList.add(response);
        }

        return responseList;
    }

    public MemberResponse getMemberById(Long id) throws Exception {

        Member member = memberRepository.findById(id).orElseThrow(() -> new Exception("Member not found"));

        MemberResponse response = new MemberResponse();
        response.setId(member.getId());
        response.setName(member.getName());
        response.setEmail(member.getEmail());
        response.setPhone(member.getPhone());

        return response;
    }

    public MemberResponse updateMember(Long id, MemberRequest request)
            throws Exception {

        Member member = memberRepository.findById(id)
                        .orElseThrow(() -> new Exception("Member not found"));

        String name = request.getName();
        String email = request.getEmail();
        String phone = request.getPhone();

        if(name == null || name.isBlank()){
            throw new Exception("Name cannot be null");
        }
        if(email == null || email.isBlank()){
            throw new Exception("Email cannot be null");
        }

        member.setName(name);
        member.setEmail(email);
        member.setPhone(phone);

        Member updatedMember = memberRepository.save(member);
        MemberResponse response = new MemberResponse();
        response.setId(updatedMember.getId());
        response.setName(updatedMember.getName());
        response.setEmail(updatedMember.getEmail());
        response.setPhone(updatedMember.getPhone());

        return response;
    }

    public List<BorrowResponse> getBorrowHistory(Long memberId) throws Exception {

        Member member = memberRepository.findById(memberId).orElseThrow(() ->
                                new Exception("Member not found"));

        List<BorrowRecord> records = borrowRecordRepository.findByMemberId(memberId);
        List<BorrowResponse> responseList = new ArrayList<>();

        for(BorrowRecord record : records){
            BorrowResponse response = new BorrowResponse();
            response.setId(record.getId());
            response.setBookTitle(record.getBook().getTitle());
            response.setBorrowedAt(record.getBorrowedAt());
            response.setDueDate(record.getDueDate());
            response.setReturnedAt(record.getReturnedAt());
            response.setStatus(record.getStatus());
            responseList.add(response);
        }

        return responseList;
    }

}
