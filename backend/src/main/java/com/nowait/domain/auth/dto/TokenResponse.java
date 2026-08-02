package com.nowait.domain.auth.dto;

import com.nowait.domain.user.type.UserRole;

/*
 * 로그인/refresh 응답 바디 — accessToken은 담지 않는다.
 * accessToken은 httpOnly 쿠키로만 전달되며(AuthController), 프론트가 JS로 접근할 수 없어야
 * XSS 시 토큰 탈취를 막는 의미가 있다. body에 원문을 실으면 그 방어가 무력화된다.
 */
public record TokenResponse(
    String tokenType,
    Long userId,
    String email,
    String name,
    UserRole role) {
  public static TokenResponse bearer(Long userId, String email, String name, UserRole role) {
    return new TokenResponse("Bearer", userId, email, name, role);
  }
}
