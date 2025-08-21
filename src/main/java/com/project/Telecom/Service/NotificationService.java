package com.project.Telecom.Service;

import com.project.Telecom.Entity.KycDocument;
import com.project.Telecom.Entity.SimCard;
import com.project.Telecom.Entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {
    
    public void sendSimCardCreatedNotification(User user, SimCard simCard) {
        log.info("=== EMAIL NOTIFICATION ===");
        log.info("To: {}", user.getEmail());
        log.info("Subject: SIM Card Created Successfully");
        log.info("Body: Dear {}, your SIM card has been created successfully. SIM Number: {}, Status: {}. Please complete KYC verification to activate your SIM card.", 
                user.getName(), simCard.getSimNumber(), simCard.getStatus());
        log.info("=== END EMAIL ===");
        
        // Simulate SMS
        log.info("=== SMS NOTIFICATION ===");
        log.info("To: {}", user.getPhone());
        log.info("Message: Your SIM card {} has been created. Complete KYC to activate.", simCard.getSimNumber());
        log.info("=== END SMS ===");
    }
    
    public void sendSimCardActivatedNotification(User user, SimCard simCard) {
        log.info("=== EMAIL NOTIFICATION ===");
        log.info("To: {}", user.getEmail());
        log.info("Subject: SIM Card Activated Successfully");
        log.info("Body: Dear {}, your SIM card has been activated successfully! SIM Number: {}, ICCID: {}. Your SIM card is now ready to use.", 
                user.getName(), simCard.getSimNumber(), simCard.getIccid());
        log.info("=== END EMAIL ===");
        
        // Simulate SMS
        log.info("=== SMS NOTIFICATION ===");
        log.info("To: {}", user.getPhone());
        log.info("Message: Your SIM card {} is now activated and ready to use!", simCard.getSimNumber());
        log.info("=== END SMS ===");
    }
    
    public void sendKycDocumentUploadedNotification(User user, KycDocument document) {
        log.info("=== EMAIL NOTIFICATION ===");
        log.info("To: {}", user.getEmail());
        log.info("Subject: KYC Document Uploaded");
        log.info("Body: Dear {}, your {} document has been uploaded successfully and is under review. We will notify you once the verification is complete.", 
                user.getName(), document.getDocumentType());
        log.info("=== END EMAIL ===");
        
        // Simulate SMS
        log.info("=== SMS NOTIFICATION ===");
        log.info("To: {}", user.getPhone());
        log.info("Message: Your {} document has been uploaded and is under review.", document.getDocumentType());
        log.info("=== END SMS ===");
    }
    
    public void sendKycVerificationNotification(User user, KycDocument document) {
        log.info("=== EMAIL NOTIFICATION ===");
        log.info("To: {}", user.getEmail());
        log.info("Subject: KYC Document Verification {}", document.getStatus());
        log.info("Body: Dear {}, your {} document verification is {}. {}", 
                user.getName(), document.getDocumentType(), document.getStatus(), 
                document.getVerificationNotes() != null ? "Notes: " + document.getVerificationNotes() : "");
        log.info("=== END EMAIL ===");
        
        // Simulate SMS
        log.info("=== SMS NOTIFICATION ===");
        log.info("To: {}", user.getPhone());
        log.info("Message: Your {} document verification is {}.", document.getDocumentType(), document.getStatus());
        log.info("=== END SMS ===");
    }
    
    public void sendOcrVerificationNotification(User user, KycDocument document) {
        log.info("=== EMAIL NOTIFICATION ===");
        log.info("To: {}", user.getEmail());
        log.info("Subject: OCR Verification {}", document.getStatus());
        log.info("Body: Dear {}, OCR verification of your {} document is {}. {}", 
                user.getName(), document.getDocumentType(), document.getStatus(),
                document.getRejectionReason() != null ? "Reason: " + document.getRejectionReason() : "");
        log.info("=== END EMAIL ===");
        
        // Simulate SMS
        log.info("=== SMS NOTIFICATION ===");
        log.info("To: {}", user.getPhone());
        log.info("Message: OCR verification of your {} document is {}.", document.getDocumentType(), document.getStatus());
        log.info("=== END SMS ===");
    }
    
    public void sendSimCardStatusUpdateNotification(User user, SimCard simCard, String previousStatus) {
        log.info("=== EMAIL NOTIFICATION ===");
        log.info("To: {}", user.getEmail());
        log.info("Subject: SIM Card Status Updated");
        log.info("Body: Dear {}, your SIM card status has been updated from {} to {}. SIM Number: {}. {}", 
                user.getName(), previousStatus, simCard.getStatus(), simCard.getSimNumber(),
                simCard.getActivationNotes() != null ? "Notes: " + simCard.getActivationNotes() : "");
        log.info("=== END EMAIL ===");
        
        // Simulate SMS
        log.info("=== SMS NOTIFICATION ===");
        log.info("To: {}", user.getPhone());
        log.info("Message: Your SIM card {} status updated to {}.", simCard.getSimNumber(), simCard.getStatus());
        log.info("=== END SMS ===");
    }
    
    public void sendAdminNotification(String message) {
        log.info("=== ADMIN NOTIFICATION ===");
        log.info("To: admin@telecom.com");
        log.info("Subject: System Alert");
        log.info("Body: {}", message);
        log.info("=== END ADMIN NOTIFICATION ===");
    }
} 