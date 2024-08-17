package com.ritikhedau.chronicle.repository;

import com.ritikhedau.chronicle.entity.AuditEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface AuditEventRepository extends JpaRepository<AuditEvent, Long> {
    
    @Query("SELECT a FROM AuditEvent a ORDER BY a.id DESC LIMIT 1")
    Optional<AuditEvent> findLatestEvent();

    List<AuditEvent> findAllByOrderByIdAsc();
}
