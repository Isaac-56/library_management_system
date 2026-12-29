package com.site.member_service.service;

import com.site.member_service.dto.MemberRequest;
import com.site.member_service.model.Member;
import com.site.member_service.repository.MemberRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MemberServiceTest {

    private MemberRepository memberRepository;
    private MemberService memberService;
    private Member member;
    private MemberRequest request;

    @BeforeEach
    void setUp() {

        memberRepository = mock(MemberRepository.class);
        memberService = new MemberService(memberRepository);

        member = new Member();
        member.setId(1L);
        member.setFullName("John Test");
        member.setEmail("john@example.com");
        member.setPhone("0900000000");
        member.setActive(true);

        request = new MemberRequest(
                "John Test",
                "john@example.com",
                "0900000000"
        );
    }

    @Test
    void shouldRegisterMember() {

        when(memberRepository.save(any(Member.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Member result = memberService.registerMember(request);

        assertEquals("John Test", result.getFullName());
        assertEquals("john@example.com", result.getEmail());
        assertTrue(result.isActive());
        assertNotNull(result.getRegisteredAt());

        verify(memberRepository).save(any(Member.class));
    }

    @Test
    void shouldRejectDuplicateEmail() {

        when(memberRepository.existsByEmailIgnoreCase(
                "john@example.com"))
                .thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> memberService.registerMember(request)
        );

        assertEquals(
                HttpStatus.CONFLICT,
                exception.getStatusCode()
        );

        verify(memberRepository, never()).save(any(Member.class));
    }

    @Test
    void shouldReturnAllMembers() {

        when(memberRepository.findAll())
                .thenReturn(List.of(member));

        List<Member> result = memberService.getAllMembers();

        assertEquals(1, result.size());
        assertEquals("John Test", result.get(0).getFullName());
    }

    @Test
    void shouldFindMemberById() {

        when(memberRepository.findById(1L))
                .thenReturn(Optional.of(member));

        Member result = memberService.getMemberById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void shouldRejectMissingMember() {

        when(memberRepository.findById(99L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> memberService.getMemberById(99L)
        );

        assertEquals(
                HttpStatus.NOT_FOUND,
                exception.getStatusCode()
        );
    }

    @Test
    void shouldSearchMembers() {

        when(memberRepository
                .findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                        "John", "John"))
                .thenReturn(List.of(member));

        List<Member> result = memberService.searchMembers("John");

        assertEquals(1, result.size());
        assertEquals("John Test", result.get(0).getFullName());
    }

    @Test
    void shouldUpdateMemberInformation() {

        LocalDate originalDate = member.getRegisteredAt();

        member.setActive(false);

        when(memberRepository.findById(1L))
                .thenReturn(Optional.of(member));

        when(memberRepository.save(any(Member.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        MemberRequest updatedRequest = new MemberRequest(
                "John Updated",
                "john@example.com",
                "0900000001"
        );

        Member result = memberService.updateMember(
                1L, updatedRequest
        );

        assertEquals("John Updated", result.getFullName());
        assertEquals("0900000001", result.getPhone());
        assertEquals(originalDate, result.getRegisteredAt());
        assertFalse(result.isActive());
    }

    @Test
    void shouldRejectDuplicateEmailDuringUpdate() {

        when(memberRepository.findById(1L))
                .thenReturn(Optional.of(member));

        when(memberRepository.existsByEmailIgnoreCase(
                "another@example.com"))
                .thenReturn(true);

        MemberRequest updatedRequest = new MemberRequest(
                "John Test",
                "another@example.com",
                "0900000000"
        );

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> memberService.updateMember(1L, updatedRequest)
        );

        assertEquals(
                HttpStatus.CONFLICT,
                exception.getStatusCode()
        );

        verify(memberRepository, never()).save(any(Member.class));
    }

    @Test
    void shouldDeactivateMember() {

        when(memberRepository.findById(1L))
                .thenReturn(Optional.of(member));

        when(memberRepository.save(any(Member.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Member result = memberService.deactivateMember(1L);

        assertFalse(result.isActive());

        verify(memberRepository).save(member);
    }

    @Test
    void shouldActivateMember() {

        member.setActive(false);

        when(memberRepository.findById(1L))
                .thenReturn(Optional.of(member));

        when(memberRepository.save(any(Member.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Member result = memberService.activateMember(1L);

        assertTrue(result.isActive());

        verify(memberRepository).save(member);
    }
}