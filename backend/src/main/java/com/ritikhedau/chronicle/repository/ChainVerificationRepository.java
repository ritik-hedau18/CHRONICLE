package com.ritikhedau.chronicle.repository;

import com.ritikhedau.chronicle.entity.ChainVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ChainVerificationRepository extends JpaRepository<ChainVerification, Long> {
    List<ChainVerification> findAllByOrderByRunAtDesc();
// minor tweak: performance check updates
}
