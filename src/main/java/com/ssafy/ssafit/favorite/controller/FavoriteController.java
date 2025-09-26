package com.ssafy.ssafit.favorite.controller;

import com.ssafy.ssafit.controller.Controller;
import com.ssafy.ssafit.favorite.model.dto.FavoriteView;
import com.ssafy.ssafit.favorite.model.service.FavoriteService;
import com.ssafy.ssafit.favorite.model.service.FavoriteServiceImpl;
import com.ssafy.ssafit.member.model.dto.Member;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class FavoriteController implements Controller {

    private final FavoriteService favoriteService = FavoriteServiceImpl.getInstance();

    @Override
    public String handle(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String act = request.getParameter("act");
        if (act == null || act.isBlank()) {
            act = "list";
        }

        switch (act) {
            case "add":
                return handleAdd(request);
            case "remove":
                return handleRemove(request);
            case "list":
            default:
                return showList(request);
        }
    }

    private Member requireLogin(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        return (Member) session.getAttribute("loginMember");
    }

    private String ensureLogin(HttpServletRequest request) {
        if (requireLogin(request) == null) {
            return "redirect:/member.do?act=loginform";
        }
        return null;
    }

    private String showList(HttpServletRequest request) {
        Member member = requireLogin(request);
        if (member == null) {
            return "redirect:/member.do?act=loginform";
        }
        List<FavoriteView> favorites = favoriteService.getFavorites(member.getId());
        request.setAttribute("favorites", favorites);
        return "/WEB-INF/favorite/list.jsp";
    }

    private String handleAdd(HttpServletRequest request) {
        Member member = requireLogin(request);
        if (member == null) {
            return "redirect:/member.do?act=loginform";
        }
        int videoId = Integer.parseInt(request.getParameter("videoId"));
        favoriteService.addFavorite(member.getId(), videoId);
        return redirectTarget(request);
    }

    private String handleRemove(HttpServletRequest request) {
        Member member = requireLogin(request);
        if (member == null) {
            return "redirect:/member.do?act=loginform";
        }
        int videoId = Integer.parseInt(request.getParameter("videoId"));
        favoriteService.removeFavorite(member.getId(), videoId);
        return redirectTarget(request);
    }

    private String redirectTarget(HttpServletRequest request) {
        String redirect = request.getParameter("redirect");
        if (redirect == null || redirect.isBlank()) {
            return "redirect:/favorite.do?act=list";
        }
        if (!redirect.startsWith("/")) {
            redirect = "/" + redirect;
        }
        return "redirect:" + redirect;
    }
}