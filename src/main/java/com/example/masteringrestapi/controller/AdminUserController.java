package com.example.masteringrestapi.controller;

import com.example.masteringrestapi.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Admin", description = "Admin-only operations")
@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final UserService userService;
    public AdminUserController(UserService userService) { this.userService = userService; }

    @Operation(summary = "Delete user by id (ADMIN only)")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
