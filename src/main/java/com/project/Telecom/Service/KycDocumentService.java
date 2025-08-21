package com.project.Telecom.Service;

import com.project.Telecom.Entity.DocumentStatus;
import com.project.Telecom.Entity.DocumentType;
import com.project.Telecom.Entity.KycDocument;
import com.project.Telecom.Entity.User;
import com.project.Telecom.Exceptions.ResourceNotFoundException;
import com.project.Telecom.Repository.KycDocumentRepository;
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
public class KycDocumentService {
    
    private final KycDocumentRepository kycDocumentRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;
    
    public KycDocument uploadKycDocument(KycDocument kycDocument) {
        log.info("Uploading KYC document for user ID: {}", kycDocument.getUser().getId());
        
        kycDocument.setStatus(DocumentStatus.PENDING);
        kycDocument.setUploadedAt(LocalDateTime.now());
        
        KycDocument savedDocument = kycDocumentRepository.save(kycDocument);
        log.info("KYC document uploaded successfully with ID: {}", savedDocument.getId());
        
        // Send notification to admin for review
        notificationService.sendKycDocumentUploadedNotification(kycDocument.getUser(), savedDocument);
        
        return savedDocument;
    }
    
    public KycDocument verifyKycDocument(Long documentId, DocumentStatus status, String notes, String verifiedBy) {
        log.info("Verifying KYC document with ID: {}", documentId);
        
        KycDocument document = kycDocumentRepository.findById(documentId)
                .orElseThrow(() -> new ResourceNotFoundException("KYC document not found with ID: " + documentId));
        
        document.setStatus(status);
        document.setVerificationNotes(notes);
        document.setVerifiedBy(verifiedBy);
        document.setVerifiedAt(LocalDateTime.now());
        
        KycDocument verifiedDocument = kycDocumentRepository.save(document);
        log.info("KYC document verification completed with status: {}", status);
        
        // Send notification to user about verification result
        notificationService.sendKycVerificationNotification(document.getUser(), verifiedDocument);
        
        return verifiedDocument;
    }
    
    public KycDocument simulateOcrVerification(Long documentId) {
        log.info("Simulating OCR verification for document ID: {}", documentId);
        
        KycDocument document = kycDocumentRepository.findById(documentId)
                .orElseThrow(() -> new ResourceNotFoundException("KYC document not found with ID: " + documentId));
        
        // Simulate OCR processing with random success/failure
        Random random = new Random();
        boolean ocrSuccess = random.nextBoolean();
        
        if (ocrSuccess) {
            document.setStatus(DocumentStatus.UNDER_REVIEW);
            log.info("OCR verification successful, document under review");
        } else {
            document.setStatus(DocumentStatus.INVALID);
            document.setRejectionReason("OCR verification failed - document unclear or invalid");
            log.info("OCR verification failed");
        }
        
        document.setVerifiedAt(LocalDateTime.now());
        
        KycDocument processedDocument = kycDocumentRepository.save(document);
        
        // Send notification about OCR result
        notificationService.sendOcrVerificationNotification(document.getUser(), processedDocument);
        
        return processedDocument;
    }
    
    public List<KycDocument> getAllKycDocuments() {
        log.info("Fetching all KYC documents");
        return kycDocumentRepository.findAll();
    }
    
    public List<KycDocument> getKycDocumentsByUserId(Long userId) {
        log.info("Fetching KYC documents for user ID: {}", userId);
        return kycDocumentRepository.findByUserId(userId);
    }
    
    public List<KycDocument> getKycDocumentsByStatus(DocumentStatus status) {
        log.info("Fetching KYC documents with status: {}", status);
        return kycDocumentRepository.findByStatus(status);
    }
    
    public KycDocument getKycDocumentById(Long id) {
        log.info("Fetching KYC document with ID: {}", id);
        return kycDocumentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("KYC document not found with ID: " + id));
    }
    
    public boolean isKycVerified(Long userId) {
        log.info("Checking KYC verification status for user ID: {}", userId);
        
        long verifiedDocumentsCount = kycDocumentRepository.countVerifiedDocumentsByUserId(userId);
        return verifiedDocumentsCount > 0;
    }
    
    public void deleteKycDocument(Long id) {
        log.info("Deleting KYC document with ID: {}", id);
        KycDocument document = kycDocumentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("KYC document not found with ID: " + id));
        
        kycDocumentRepository.delete(document);
        log.info("KYC document deleted successfully");
    }
} 