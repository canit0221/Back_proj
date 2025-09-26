package com.ssafy.ssafit.plan.model.service;

import com.ssafy.ssafit.plan.model.dto.Plan;
import com.ssafy.ssafit.plan.model.repository.PlanRepository;
import com.ssafy.ssafit.plan.model.repository.PlanRepositoryImpl;
import java.time.YearMonth;
import java.util.List;
import java.util.stream.Collectors;

public class PlanServiceImpl implements PlanService {

    private static final PlanService instance = new PlanServiceImpl();

    private final PlanRepository repository = PlanRepositoryImpl.getInstance();

    private PlanServiceImpl() {
    }

    public static PlanService getInstance() {
        return instance;
    }

    @Override
    public List<Plan> getPlans(int memberId, YearMonth month) {
        List<Plan> plans = repository.selectByMember(memberId);
        if (month == null) {
            return plans;
        }
        return plans.stream()
                .filter(plan -> YearMonth.from(plan.getScheduleDate()).equals(month))
                .collect(Collectors.toList());
    }

    @Override
    public Plan getPlan(int id) {
        return repository.selectOne(id);
    }

    @Override
    public void createPlan(Plan plan) {
        repository.insert(plan);
    }

    @Override
    public void modifyPlan(Plan plan) {
        repository.update(plan);
    }

    @Override
    public void removePlan(int id) {
        repository.delete(id);
    }
}