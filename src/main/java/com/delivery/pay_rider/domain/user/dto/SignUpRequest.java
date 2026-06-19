package com.delivery.pay_rider.domain.user.dto;

import com.delivery.pay_rider.domain.user.entity.UserRole; // 이전에 만드신 Enum 위치에 맞게 임포트하세요.
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "회원가입 요청 정보")
public class SignUpRequest {

    @Schema(description = "사용자 이메일 (로그인 ID로 사용)", example = "user@payrider.com")
    @NotBlank(message = "이메일은 필수 입력 항목입니다.")
    @Email(message = "올바른 이메일 형식이 아닙니다.")
    private String email;

    @Schema(description = "비밀번호 (8자 이상)", example = "password1234")
    @NotBlank(message = "비밀번호는 필수 입력 항목입니다.")
    @Size(min = 8, message = "비밀번호는 최소 8자 이상이어야 합니다.")
    private String password;

    @Schema(description = "사용자 이름 또는 매장명", example = "홍길동")
    @NotBlank(message = "이름은 필수 입력 항목입니다.")
    private String name;

    @Schema(description = "회원 역할 (USER: 이용자, STORE: 점주, RIDER: 라이더, ADMIN: 관리자,)", example = "USER")
    @NotNull(message = "역할(Role) 선택은 필수입니다.")
    private UserRole role;
}