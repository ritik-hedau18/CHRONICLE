package com.ritikhedau.chronicle.dto;

import lombok.Data;

public class AuditDto {

    @Data
    public static class LogEventRequest {
        private String action;
        private String actor;
        private String status;
        private String details;
    }

    @Data
    public static class TamperRequest {
        private Long id;
        private String newDetails;
    }
// minor tweak: performance check updates
}

// minor tweak: update verification rules and configs

// minor tweak: update verification rules and configs at 7785
