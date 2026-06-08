package com.attraction.session20_bai03.controller;

import com.attraction.session20_bai03.dto.LoginRequest;
import com.attraction.session20_bai03.dto.LoginResponse;
import com.attraction.session20_bai03.dto.RefreshRequest;
import com.attraction.session20_bai03.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request
    ) {

        return ResponseEntity.ok(
                authService.login(request)
        );
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponse> refresh(
            @RequestBody RefreshRequest request
    ) {

        return ResponseEntity.ok(
                authService.refresh(
                        request.getRefreshToken()
                )
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(
            @RequestHeader("Authorization")
            String authHeader
    ) {

        String token =
                authHeader.substring(7);

        authService.logout(token);

        return ResponseEntity.ok(
                "Logout success"
        );
    }
}