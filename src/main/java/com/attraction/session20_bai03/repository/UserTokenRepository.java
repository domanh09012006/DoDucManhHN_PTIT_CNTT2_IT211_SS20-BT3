package com.attraction.session20_bai03.repository;

import com.attraction.session20_bai03.entity.AppUser;
import com.attraction.session20_bai03.entity.UserToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserTokenRepository
        extends JpaRepository<UserToken, Long> {

    Optional<UserToken> findByRefreshToken(String refreshToken);

    List<UserToken>
    findByUserAndRevokedFalseAndExpiredFalse(
            AppUser user
    );
}