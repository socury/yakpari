package kr.hs.yakpari.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.hs.yakpari.domain.User;
import kr.hs.yakpari.dto.AuthRequest;
import kr.hs.yakpari.dto.AuthResponse;
import kr.hs.yakpari.dto.SignUpRequest;
import kr.hs.yakpari.dto.UserResponse;
import kr.hs.yakpari.service.AuthService;
import kr.hs.yakpari.service.UserService;
import kr.hs.yakpari.util.CookieUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final AuthService authService;
    private static final String REFRESH_TOKEN_COOKIE_NAME = "refresh_token";

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody AuthRequest request
    ){
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/signup")
    public ResponseEntity<UserResponse> signUp(
            @RequestBody SignUpRequest request
    ) {
        User user = userService.signUp(request);
        UserResponse userResponse = new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getRole()
        );
        return ResponseEntity.ok(userResponse);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletRequest request, HttpServletResponse response) {
        CookieUtil.deleteCookie(request, response, REFRESH_TOKEN_COOKIE_NAME);
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok().build();
    }
}
