package com.shreyas.aegisops.controller;

import com.shreyas.aegisops.dto.UserRequestDTO;
import com.shreyas.aegisops.dto.UserResponseDTO;
import com.shreyas.aegisops.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;


    @GetMapping("/test/error")
    public String errorApi() {

        throw new RuntimeException("Testing API failure");
    }
    @GetMapping("/test/slow")
    public String slowApi() throws InterruptedException {

        Thread.sleep(3000);

        return "Slow API completed";
    }
    // Create User
    @PostMapping
    public UserResponseDTO createUser(@Valid @RequestBody UserRequestDTO requestDTO) {
        return userService.saveUser(requestDTO);
    }

    // Get All Users
    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    // Only ADMIN can access this
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminOnly() {

        return "Welcome Admin";
    }


    // USER and ADMIN can access this
    @GetMapping("/profile")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public String profile() {

        return "Welcome User";
    }

    // Get User By Id
    @GetMapping("/{id}")
    public Optional<UserResponseDTO> getUserById(@PathVariable String id) {
        return userService.getUserById(id);
    }

    // Delete User
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable String id) {

        userService.deleteUser(id);

        return "User deleted successfully";
    }

    @PutMapping("/{id}")
    public UserResponseDTO updateUser(@PathVariable String id,
                                      @Valid @RequestBody UserRequestDTO requestDTO) {

        return userService.updateUser(id, requestDTO);

    }

    @GetMapping("/email/{email}")
    public UserResponseDTO getUserByEmail(@PathVariable String email){

        return userService.getUserByEmail(email);

    }
}