package kr.hs.yakpari.service;

import kr.hs.yakpari.config.jwt.JwtProperties;
import kr.hs.yakpari.config.jwt.TokenProvider;
import kr.hs.yakpari.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class TokenServiceImpl implements TokenService {
    private final TokenProvider tokenProvider;
    private final RefreshTokenService refreshTokenService;
    private final UserService userService;
    private final JwtProperties jwtProperties;
    @Override
    public String createNewAccessToken(String refreshToken) throws Exception {
        if (!tokenProvider.validToken(refreshToken)) {
            throw new IllegalAccessException("유효하지 않은 토큰");
        }

        Long userId = refreshTokenService.findByRefreshToken(refreshToken).getUser().getId();
        User user = userService.findById(userId);

        String accessToken = tokenProvider.generateToken(user, Duration.ofMinutes(jwtProperties.getAccessExpirationMinutes()));

        return accessToken;
    }

}
