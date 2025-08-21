package com.project.Telecom.Entity;

public enum DocumentStatus {
    PENDING,        // Document uploaded, waiting for verification
    UNDER_REVIEW,   // Document under review by admin
    VERIFIED,       // Document verified successfully
    REJECTED,       // Document rejected
    EXPIRED,        // Document expired
    INVALID         // Document invalid or fake
} 