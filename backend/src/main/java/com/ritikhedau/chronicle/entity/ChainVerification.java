package com.ritikhedau.chronicle.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "chain_verifications")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChainVerification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime runAt;
    private Long verifiedCount;
    private String status; // VALID, TAMPERED
    private Long failedEventId;
    private String errorMessage;
}
