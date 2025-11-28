package com.muscletrack.repository;

import com.muscletrack.model.WorkoutSet;
import com.muscletrack.model.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WorkoutSetRepository extends JpaRepository<WorkoutSet, Long> {
    List<WorkoutSet> findByWorkout(Workout workout);
    void deleteByWorkout(Workout workout);
}