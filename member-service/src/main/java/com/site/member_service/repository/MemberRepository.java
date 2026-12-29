package com.site.member_service.repository;

import com.site.member_service.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MemberRepository
        extends JpaRepository<Member, Long> {

    boolean existsByEmailIgnoreCase(String email);

    List<Member>
    findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String fullName,
            String email
    );
}
