package com.project.Telecom.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "sim_cards")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimCard {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "SIM number is required")
    @Pattern(regexp = "^[0-9]{19}$", message = "SIM number must be 19 digits")
    @Column(unique = true, nullable = false, length = 19)
    private String simNumber;
    
    @NotBlank(message = "ICCID is required")
    @Pattern(regexp = "^[0-9]{20}$", message = "ICCID must be 20 digits")
    @Column(unique = true, nullable = false, length = 20)
    private String iccid;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private SimStatus status;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    private LocalDateTime activatedAt;
    
    @Column(length = 500)
    private String activationNotes;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private SimType type;
    
    @Column(nullable = false)
    private Boolean isActive;
} 