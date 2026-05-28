package com.management.library.service;

import com.management.library.dto.MemberResponse;
import com.management.library.entity.Member;
import com.management.library.repository.MemberRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MemberServiceTest {

    @Mock
    private MemberRepository memberRepository;

    @InjectMocks
    private MemberService memberService;

    @Test
    void getMemberByIdTest() throws Exception {

        Member member = new Member();
        member.setId(1L);
        member.setName("Ash");

        when(memberRepository.findById(1L)).thenReturn(Optional.of(member));
        MemberResponse response = memberService.getMemberById(1L);

        assertEquals("Ash",response.getName());
    }
}
