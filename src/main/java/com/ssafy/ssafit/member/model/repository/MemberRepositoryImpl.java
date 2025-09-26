package com.ssafy.ssafit.member.model.repository;

import com.ssafy.ssafit.member.model.dto.Member;
import com.ssafy.ssafit.util.HashUtils;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class MemberRepositoryImpl implements MemberRepository {

    private static final MemberRepository instance = new MemberRepositoryImpl();

    private final List<Member> members = new ArrayList<>();
    private final AtomicInteger sequence = new AtomicInteger(0);

    private MemberRepositoryImpl() {
        seed();
    }

    public static MemberRepository getInstance() {
        return instance;
    }

    @Override
    public List<Member> selectAll() {
        return new ArrayList<>(members);
    }

    @Override
    public Member selectOne(int id) {
        return members.stream()
                .filter(member -> member.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Member selectByEmail(String email) {
        return members.stream()
                .filter(member -> member.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void insertMember(Member member) {
        member.setId(sequence.incrementAndGet());
        if (member.getStatus() == null) {
            member.setStatus(Member.STATUS_ACTIVE);
        }
        if (member.getRole() == null) {
            member.setRole(Member.ROLE_USER);
        }
        if (member.getCreatedAt() == null) {
            member.setCreatedAt(LocalDateTime.now());
        }
        members.add(member);
    }

    @Override
    public void updateMember(Member member) {
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId() == member.getId()) {
                members.set(i, member);
                return;
            }
        }
    }

    private void seed() {
        Member admin = new Member();
        admin.setEmail("coach@ssafit.com");
        admin.setPasswordHash(HashUtils.sha256("coach123"));
        admin.setNickname("Coach");
        admin.setStatus(Member.STATUS_ACTIVE);
        admin.setRole(Member.ROLE_ADMIN);
        admin.setCreatedAt(LocalDateTime.now().minusDays(7));
        insertMember(admin);

        Member user = new Member();
        user.setEmail("member@ssafit.com");
        user.setPasswordHash(HashUtils.sha256("member123"));
        user.setNickname("Member");
        user.setStatus(Member.STATUS_ACTIVE);
        user.setRole(Member.ROLE_USER);
        user.setCreatedAt(LocalDateTime.now().minusDays(3));
        insertMember(user);
    }
}