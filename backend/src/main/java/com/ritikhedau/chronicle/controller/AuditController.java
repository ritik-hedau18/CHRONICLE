package com.ritikhedau.chronicle.controller;
import com.ritikhedau.chronicle.entity.AuditEvent;
import com.ritikhedau.chronicle.service.AuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/audit")
public class AuditController {
    @Autowired private AuditService auditService;

    @PostMapping("/log")
    public ResponseEntity<AuditEvent> logEvent(@RequestBody AuditEvent event) {
        return ResponseEntity.ok(auditService.logEvent(event));
    }

    @GetMapping("/verify")
    public ResponseEntity<Boolean> verifyLedger() {
        return ResponseEntity.ok(auditService.verifyChainIntegrity());
    }

    @GetMapping("/history")
    public ResponseEntity<List<AuditEvent>> getHistory() {
        return ResponseEntity.ok(auditService.getHistory());
    }
}