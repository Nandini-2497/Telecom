package com.project.Telecom.Repository;

import com.project.Telecom.Entity.DocumentStatus;
import com.project.Telecom.Entity.DocumentType;
import com.project.Telecom.Entity.KycDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface KycDocumentRepository extends JpaRepository<KycDocument, Long> {
    
    List<KycDocument> findByUserId(Long userId);
    
    List<KycDocument> findByStatus(DocumentStatus status);
    
    List<KycDocument> findByDocumentType(DocumentType documentType);
    
    @Query("SELECT k FROM KycDocument k WHERE k.user.id = :userId AND k.documentType = :documentType")
    List<KycDocument> findByUserIdAndDocumentType(@Param("userId") Long userId, @Param("documentType") DocumentType documentType);
    
    @Query("SELECT k FROM KycDocument k WHERE k.user.id = :userId AND k.status = :status")
    List<KycDocument> findByUserIdAndStatus(@Param("userId") Long userId, @Param("status") DocumentStatus status);
    
    Optional<KycDocument> findByUserIdAndDocumentTypeAndStatus(Long userId, DocumentType documentType, DocumentStatus status);
    
    @Query("SELECT COUNT(k) FROM KycDocument k WHERE k.status = :status")
    long countByStatus(@Param("status") DocumentStatus status);
    
    @Query("SELECT COUNT(k) FROM KycDocument k WHERE k.user.id = :userId AND k.status = 'VERIFIED'")
    long countVerifiedDocumentsByUserId(@Param("userId") Long userId);
} 