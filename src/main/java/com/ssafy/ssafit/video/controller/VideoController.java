package com.ssafy.ssafit.video.controller;

import com.ssafy.ssafit.controller.Controller;
import com.ssafy.ssafit.favorite.model.service.FavoriteService;
import com.ssafy.ssafit.favorite.model.service.FavoriteServiceImpl;
import com.ssafy.ssafit.member.model.dto.Member;
import com.ssafy.ssafit.video.model.dto.Video;
import com.ssafy.ssafit.video.model.service.VideoService;
import com.ssafy.ssafit.video.model.service.VideoServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class VideoController implements Controller {

    private final VideoService service = VideoServiceImpl.getInstance();
    private final FavoriteService favoriteService = FavoriteServiceImpl.getInstance();

    @Override
    public String handle(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String act = request.getParameter("act");
        if (act == null || act.isBlank()) {
            act = "list";
        }

        switch (act) {
            case "writeform":
                return showWriteForm();
            case "write":
                return handleWrite(request);
            case "detail":
                return showDetail(request);
            case "editform":
                return showEditForm(request);
            case "edit":
                return handleEdit(request);
            case "delete":
                return handleDelete(request);
            case "list":
            default:
                return showList(request);
        }
    }

    private String showList(HttpServletRequest request) {
        String part = request.getParameter("part");
        String sort = request.getParameter("sort");
        List<Video> videos = service.getList(part, sort);
        request.setAttribute("videos", videos);
        request.setAttribute("selectedPart", part);
        request.setAttribute("selectedSort", sort);
        return "/WEB-INF/video/list.jsp";
    }

    private String showDetail(HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        Video video = service.getVideo(id);
        if (video == null) {
            return "redirect:/video.do?act=list";
        }
        service.increaseHit(id);
        video = service.getVideo(id);
        request.setAttribute("video", video);

        HttpSession session = request.getSession(false);
        if (session != null) {
            Member loginMember = (Member) session.getAttribute("loginMember");
            if (loginMember != null) {
                boolean favorite = favoriteService.isFavorite(loginMember.getId(), id);
                request.setAttribute("favorite", favorite);
            }
        }
        return "/WEB-INF/video/detail.jsp";
    }

    private String showWriteForm() {
        return "/WEB-INF/video/writeform.jsp";
    }

    private String handleWrite(HttpServletRequest request) {
        String title = request.getParameter("title");
        String part = request.getParameter("part");
        String level = request.getParameter("level");
        int duration = Integer.parseInt(request.getParameter("duration"));
        String url = request.getParameter("url");
        String thumbnail = request.getParameter("thumbnail");
        String description = request.getParameter("description");

        Video video = new Video(title, part, level, duration, url, thumbnail, description);
        service.createVideo(video);

        return "redirect:/video.do?act=list";
    }

    private String showEditForm(HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        Video video = service.getVideo(id);
        if (video == null) {
            return "redirect:/video.do?act=list";
        }
        request.setAttribute("video", video);
        return "/WEB-INF/video/editform.jsp";
    }

    private String handleEdit(HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        Video origin = service.getVideo(id);
        if (origin == null) {
            return "redirect:/video.do?act=list";
        }
        String title = request.getParameter("title");
        String part = request.getParameter("part");
        String level = request.getParameter("level");
        int duration = Integer.parseInt(request.getParameter("duration"));
        String url = request.getParameter("url");
        String thumbnail = request.getParameter("thumbnail");
        String description = request.getParameter("description");

        Video video = new Video(id, title, part, level, duration, url, thumbnail, description);
        video.setHit(origin.getHit());
        video.setAvgRating(origin.getAvgRating());
        service.modifyVideo(video);

        return "redirect:/video.do?act=detail&id=" + id;
    }

    private String handleDelete(HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        service.removeVideo(id);
        return "redirect:/video.do?act=list";
    }
}