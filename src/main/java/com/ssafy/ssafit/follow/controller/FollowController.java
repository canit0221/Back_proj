package com.ssafy.ssafit.follow.controller;

import com.ssafy.ssafit.controller.Controller;
import com.ssafy.ssafit.follow.model.dto.FollowView;
import com.ssafy.ssafit.follow.model.service.FollowService;
import com.ssafy.ssafit.follow.model.service.FollowServiceImpl;
import com.ssafy.ssafit.member.model.dto.Member;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class FollowController implements Controller {

    private final FollowService followService = FollowServiceImpl.getInstance();

    @Override
    public String handle(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String act = request.getParameter("act");
        if (act == null || act.isBlank()) {
            act = "followings";
        }

        switch (act) {
            case "follow":
                return handleFollow(request);
            case "unfollow":
                return handleUnfollow(request);
            case "followers":
                return showFollowers(request);
            case "followings":
            default:
                return showFollowings(request);
        }
    }

    private Member requireLogin(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        return (Member) session.getAttribute("loginMember");
    }

    private String showFollowings(HttpServletRequest request) {
        Member loginMember = requireLogin(request);
        if (loginMember == null) {
            return "redirect:/member.do?act=loginform";
        }
        List<FollowView> followings = followService.getFollowings(loginMember.getId());
        request.setAttribute("title", "내가 팔로잉하는 회원");
        request.setAttribute("followList", followings);
        request.setAttribute("mode", "followings");
        return "/WEB-INF/follow/list.jsp";
    }

    private String showFollowers(HttpServletRequest request) {
        Member loginMember = requireLogin(request);
        if (loginMember == null) {
            return "redirect:/member.do?act=loginform";
        }
        List<FollowView> followers = followService.getFollowers(loginMember.getId());
        request.setAttribute("title", "나를 팔로우하는 회원");
        request.setAttribute("followList", followers);
        request.setAttribute("mode", "followers");
        return "/WEB-INF/follow/list.jsp";
    }

    private String handleFollow(HttpServletRequest request) {
        Member loginMember = requireLogin(request);
        if (loginMember == null) {
            return "redirect:/member.do?act=loginform";
        }
        int targetId = Integer.parseInt(request.getParameter("memberId"));
        followService.follow(loginMember.getId(), targetId);
        return redirectTarget(request);
    }

    private String handleUnfollow(HttpServletRequest request) {
        Member loginMember = requireLogin(request);
        if (loginMember == null) {
            return "redirect:/member.do?act=loginform";
        }
        int targetId = Integer.parseInt(request.getParameter("memberId"));
        followService.unfollow(loginMember.getId(), targetId);
        return redirectTarget(request);
    }

    private String redirectTarget(HttpServletRequest request) {
        String redirect = request.getParameter("redirect");
        if (redirect == null || redirect.isBlank()) {
            return "redirect:/follow.do?act=followings";
        }
        if (!redirect.startsWith("/")) {
            redirect = "/" + redirect;
        }
        return "redirect:" + redirect;
    }
}