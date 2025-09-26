package com.ssafy.ssafit.member.controller;

import com.ssafy.ssafit.controller.Controller;
import com.ssafy.ssafit.follow.model.service.FollowService;
import com.ssafy.ssafit.follow.model.service.FollowServiceImpl;
import com.ssafy.ssafit.member.model.dto.Member;
import com.ssafy.ssafit.member.model.service.MemberService;
import com.ssafy.ssafit.member.model.service.MemberServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class MemberController implements Controller {

    private final MemberService service = MemberServiceImpl.getInstance();
    private final FollowService followService = FollowServiceImpl.getInstance();

    @Override
    public String handle(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String act = request.getParameter("act");
        if (act == null || act.isBlank()) {
            act = "list";
        }

        switch (act) {
            case "loginform":
                return showLoginForm();
            case "login":
                return handleLogin(request);
            case "logout":
                return handleLogout(request);
            case "joinform":
                return showJoinForm();
            case "join":
                return handleJoin(request);
            case "detail":
                return showDetail(request);
            case "editform":
                return showEditForm(request);
            case "edit":
                return handleEdit(request);
            case "deactivate":
                return handleDeactivate(request);
            case "list":
            default:
                return showList(request);
        }
    }

    private String showList(HttpServletRequest request) {
        List<Member> members = service.getMembers();
        request.setAttribute("members", members);
        return "/WEB-INF/member/list.jsp";
    }

    private String showDetail(HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        Member member = service.getMember(id);
        if (member == null) {
            return "redirect:/member.do?act=list";
        }
        request.setAttribute("member", member);

        HttpSession session = request.getSession(false);
        if (session != null) {
            Member loginMember = (Member) session.getAttribute("loginMember");
            if (loginMember != null) {
                request.setAttribute("self", loginMember.getId() == member.getId());
                if (loginMember.getId() != member.getId()) {
                    boolean following = followService.isFollowing(loginMember.getId(), member.getId());
                    request.setAttribute("following", following);
                }
            }
        }
        return "/WEB-INF/member/detail.jsp";
    }

    private String showJoinForm() {
        return "/WEB-INF/member/joinform.jsp";
    }

    private String handleJoin(HttpServletRequest request) {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String nickname = request.getParameter("nickname");
        String role = request.getParameter("role");

        Member member = new Member();
        member.setEmail(email);
        member.setNickname(nickname);
        member.setStatus(Member.STATUS_ACTIVE);
        member.setRole(role == null || role.isBlank() ? Member.ROLE_USER : role);

        service.createMember(member, password);

        return "redirect:/member.do?act=list";
    }

    private String showEditForm(HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        Member member = service.getMember(id);
        if (member == null) {
            return "redirect:/member.do?act=list";
        }
        request.setAttribute("member", member);
        return "/WEB-INF/member/editform.jsp";
    }

    private String handleEdit(HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        Member origin = service.getMember(id);
        if (origin == null) {
            return "redirect:/member.do?act=list";
        }
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String nickname = request.getParameter("nickname");
        String status = request.getParameter("status");
        String role = request.getParameter("role");

        Member member = new Member();
        member.setId(id);
        member.setEmail(email);
        member.setNickname(nickname);
        member.setStatus(status);
        member.setRole(role);

        service.modifyMember(member, password);

        return "redirect:/member.do?act=detail&id=" + id;
    }

    private String handleDeactivate(HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        service.deactivateMember(id);
        return "redirect:/member.do?act=detail&id=" + id;
    }

    private String showLoginForm() {
        return "/WEB-INF/member/login.jsp";
    }

    private String handleLogin(HttpServletRequest request) {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        Member member = service.login(email, password);
        if (member == null) {
            request.setAttribute("error", "이메일 또는 비밀번호가 올바르지 않거나 비활성 계정입니다.");
            return "/WEB-INF/member/login.jsp";
        }
        HttpSession session = request.getSession(true);
        session.setAttribute("loginMember", member);
        return "redirect:/index.jsp";
    }

    private String handleLogout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/index.jsp";
    }
}