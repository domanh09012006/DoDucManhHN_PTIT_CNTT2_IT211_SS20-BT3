package com.attraction.session20_bai03.service;

import com.attraction.session20_bai03.entity.AppUser;
import com.attraction.session20_bai03.entity.UserToken;
import com.attraction.session20_bai03.repository.UserTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TokenService {

    private final UserTokenRepository tokenRepository;

    public void saveRefreshToken(
            AppUser user,
            String refreshToken
    ) {

        UserToken token =
                UserToken.builder()
                        .refreshToken(refreshToken)
                        .revoked(false)
                        .expired(false)
                        .user(user)
                        .build();

        tokenRepository.save(token);
    }

    public void revokeAllUserTokens(
            AppUser user
    ) {

        List<UserToken> activeTokens =
                tokenRepository
                        .findByUserAndRevokedFalseAndExpiredFalse(
                                user
                        );

        activeTokens.stream()
                .forEach(token -> {
                    token.setRevoked(true);
                    token.setExpired(true);
                });

        tokenRepository.saveAll(activeTokens);
    }
}