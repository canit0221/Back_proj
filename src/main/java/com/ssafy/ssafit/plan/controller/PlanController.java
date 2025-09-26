package com.ssafy.ssafit.plan.controller;

import com.ssafy.ssafit.controller.Controller;
import com.ssafy.ssafit.member.model.dto.Member;
import com.ssafy.ssafit.plan.model.dto.Plan;
import com.ssafy.ssafit.plan.model.service.PlanService;
import com.ssafy.ssafit.plan.model.service.PlanServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

public class PlanController implements Controller {

    private final PlanService planService = PlanServiceImpl.getInstance();

    @Override
    public String handle(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String act = request.getParameter("act");
        if (act == null || act.isBlank()) {
            act = "list";
        }

        switch (act) {
            case "createform":
                return showCreateForm(request);
            case "create":
                return handleCreate(request);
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

    private Member requireLogin(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        return (Member) session.getAttribute("loginMember");
    }

    private String showList(HttpServletRequest request) {
        Member member = requireLogin(request);
        if (member == null) {
            return "redirect:/member.do?act=loginform";
        }
        String monthParam = request.getParameter("month");
        YearMonth month = parseMonth(monthParam);
        List<Plan> plans = planService.getPlans(member.getId(), month);
        request.setAttribute("plans", plans);
        request.setAttribute("selectedMonth", month != null ? month.toString() : "");
        return "/WEB-INF/plan/list.jsp";
    }

    private String showCreateForm(HttpServletRequest request) {
        Member member = requireLogin(request);
        if (member == null) {
            return "redirect:/member.do?act=loginform";
        }
        Plan plan = new Plan();
        plan.setScheduleDate(LocalDate.now());
        request.setAttribute("action", "create");
        request.setAttribute("plan", plan);
        return "/WEB-INF/plan/form.jsp";
    }

    private String handleCreate(HttpServletRequest request) {
        Member member = requireLogin(request);
        if (member == null) {
            return "redirect:/member.do?act=loginform";
        }
        Plan plan = extractPlanFromRequest(request);
        plan.setMemberId(member.getId());
        planService.createPlan(plan);
        return redirectToList(request);
    }

    private String showEditForm(HttpServletRequest request) {
        Member member = requireLogin(request);
        if (member == null) {
            return "redirect:/member.do?act=loginform";
        }
        int id = Integer.parseInt(request.getParameter("id"));
        Plan plan = planService.getPlan(id);
        if (plan == null || plan.getMemberId() != member.getId()) {
            return "redirect:/plan.do?act=list";
        }
        request.setAttribute("action", "edit");
        request.setAttribute("plan", plan);
        return "/WEB-INF/plan/form.jsp";
    }

    private String handleEdit(HttpServletRequest request) {
        Member member = requireLogin(request);
        if (member == null) {
            return "redirect:/member.do?act=loginform";
        }
        int id = Integer.parseInt(request.getParameter("id"));
        Plan origin = planService.getPlan(id);
        if (origin == null || origin.getMemberId() != member.getId()) {
            return "redirect:/plan.do?act=list";
        }
        Plan plan = extractPlanFromRequest(request);
        plan.setId(id);
        plan.setMemberId(member.getId());
        planService.modifyPlan(plan);
        return redirectToList(request);
    }

    private String handleDelete(HttpServletRequest request) {
        Member member = requireLogin(request);
        if (member == null) {
            return "redirect:/member.do?act=loginform";
        }
        int id = Integer.parseInt(request.getParameter("id"));
        Plan plan = planService.getPlan(id);
        if (plan != null && plan.getMemberId() == member.getId()) {
            planService.removePlan(id);
        }
        return redirectToList(request);
    }

    private Plan extractPlanFromRequest(HttpServletRequest request) {
        String dateValue = request.getParameter("scheduleDate");
        LocalDate date = dateValue != null && !dateValue.isBlank() ? LocalDate.parse(dateValue) : LocalDate.now();
        String workoutType = request.getParameter("workoutType");
        String note = request.getParameter("note");
        return new Plan(0, 0, date, workoutType, note);
    }

    private String redirectToList(HttpServletRequest request) {
        String month = request.getParameter("month");
        if (month != null && !month.isBlank()) {
            return "redirect:/plan.do?act=list&month=" + month;
        }
        return "redirect:/plan.do?act=list";
    }

    private YearMonth parseMonth(String monthParam) {
        if (monthParam == null || monthParam.isBlank()) {
            return null;
        }
        try {
            return YearMonth.parse(monthParam);
        } catch (Exception e) {
            return null;
        }
    }
}