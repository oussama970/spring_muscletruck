package com.muscletrack.service;

import com.muscletrack.model.Workout;
import com.muscletrack.model.User;
import com.muscletrack.model.UserStats;
import com.muscletrack.repository.WorkoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class WorkoutService {
    @Autowired
    private WorkoutRepository workoutRepository;

    @Autowired
    private UserStatsService userStatsService;

    public List<Workout> getUserWorkouts(User user) {
        return workoutRepository.findByUserOrderByDateDesc(user);
    }

    @Transactional
    public Workout createWorkout(Workout workout) {
        Workout savedWorkout = workoutRepository.save(workout);

        // Mettre à jour les stats utilisateur
        updateUserStats(workout.getUser());

        return savedWorkout;
    }

    public Optional<Workout> getWorkoutById(Long id) {
        return workoutRepository.findById(id);
    }

    @Transactional
    public void deleteWorkout(Long id) {
        Optional<Workout> workoutOpt = workoutRepository.findById(id);
        if (workoutOpt.isPresent()) {
            User user = workoutOpt.get().getUser();
            workoutRepository.deleteById(id);
            updateUserStats(user);
        }
    }

    private void updateUserStats(User user) {
        Optional<UserStats> userStatsOpt = userStatsService.getUserStats(user);
        if (userStatsOpt.isPresent()) {
            UserStats userStats = userStatsOpt.get();
            Integer workoutCount = workoutRepository.countByUser(user);
            userStats.setWorkoutsCompleted(workoutCount);
            userStatsService.updateUserStats(userStats);
        }
    }
}