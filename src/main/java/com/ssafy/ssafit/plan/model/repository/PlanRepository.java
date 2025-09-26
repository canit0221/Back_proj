package com.ssafy.ssafit.plan.model.repository;

import com.ssafy.ssafit.plan.model.dto.Plan;
import java.util.List;

public interface PlanRepository {

    List<Plan> selectByMember(int memberId);

    Plan selectOne(int id);

    void insert(Plan plan);

    void update(Plan plan);

    void delete(int id);
}