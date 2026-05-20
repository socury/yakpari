package kr.hs.yakpari.service;

import kr.hs.yakpari.domain.RefreshToken;
import kr.hs.yakpari.domain.User;
import kr.hs.yakpari.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    @Override
    public RefreshToken findByRefreshToken(String refreshToken) {
        return refreshTokenRepository
                .findByRefreshToken(refreshToken)
                .orElseThrow(
                        () -> new IllegalArgumentException("Unexpected token")
                );
    }

    @Transactional
    @Override
    public RefreshToken saveOrUpdate(
            User user, String refreshToken
    ) {
        return refreshTokenRepository.findByUserId(user.getId())
                .map(entity -> entity.update(refreshToken))
                .map(refreshTokenRepository::save)
                .orElseGet(() ->
                        refreshTokenRepository.save(
                                new RefreshToken(
                                        user,
                                        refreshToken
                                )
                        )
                );
    }
}
