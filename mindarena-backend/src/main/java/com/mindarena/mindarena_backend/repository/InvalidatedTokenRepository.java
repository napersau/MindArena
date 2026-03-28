package com.mindarena.mindarena_backend.repository;

import com.mindarena.mindarena_backend.entity.InvalidatedToken;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvalidatedTokenRepository extends JpaRepository<InvalidatedToken, String> {
}
