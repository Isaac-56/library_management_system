package com.site.member_service.controller;

import com.site.member_service.dto.MemberRequest;
import com.site.member_service.model.Member;
import com.site.member_service.service.MemberService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    // Constructor injection
    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // Register a new member
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Member registerMember(
            @Valid @RequestBody MemberRequest request) {

        return memberService.registerMember(request);
    }

    // Retrieve all members
    @GetMapping
    public List<Member> getAllMembers() {

        return memberService.getAllMembers();
    }

    // Retrieve a member by ID
    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable Long id) {

        return memberService.getMemberById(id);
    }

    // Search members
    @GetMapping("/search")
    public List<Member> searchMembers(
            @RequestParam String keyword) {

        return memberService.searchMembers(keyword);
    }

    // Update member information
    @PutMapping("/{id}")
    public Member updateMember(
            @PathVariable Long id,
            @Valid @RequestBody MemberRequest request) {

        return memberService.updateMember(id, request);
    }

    // Activate member
    @PatchMapping("/{id}/activate")
    public Member activateMember(@PathVariable Long id) {

        return memberService.activateMember(id);
    }

    // Deactivate member
    @PatchMapping("/{id}/deactivate")
    public Member deactivateMember(@PathVariable Long id) {

        return memberService.deactivateMember(id);
    }
}