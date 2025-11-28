package com.muscletrack.model;

import jakarta.persistence.*;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_stats")
public class UserStats {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "workouts_completed", nullable = false)
    private Integer workoutsCompleted = 0;

    @Column(name = "total_calories", nullable = false)
    private Integer totalCalories = 0;

    @Column(name = "total_duration", nullable = false)
    private Integer totalDuration = 0; // en minutes

    @Column(name = "target_workouts", nullable = false)
    private Integer targetWorkouts = 20;

    @Column(name = "target_calories", nullable = false)
    private Integer targetCalories = 10000;

    private String level = "Débutant";

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    // Constructeurs
    public UserStats() {}

    public UserStats(User user) {
        this.user = user;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Integer getWorkoutsCompleted() { return workoutsCompleted; }
    public void setWorkoutsCompleted(Integer workoutsCompleted) { this.workoutsCompleted = workoutsCompleted; }

    public Integer getTotalCalories() { return totalCalories; }
    public void setTotalCalories(Integer totalCalories) { this.totalCalories = totalCalories; }

    public Integer getTotalDuration() { return totalDuration; }
    public void setTotalDuration(Integer totalDuration) { this.totalDuration = totalDuration; }

    public Integer getTargetWorkouts() { return targetWorkouts; }
    public void setTargetWorkouts(Integer targetWorkouts) { this.targetWorkouts = targetWorkouts; }

    public Integer getTargetCalories() { return targetCalories; }
    public void setTargetCalories(Integer targetCalories) { this.targetCalories = targetCalories; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}