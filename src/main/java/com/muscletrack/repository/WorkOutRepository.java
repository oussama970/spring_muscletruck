package com.muscletrack.repository;

import com.muscletrack.model.Workout;
import com.muscletrack.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.time.LocalDate;

@Repository
public interface WorkoutRepository extends JpaRepository<Workout, Long> {
    List<Workout> findByUserOrderByDateDesc(User user);
    List<Workout> findByUserAndDateBetween(User user, LocalDate startDate, LocalDate endDate);
    Integer countByUser(User user);
}