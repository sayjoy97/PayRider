package com.delivery.pay_rider.domain.user.entity;

import lombok.Getter;

@Getter
public enum UserRole {

    ADMIN("ROLE_ADMIN", "관리자"),
    USER("ROLE_USER", "이용자"),
    RIDER("ROLE_RIDER", "라이더"),
    STORE("ROLE_STORE", "점주");

    private final String authority;
    private final String description;

    UserRole(String authority, String description) {
        this.authority = authority;
        this.description = description;
    }
}