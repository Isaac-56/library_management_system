package com.site.member_service.service;

import com.site.member_service.dto.MemberRequest;
import com.site.member_service.model.Member;
import com.site.member_service.repository.MemberRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;

@Service
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;

    // Constructor injection
    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // Register a new member
    @Transactional
    public Member registerMember(MemberRequest request) {

        String email = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (memberRepository.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email is already registered"
            );
        }

        Member member = new Member();

        member.setFullName(request.fullName().trim());
        member.setEmail(email);
        member.setPhone(request.phone().trim());
        member.setActive(true);

        return memberRepository.save(member);
    }

    // Retrieve all members
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    // Retrieve member by ID
    public Member getMemberById(Long id) {

        return memberRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Member not found"
                ));
    }

    // Search by name or email
    public List<Member> searchMembers(String keyword) {

        return memberRepository
                .findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                        keyword.trim(),
                        keyword.trim()
                );
    }

    // Update member information
    @Transactional
    public Member updateMember(Long id, MemberRequest request) {

        Member member = getMemberById(id);

        String email = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (!member.getEmail().equalsIgnoreCase(email)
                && memberRepository.existsByEmailIgnoreCase(email)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email is already registered"
            );
        }

        member.setFullName(request.fullName().trim());
        member.setEmail(email);
        member.setPhone(request.phone().trim());

        return memberRepository.save(member);
    }

    // Activate a member
    @Transactional
    public Member activateMember(Long id) {

        Member member = getMemberById(id);

        member.setActive(true);

        return memberRepository.save(member);
    }

    // Deactivate a member
    @Transactional
    public Member deactivateMember(Long id) {

        Member member = getMemberById(id);

        member.setActive(false);

        return memberRepository.save(member);
    }
}