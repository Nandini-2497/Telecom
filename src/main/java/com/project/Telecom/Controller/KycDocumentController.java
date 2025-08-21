package com.project.Telecom.Controller;

import com.project.Telecom.Dto.KycDocumentDto;
import com.project.Telecom.Entity.DocumentStatus;
import com.project.Telecom.Entity.KycDocument;
import com.project.Telecom.Service.KycDocumentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/kyc")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "KYC Document Management", description = "APIs for managing KYC document upload and verification")
public class KycDocumentController {
    
    private final KycDocumentService kycDocumentService;
    private final ModelMapper modelMapper;
    
    @PostMapping("/upload")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    @Operation(summary = "Upload KYC document", description = "Uploads a KYC document for verification")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "KYC document uploaded successfully",
                    content = @Content(schema = @Schema(implementation = KycDocumentDto.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input data"),
        @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<KycDocumentDto> uploadKycDocument(
            @Parameter(description = "KYC document details", required = true)
            @Valid @RequestBody KycDocumentDto kycDocumentDto) {
        log.info("Uploading KYC document for user ID: {}", kycDocumentDto.getUserId());
        
        KycDocument kycDocument = modelMapper.map(kycDocumentDto, KycDocument.class);
        KycDocument savedDocument = kycDocumentService.uploadKycDocument(kycDocument);
        KycDocumentDto savedDto = modelMapper.map(savedDocument, KycDocumentDto.class);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDto);
    }
    
    @PostMapping("/{id}/verify")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Verify KYC document", description = "Verifies a KYC document (Admin only)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "KYC document verified successfully"),
        @ApiResponse(responseCode = "404", description = "KYC document not found"),
        @ApiResponse(responseCode = "403", description = "Access denied - Admin role required")
    })
    public ResponseEntity<KycDocumentDto> verifyKycDocument(
            @Parameter(description = "KYC document ID", required = true)
            @PathVariable("id") Long id,
            @Parameter(description = "Verification status", required = true)
            @RequestParam DocumentStatus status,
            @Parameter(description = "Verification notes")
            @RequestParam(required = false) String notes,
            @Parameter(description = "Verified by")
            @RequestParam(required = false) String verifiedBy) {
        log.info("Verifying KYC document with ID: {}", id);
        
        KycDocument verifiedDocument = kycDocumentService.verifyKycDocument(id, status, notes, verifiedBy);
        KycDocumentDto verifiedDto = modelMapper.map(verifiedDocument, KycDocumentDto.class);
        return ResponseEntity.ok(verifiedDto);
    }
    
    @PostMapping("/{id}/ocr")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Simulate OCR verification", description = "Simulates OCR verification for a KYC document (Admin only)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "OCR verification completed"),
        @ApiResponse(responseCode = "404", description = "KYC document not found"),
        @ApiResponse(responseCode = "403", description = "Access denied - Admin role required")
    })
    public ResponseEntity<KycDocumentDto> simulateOcrVerification(
            @Parameter(description = "KYC document ID", required = true)
            @PathVariable("id") Long id) {
        log.info("Simulating OCR verification for document ID: {}", id);
        
        KycDocument processedDocument = kycDocumentService.simulateOcrVerification(id);
        KycDocumentDto processedDto = modelMapper.map(processedDocument, KycDocumentDto.class);
        return ResponseEntity.ok(processedDto);
    }
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all KYC documents", description = "Retrieves all KYC documents (Admin only)")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved KYC documents")
    public ResponseEntity<List<KycDocumentDto>> getAllKycDocuments() {
        log.info("Fetching all KYC documents");
        List<KycDocument> documents = kycDocumentService.getAllKycDocuments();
        List<KycDocumentDto> documentDtos = documents.stream()
                .map(document -> modelMapper.map(document, KycDocumentDto.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(documentDtos);
    }
    
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Get KYC documents by user ID", description = "Retrieves KYC documents for a specific user")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved KYC documents"),
        @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<KycDocumentDto>> getKycDocumentsByUserId(
            @Parameter(description = "User ID", required = true)
            @PathVariable("userId") Long userId) {
        log.info("Fetching KYC documents for user ID: {}", userId);
        List<KycDocument> documents = kycDocumentService.getKycDocumentsByUserId(userId);
        List<KycDocumentDto> documentDtos = documents.stream()
                .map(document -> modelMapper.map(document, KycDocumentDto.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(documentDtos);
    }
    
    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get KYC documents by status", description = "Retrieves KYC documents with a specific status (Admin only)")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved KYC documents")
    public ResponseEntity<List<KycDocumentDto>> getKycDocumentsByStatus(
            @Parameter(description = "Document status", required = true)
            @PathVariable("status") DocumentStatus status) {
        log.info("Fetching KYC documents with status: {}", status);
        List<KycDocument> documents = kycDocumentService.getKycDocumentsByStatus(status);
        List<KycDocumentDto> documentDtos = documents.stream()
                .map(document -> modelMapper.map(document, KycDocumentDto.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(documentDtos);
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get KYC document by ID", description = "Retrieves a specific KYC document by ID (Admin only)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved KYC document"),
        @ApiResponse(responseCode = "404", description = "KYC document not found"),
        @ApiResponse(responseCode = "403", description = "Access denied - Admin role required")
    })
    public ResponseEntity<KycDocumentDto> getKycDocumentById(
            @Parameter(description = "KYC document ID", required = true)
            @PathVariable("id") Long id) {
        log.info("Fetching KYC document with ID: {}", id);
        KycDocument document = kycDocumentService.getKycDocumentById(id);
        KycDocumentDto documentDto = modelMapper.map(document, KycDocumentDto.class);
        return ResponseEntity.ok(documentDto);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete KYC document", description = "Deletes a KYC document (Admin only)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "KYC document deleted successfully"),
        @ApiResponse(responseCode = "404", description = "KYC document not found"),
        @ApiResponse(responseCode = "403", description = "Access denied - Admin role required")
    })
    public ResponseEntity<Void> deleteKycDocument(
            @Parameter(description = "KYC document ID", required = true)
            @PathVariable("id") Long id) {
        log.info("Deleting KYC document with ID: {}", id);
        kycDocumentService.deleteKycDocument(id);
        return ResponseEntity.noContent().build();
    }
} 