package com.attraction.session20_bai03.service;

import com.attraction.session20_bai03.dto.LoginRequest;
import com.attraction.session20_bai03.dto.LoginResponse;
import com.attraction.session20_bai03.entity.AppUser;
import com.attraction.session20_bai03.entity.UserToken;
import com.attraction.session20_bai03.repository.AppUserRepository;
import com.attraction.session20_bai03.repository.UserTokenRepository;
import com.attraction.session20_bai03.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.
        UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AppUserRepository userRepository;
    private final UserTokenRepository tokenRepository;
    private final JwtService jwtService;
    private final TokenService tokenService;

    public LoginResponse login(
            LoginRequest request
    ) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        AppUser user =
                userRepository
                        .findByUsername(request.getUsername())
                        .orElseThrow();

        String accessToken =
                jwtService.generateAccessToken(user);

        String refreshToken =
                jwtService.generateRefreshToken(user);

        tokenService.saveRefreshToken(
                user,
                refreshToken
        );

        return LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public LoginResponse refresh(
            String refreshToken
    ) {

        UserToken token =
                tokenRepository
                        .findByRefreshToken(refreshToken)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Refresh token invalid"
                                )
                        );

        if (token.isRevoked()
                || token.isExpired()) {

            throw new RuntimeException(
                    "Refresh token revoked"
            );
        }

        AppUser user =
                token.getUser();

        String newAccessToken =
                jwtService.generateAccessToken(user);

        return LoginResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public void logout(
            String accessToken
    ) {

        String username =
                jwtService.extractUsername(accessToken);

        AppUser user =
                userRepository
                        .findByUsername(username)
                        .orElseThrow();

        tokenService.revokeAllUserTokens(user);

        SecurityContextHolder.clearContext();
    }
}