package com.ssafy.ssafit.plan.model.repository;

import com.ssafy.ssafit.plan.model.dto.Plan;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class PlanRepositoryImpl implements PlanRepository {

    private static final PlanRepository instance = new PlanRepositoryImpl();

    private final List<Plan> plans = new ArrayList<>();
    private final AtomicInteger sequence = new AtomicInteger(0);

    private PlanRepositoryImpl() {
    }

    public static PlanRepository getInstance() {
        return instance;
    }

    @Override
    public List<Plan> selectByMember(int memberId) {
        return plans.stream()
                .filter(plan -> plan.getMemberId() == memberId)
                .sorted(Comparator.comparing(Plan::getScheduleDate))
                .collect(Collectors.toList());
    }

    @Override
    public Plan selectOne(int id) {
        return plans.stream()
                .filter(plan -> plan.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void insert(Plan plan) {
        plan.setId(sequence.incrementAndGet());
        plans.add(plan);
    }

    @Override
    public void update(Plan plan) {
        for (int i = 0; i < plans.size(); i++) {
            if (plans.get(i).getId() == plan.getId()) {
                plans.set(i, plan);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        plans.removeIf(plan -> plan.getId() == id);
    }
}