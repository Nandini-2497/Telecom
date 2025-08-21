package com.project.Telecom.Dto;

import com.project.Telecom.Entity.SimStatus;
import com.project.Telecom.Entity.SimType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimCardDto {
    
    private Long id;
    
    @NotBlank(message = "SIM number is required")
    @Pattern(regexp = "^[0-9]{19}$", message = "SIM number must be 19 digits")
    private String simNumber;
    
    @NotBlank(message = "ICCID is required")
    @Pattern(regexp = "^[0-9]{20}$", message = "ICCID must be 20 digits")
    private String iccid;
    
    private SimStatus status;
    
    private Long userId;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime activatedAt;
    
    private String activationNotes;
    
    @NotNull(message = "SIM type is required")
    private SimType type;
    
    private Boolean isActive;
} 