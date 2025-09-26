package com.ssafy.ssafit.plan.model.dto;

import java.time.LocalDate;

public class Plan {

    private int id;
    private int memberId;
    private LocalDate scheduleDate;
    private String workoutType;
    private String note;

    public Plan() {
    }

    public Plan(int id, int memberId, LocalDate scheduleDate, String workoutType, String note) {
        this.id = id;
        this.memberId = memberId;
        this.scheduleDate = scheduleDate;
        this.workoutType = workoutType;
        this.note = note;
    }

    public Plan(int memberId, LocalDate scheduleDate, String workoutType, String note) {
        this(0, memberId, scheduleDate, workoutType, note);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public LocalDate getScheduleDate() {
        return scheduleDate;
    }

    public void setScheduleDate(LocalDate scheduleDate) {
        this.scheduleDate = scheduleDate;
    }

    public String getWorkoutType() {
        return workoutType;
    }

    public void setWorkoutType(String workoutType) {
        this.workoutType = workoutType;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}