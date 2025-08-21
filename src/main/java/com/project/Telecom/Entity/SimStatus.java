package com.project.Telecom.Entity;

public enum SimStatus {
    PENDING_ACTIVATION,    // SIM card created but not activated
    KYC_PENDING,           // Waiting for KYC verification
    KYC_VERIFIED,          // KYC verification completed
    ID_VERIFICATION_PENDING, // Waiting for ID verification
    ID_VERIFIED,           // ID verification completed
    ACTIVATION_IN_PROGRESS, // Activation process started
    ACTIVATED,             // SIM card successfully activated
    SUSPENDED,             // SIM card suspended
    DEACTIVATED,           // SIM card deactivated
    REJECTED               // Application rejected
} 