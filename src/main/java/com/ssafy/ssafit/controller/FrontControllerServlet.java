package com.ssafy.ssafit.controller;

import com.ssafy.ssafit.favorite.controller.FavoriteController;
import com.ssafy.ssafit.follow.controller.FollowController;
import com.ssafy.ssafit.member.controller.MemberController;
import com.ssafy.ssafit.plan.controller.PlanController;
import com.ssafy.ssafit.review.controller.ReviewController;
import com.ssafy.ssafit.video.controller.VideoController;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class FrontControllerServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final Map<String, Controller> handlerMapping = new HashMap<>();

    @Override
    public void init() throws ServletException {
        handlerMapping.put("/member.do", new MemberController());
        handlerMapping.put("/video.do", new VideoController());
        handlerMapping.put("/review.do", new ReviewController());
        handlerMapping.put("/favorite.do", new FavoriteController());
        handlerMapping.put("/follow.do", new FollowController());
        handlerMapping.put("/plan.do", new PlanController());
    }

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String servletPath = request.getServletPath();
        Controller handler = handlerMapping.get(servletPath);
        if (handler == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String view = handler.handle(request, response);
        if (view == null) {
            return;
        }

        if (view.startsWith("redirect:")) {
            response.sendRedirect(request.getContextPath() + view.substring("redirect:".length()));
        } else {
            request.getRequestDispatcher(view).forward(request, response);
        }
    }
}