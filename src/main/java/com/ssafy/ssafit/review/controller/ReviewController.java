package com.ssafy.ssafit.review.controller;

import com.ssafy.ssafit.controller.Controller;
import com.ssafy.ssafit.review.model.dto.Review;
import com.ssafy.ssafit.review.model.service.ReviewService;
import com.ssafy.ssafit.review.model.service.ReviewServiceImpl;
import com.ssafy.ssafit.video.model.dto.Video;
import com.ssafy.ssafit.video.model.service.VideoService;
import com.ssafy.ssafit.video.model.service.VideoServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

public class ReviewController implements Controller {

    private final ReviewService reviewService = ReviewServiceImpl.getInstance();
    private final VideoService videoService = VideoServiceImpl.getInstance();

    @Override
    public String handle(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String act = request.getParameter("act");
        if (act == null || act.isBlank()) {
            act = "list";
        }

        switch (act) {
            case "write":
                return handleWrite(request);
            case "delete":
                return handleDelete(request);
            case "editform":
                return showEditForm(request);
            case "edit":
                return handleEdit(request);
            case "list":
            default:
                return showList(request);
        }
    }

    private String showList(HttpServletRequest request) {
        int videoId = Integer.parseInt(request.getParameter("videoId"));
        Video video = videoService.getVideo(videoId);
        if (video == null) {
            return "redirect:/video.do?act=list";
        }
        request.setAttribute("video", video);
        List<Review> reviews = reviewService.getReviews(videoId);
        request.setAttribute("reviews", reviews);
        return "/WEB-INF/review/list.jsp";
    }

    private String handleWrite(HttpServletRequest request) {
        int videoId = Integer.parseInt(request.getParameter("videoId"));
        int memberId = Integer.parseInt(request.getParameter("memberId"));
        int rating = Integer.parseInt(request.getParameter("rating"));
        String content = request.getParameter("content");

        Review review = new Review(videoId, memberId, rating, content);
        review.setCreatedAt(LocalDateTime.now());
        review.setUpdatedAt(review.getCreatedAt());
        reviewService.writeReview(review);

        return "redirect:/review.do?act=list&videoId=" + videoId;
    }

    private String showEditForm(HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        Review review = reviewService.getReview(id);
        if (review == null) {
            return "redirect:/video.do?act=list";
        }
        Video video = videoService.getVideo(review.getVideoId());
        if (video == null) {
            return "redirect:/video.do?act=list";
        }
        request.setAttribute("video", video);
        request.setAttribute("review", review);
        return "/WEB-INF/review/editform.jsp";
    }

    private String handleEdit(HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        Review origin = reviewService.getReview(id);
        if (origin == null) {
            return "redirect:/video.do?act=list";
        }
        int rating = Integer.parseInt(request.getParameter("rating"));
        String content = request.getParameter("content");

        Review review = new Review(origin.getId(), origin.getVideoId(), origin.getMemberId(), rating, content,
                origin.getCreatedAt(), LocalDateTime.now());
        reviewService.modifyReview(review);

        return "redirect:/review.do?act=list&videoId=" + origin.getVideoId();
    }

    private String handleDelete(HttpServletRequest request) {
        int id = Integer.parseInt(request.getParameter("id"));
        int videoId = Integer.parseInt(request.getParameter("videoId"));
        reviewService.removeReview(id);
        return "redirect:/review.do?act=list&videoId=" + videoId;
    }
}