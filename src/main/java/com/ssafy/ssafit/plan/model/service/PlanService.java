package com.ssafy.ssafit.plan.model.service;

import com.ssafy.ssafit.plan.model.dto.Plan;
import java.time.YearMonth;
import java.util.List;

public interface PlanService {

    List<Plan> getPlans(int memberId, YearMonth month);

    Plan getPlan(int id);

    void createPlan(Plan plan);

    void modifyPlan(Plan plan);

    void removePlan(int id);
}