package kr.hs.yakpari.service;

import kr.hs.yakpari.domain.User;
import kr.hs.yakpari.dto.SignUpRequest;

public interface UserService {
    User signUp(SignUpRequest request);

    User findByEmail(String email);

    User findById(Long id);
}
