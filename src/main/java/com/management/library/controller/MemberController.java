package com.management.library.controller;

import com.management.library.dto.BorrowResponse;
import com.management.library.dto.MemberRequest;
import com.management.library.dto.MemberResponse;
import com.management.library.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @PostMapping
    public ResponseEntity<MemberResponse> createMember(@RequestBody MemberRequest request)
            throws Exception {
        MemberResponse response = memberService.createMember(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<MemberResponse>> getAllMembers()
            throws Exception {
        return ResponseEntity.ok(memberService.getAllMembers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberResponse> getMemberById(@PathVariable Long id)
            throws Exception {
        return ResponseEntity.ok(memberService.getMemberById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MemberResponse> updateMember(@PathVariable Long id, @RequestBody MemberRequest request)
            throws Exception {
        return ResponseEntity.ok(memberService.updateMember(id,request));
    }

    @GetMapping("/{id}/borrows")
    public ResponseEntity<List<BorrowResponse>> getMemberBorrowHistory(@PathVariable Long id)
            throws Exception {
        return ResponseEntity.ok(memberService.getBorrowHistory(id));
    }

}
