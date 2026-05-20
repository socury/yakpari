package kr.hs.yakpari.service;

import kr.hs.yakpari.config.jwt.JwtProperties;
import kr.hs.yakpari.config.jwt.TokenProvider;
import kr.hs.yakpari.domain.User;
import kr.hs.yakpari.dto.AuthRequest;
import kr.hs.yakpari.dto.AuthResponse;
import kr.hs.yakpari.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final TokenProvider tokenProvider;
    private final RefreshTokenService refreshTokenService;
    private final JwtProperties jwtProperties;

    @Override
    public AuthResponse login(AuthRequest request) {
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken
                = new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword());

        Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userDetails.getUser();

        String accessToken = tokenProvider.generateToken(user, Duration.ofMinutes(jwtProperties.getAccessExpirationMinutes()));
        String refreshToken = tokenProvider.generateToken(user, Duration.ofDays(jwtProperties.getRefreshExpirationDays()));
        refreshTokenService.saveOrUpdate(user, refreshToken);

        return new AuthResponse(accessToken, refreshToken);
    }
}
