package kr.hs.yakpari.service;

import kr.hs.yakpari.domain.RefreshToken;
import kr.hs.yakpari.domain.User;

public interface RefreshTokenService {
    RefreshToken findByRefreshToken(String refreshToken);

    RefreshToken saveOrUpdate(User user, String refreshToken);
}
