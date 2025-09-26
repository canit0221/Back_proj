package com.ssafy.ssafit.member.model.service;

import com.ssafy.ssafit.member.model.dto.Member;
import java.util.List;

public interface MemberService {

    List<Member> getMembers();

    Member getMember(int id);

    Member login(String email, String password);

    void createMember(Member member, String rawPassword);

    void modifyMember(Member member, String rawPassword);

    void deactivateMember(int id);
}