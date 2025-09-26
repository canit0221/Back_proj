package com.ssafy.ssafit.member.model.repository;

import java.util.List;

import com.ssafy.ssafit.member.model.dto.Member;

public interface MemberRepository {

    List<Member> selectAll();

    Member selectOne(int id);

    Member selectByEmail(String email);

    void insertMember(Member member);

    void updateMember(Member member);
}
