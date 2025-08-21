package com.project.Telecom.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "kyc_documents")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KycDocument {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "User is required")
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @NotBlank(message = "Document type is required")
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private DocumentType documentType;
    
    @NotBlank(message = "Document number is required")
    @Column(nullable = false)
    private String documentNumber;
    
    @NotBlank(message = "Document holder name is required")
    @Column(nullable = false)
    private String documentHolderName;
    
    @Column(nullable = false)
    private LocalDateTime dateOfBirth;
    
    @Column(nullable = false)
    private LocalDateTime documentExpiryDate;
    
    @NotBlank(message = "Document file path is required")
    @Column(nullable = false)
    private String documentFilePath;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private DocumentStatus status;
    
    @Column(nullable = false)
    private LocalDateTime uploadedAt;
    
    private LocalDateTime verifiedAt;
    
    @Column(length = 500)
    private String verificationNotes;
    
    @Column(length = 100)
    private String verifiedBy;
    
    @Column(length = 500)
    private String rejectionReason;
} 