package com.project.Telecom.Dto;

import com.project.Telecom.Entity.DocumentStatus;
import com.project.Telecom.Entity.DocumentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KycDocumentDto {
    
    private Long id;
    
    private Long userId;
    
    @NotBlank(message = "Document type is required")
    private DocumentType documentType;
    
    @NotBlank(message = "Document number is required")
    private String documentNumber;
    
    @NotBlank(message = "Document holder name is required")
    private String documentHolderName;
    
    @NotNull(message = "Date of birth is required")
    private LocalDateTime dateOfBirth;
    
    @NotNull(message = "Document expiry date is required")
    private LocalDateTime documentExpiryDate;
    
    private String documentFilePath;
    
    private DocumentStatus status;
    
    private LocalDateTime uploadedAt;
    
    private LocalDateTime verifiedAt;
    
    private String verificationNotes;
    
    private String verifiedBy;
    
    private String rejectionReason;
} 