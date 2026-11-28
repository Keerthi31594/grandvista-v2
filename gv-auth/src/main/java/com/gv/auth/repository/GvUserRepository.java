package com.gv.auth.repository;

import com.gv.auth.entity.GvUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface GvUserRepository extends JpaRepository<GvUser, Long> {
    Optional<GvUser> findByUsername(String username);
}