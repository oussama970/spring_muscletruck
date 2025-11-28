package com.muscletrack.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class WorkoutDTO {
    private Long id;
    private String name;
    private LocalDate date;
    private Integer durationMinutes;
    private String notes;
    private LocalDateTime createdAt;
    private List<WorkoutSetDTO> sets;

    public WorkoutDTO() {}

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public List<WorkoutSetDTO> getSets() { return sets; }
    public void setSets(List<WorkoutSetDTO> sets) { this.sets = sets; }
}