package auca.ac.rw.profile.controller;

import auca.ac.rw.profile.model.ApiResponse;
import auca.ac.rw.profile.model.UserProfile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {

    private List<UserProfile> users = new ArrayList<>();

    public UserProfileController() {
        users.add(new UserProfile(1L, "john_doe", "john@example.com", "John Doe", 25, "USA", "Java Dev", true));
        users.add(new UserProfile(2L, "jane_rwanda", "jane@auca.ac.rw", "Jane Smith", 22, "Rwanda", "Student", true));
        users.add(new UserProfile(3L, "bob_builder", "bob@construct.com", "Bob Jones", 40, "UK", "Builder", false));
    }


    @PostMapping
    public ResponseEntity<ApiResponse<UserProfile>> createUser(@RequestBody UserProfile user) {
        users.add(user);
        return new ResponseEntity<>(new ApiResponse<>(true, "User profile created successfully", user), HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<ApiResponse<List<UserProfile>>> getAllUsers() {
        return new ResponseEntity<>(new ApiResponse<>(true, "Retrieved " + users.size() + " users", users), HttpStatus.OK);
    }


    @GetMapping("/search/username")
    public ResponseEntity<ApiResponse<UserProfile>> searchByUsername(@RequestParam String username) {
        for (UserProfile u : users) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                return new ResponseEntity<>(new ApiResponse<>(true, "User found", u), HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(new ApiResponse<>(false, "User not found", null), HttpStatus.NOT_FOUND);
    }


    @GetMapping("/search/country")
    public ResponseEntity<ApiResponse<List<UserProfile>>> searchByCountry(@RequestParam String country) {
        List<UserProfile> results = users.stream()
                .filter(u -> u.getCountry().equalsIgnoreCase(country))
                .collect(Collectors.toList());
        return new ResponseEntity<>(new ApiResponse<>(true, "Found " + results.size() + " users in " + country, results), HttpStatus.OK);
    }


    @PutMapping("/{userId}/deactivate")
    public ResponseEntity<ApiResponse<UserProfile>> deactivateUser(@PathVariable Long userId) {
        for (UserProfile u : users) {
            if (u.getUserId().equals(userId)) {
                u.setActive(false);
                return new ResponseEntity<>(new ApiResponse<>(true, "User deactivated successfully", u), HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(new ApiResponse<>(false, "User ID not found", null), HttpStatus.NOT_FOUND);
    }
}