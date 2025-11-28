package com.muscletrack.service;

import com.muscletrack.model.UserStats;
import com.muscletrack.model.User;
import com.muscletrack.repository.UserStatsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserStatsService {
    @Autowired
    private UserStatsRepository userStatsRepository;

    public Optional<UserStats> getUserStats(User user) {
        return userStatsRepository.findByUser(user);
    }

    public UserStats updateUserStats(UserStats userStats) {
        return userStatsRepository.save(userStats);
    }

    public UserStats createUserStats(User user) {
        UserStats userStats = new UserStats(user);
        return userStatsRepository.save(userStats);
    }
}