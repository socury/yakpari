package kr.hs.yakpari.service;

import kr.hs.yakpari.dto.AuthRequest;
import kr.hs.yakpari.dto.AuthResponse;

public interface AuthService {
    AuthResponse login(AuthRequest request);
}
