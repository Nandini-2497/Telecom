package com.project.Telecom.Service;

import com.project.Telecom.Entity.SimCard;
import com.project.Telecom.Entity.SimStatus;
import com.project.Telecom.Entity.User;
import com.project.Telecom.Exceptions.ResourceNotFoundException;
import com.project.Telecom.Repository.SimCardRepository;
import com.project.Telecom.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class SimCardService {
    
    private final SimCardRepository simCardRepository;
    private final UserRepository userRepository;
    private final KycDocumentService kycDocumentService;
    private final NotificationService notificationService;
    
    public SimCard createSimCard(Long userId, String simType, String activationNotes) {
        log.info("Creating SIM card for user ID: {}", userId);
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
        
        // Generate unique SIM number and ICCID
        String simNumber = generateSimNumber();
        String iccid = generateIccid();
        
        SimCard simCard = SimCard.builder()
                .simNumber(simNumber)
                .iccid(iccid)
                .status(SimStatus.PENDING_ACTIVATION)
                .user(user)
                .createdAt(LocalDateTime.now())
                .type(com.project.Telecom.Entity.SimType.valueOf(simType.toUpperCase()))
                .isActive(false)
                .activationNotes(activationNotes)
                .build();
        
        SimCard savedSimCard = simCardRepository.save(simCard);
        log.info("SIM card created successfully with ID: {}", savedSimCard.getId());
        
        // Send notification to user
        notificationService.sendSimCardCreatedNotification(user, savedSimCard);
        
        return savedSimCard;
    }
    
    public SimCard activateSimCard(Long simCardId) {
        log.info("Activating SIM card with ID: {}", simCardId);
        
        SimCard simCard = simCardRepository.findById(simCardId)
                .orElseThrow(() -> new ResourceNotFoundException("SIM card not found with ID: " + simCardId));
        
        // Check if KYC is verified
        if (!kycDocumentService.isKycVerified(simCard.getUser().getId())) {
            throw new RuntimeException("KYC verification required before activation");
        }
        
        simCard.setStatus(SimStatus.ACTIVATED);
        simCard.setActivatedAt(LocalDateTime.now());
        simCard.setIsActive(true);
        
        SimCard activatedSimCard = simCardRepository.save(simCard);
        log.info("SIM card activated successfully with ID: {}", activatedSimCard.getId());
        
        // Send activation notification
        notificationService.sendSimCardActivatedNotification(simCard.getUser(), activatedSimCard);
        
        return activatedSimCard;
    }
    
    public SimCard updateSimCardStatus(Long simCardId, SimStatus status, String notes) {
        log.info("Updating SIM card status to {} for ID: {}", status, simCardId);
        
        SimCard simCard = simCardRepository.findById(simCardId)
                .orElseThrow(() -> new ResourceNotFoundException("SIM card not found with ID: " + simCardId));
        
        simCard.setStatus(status);
        if (notes != null) {
            simCard.setActivationNotes(notes);
        }
        
        if (status == SimStatus.ACTIVATED) {
            simCard.setActivatedAt(LocalDateTime.now());
            simCard.setIsActive(true);
        }
        
        SimCard updatedSimCard = simCardRepository.save(simCard);
        log.info("SIM card status updated successfully");
        
        return updatedSimCard;
    }
    
    public List<SimCard> getAllSimCards() {
        log.info("Fetching all SIM cards");
        return simCardRepository.findAll();
    }
    
    public List<SimCard> getSimCardsByUserId(Long userId) {
        log.info("Fetching SIM cards for user ID: {}", userId);
        return simCardRepository.findByUserId(userId);
    }
    
    public List<SimCard> getSimCardsByStatus(SimStatus status) {
        log.info("Fetching SIM cards with status: {}", status);
        return simCardRepository.findByStatus(status);
    }
    
    public SimCard getSimCardById(Long id) {
        log.info("Fetching SIM card with ID: {}", id);
        return simCardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SIM card not found with ID: " + id));
    }
    
    public void deleteSimCard(Long id) {
        log.info("Deleting SIM card with ID: {}", id);
        SimCard simCard = simCardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SIM card not found with ID: " + id));
        
        simCardRepository.delete(simCard);
        log.info("SIM card deleted successfully");
    }
    
    private String generateSimNumber() {
        Random random = new Random();
        StringBuilder simNumber = new StringBuilder();
        
        // Generate 19-digit SIM number
        for (int i = 0; i < 19; i++) {
            simNumber.append(random.nextInt(10));
        }
        
        String generatedSimNumber = simNumber.toString();
        
        // Ensure uniqueness
        while (simCardRepository.existsBySimNumber(generatedSimNumber)) {
            simNumber = new StringBuilder();
            for (int i = 0; i < 19; i++) {
                simNumber.append(random.nextInt(10));
            }
            generatedSimNumber = simNumber.toString();
        }
        
        return generatedSimNumber;
    }
    
    private String generateIccid() {
        Random random = new Random();
        StringBuilder iccid = new StringBuilder();
        
        // Generate 20-digit ICCID
        for (int i = 0; i < 20; i++) {
            iccid.append(random.nextInt(10));
        }
        
        String generatedIccid = iccid.toString();
        
        // Ensure uniqueness
        while (simCardRepository.existsByIccid(generatedIccid)) {
            iccid = new StringBuilder();
            for (int i = 0; i < 20; i++) {
                iccid.append(random.nextInt(10));
            }
            generatedIccid = iccid.toString();
        }
        
        return generatedIccid;
    }
} 