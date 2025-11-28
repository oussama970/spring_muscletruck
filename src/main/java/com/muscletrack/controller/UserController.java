package com.muscletrack.controller;

import com.muscletrack.model.User;
import com.muscletrack.model.UserStats;
import com.muscletrack.service.UserService;
import com.muscletrack.service.UserStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserStatsService userStatsService;

    @GetMapping("/{id}/stats")
    public ResponseEntity<UserStats> getUserStats(@PathVariable Long id) {
        Optional<User> user = userService.findById(id);
        if (user.isPresent()) {
            Optional<UserStats> userStats = userStatsService.getUserStats(user.get());
            return userStats.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/stats")
    public ResponseEntity<UserStats> updateUserStats(@PathVariable Long id, @RequestBody UserStats userStats) {
        Optional<User> user = userService.findById(id);
        if (user.isPresent()) {
            userStats.setUser(user.get());
            UserStats updatedStats = userStatsService.updateUserStats(userStats);
            return ResponseEntity.ok(updatedStats);
        }
        return ResponseEntity.notFound().build();
    }
}