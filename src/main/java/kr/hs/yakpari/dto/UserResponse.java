package kr.hs.yakpari.dto;

import kr.hs.yakpari.domain.UserRole;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class UserResponse {
    private Long id;
    private String email;
    private UserRole role;
}
