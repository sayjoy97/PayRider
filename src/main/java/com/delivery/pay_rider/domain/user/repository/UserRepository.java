package com.delivery.pay_rider.domain.user.repository;

import com.delivery.pay_rider.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // 이메일 중복 검증 및 가입 여부 확인을 위한 쿼리 메서드
    boolean existsByEmail(String email);

}