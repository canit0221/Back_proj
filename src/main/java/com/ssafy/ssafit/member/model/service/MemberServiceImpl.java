package com.ssafy.ssafit.member.model.service;

import com.ssafy.ssafit.member.model.dto.Member;
import com.ssafy.ssafit.member.model.repository.MemberRepository;
import com.ssafy.ssafit.member.model.repository.MemberRepositoryImpl;
import com.ssafy.ssafit.util.HashUtils;
import java.time.LocalDateTime;
import java.util.List;

public class MemberServiceImpl implements MemberService {

    private static final MemberService service = new MemberServiceImpl();
    private final MemberRepository repository = MemberRepositoryImpl.getInstance();

    private MemberServiceImpl() {
    }

    public static MemberService getInstance() {
        return service;
    }

    @Override
    public List<Member> getMembers() {
        return repository.selectAll();
    }

    @Override
    public Member getMember(int id) {
        return repository.selectOne(id);
    }

    @Override
    public Member login(String email, String password) {
        Member member = repository.selectByEmail(email);
        if (member == null) {
            return null;
        }
        if (!member.isActive()) {
            return null;
        }
        String hashed = HashUtils.sha256(password);
        if (hashed.equals(member.getPasswordHash())) {
            return member;
        }
        return null;
    }

    @Override
    public void createMember(Member member, String rawPassword) {
        member.setPasswordHash(HashUtils.sha256(rawPassword));
        if (member.getStatus() == null || member.getStatus().isBlank()) {
            member.setStatus(Member.STATUS_ACTIVE);
        }
        if (member.getRole() == null || member.getRole().isBlank()) {
            member.setRole(Member.ROLE_USER);
        }
        if (member.getCreatedAt() == null) {
            member.setCreatedAt(LocalDateTime.now());
        }
        repository.insertMember(member);
    }

    @Override
    public void modifyMember(Member member, String rawPassword) {
        Member origin = repository.selectOne(member.getId());
        if (origin == null) {
            return;
        }
        if (rawPassword != null && !rawPassword.isBlank()) {
            member.setPasswordHash(HashUtils.sha256(rawPassword));
        } else {
            member.setPasswordHash(origin.getPasswordHash());
        }
        if (member.getStatus() == null || member.getStatus().isBlank()) {
            member.setStatus(origin.getStatus());
        }
        if (member.getRole() == null || member.getRole().isBlank()) {
            member.setRole(origin.getRole());
        }
        member.setCreatedAt(origin.getCreatedAt());
        repository.updateMember(member);
    }

    @Override
    public void deactivateMember(int id) {
        Member member = repository.selectOne(id);
        if (member != null) {
            member.deactivate();
            repository.updateMember(member);
        }
    }
}