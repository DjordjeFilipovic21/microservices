package org.example.authservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.authservice.dto.auth.UserResponse;
import org.example.authservice.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "Users", description = "Pretraga korisnika u Auth Service bazi.")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{username}")
    @Operation(
            summary = "Pronalazi korisnika po username-u",
            description = "Pomocni endpoint za proveru korisnika i dodeljenih uloga."
    )
    public UserResponse getByUsername(
            @Parameter(description = "Korisnicko ime.", example = "admin")
            @PathVariable String username) {
        return userService.getUserByUsername(username);
    }
}
