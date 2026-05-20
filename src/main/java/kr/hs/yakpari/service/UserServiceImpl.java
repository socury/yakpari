package kr.hs.yakpari.service;

import kr.hs.yakpari.domain.User;
import kr.hs.yakpari.domain.UserRole;
import kr.hs.yakpari.dto.SignUpRequest;
import kr.hs.yakpari.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User signUp(SignUpRequest request) {
        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(UserRole.USER)
                .build();
        return userRepository.save(user);
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(
                        () ->
                                new IllegalArgumentException("Unexpected token")
                );
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(
                        () ->
                                new IllegalArgumentException("Unexpected token")
                );
    }

}
