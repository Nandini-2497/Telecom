package com.project.Telecom.Controller;

import com.project.Telecom.Dto.SimActivationRequest;
import com.project.Telecom.Dto.SimCardDto;
import com.project.Telecom.Entity.SimCard;
import com.project.Telecom.Entity.SimStatus;
import com.project.Telecom.Service.SimCardService;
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
@RequestMapping("/api/sim-cards")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "SIM Card Management", description = "APIs for managing SIM card activation and verification")
public class SimCardController {
    
    private final SimCardService simCardService;
    private final ModelMapper modelMapper;
    
    @PostMapping("/activate")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create and activate SIM card", description = "Creates a new SIM card for a user (Admin only)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "SIM card created successfully",
                    content = @Content(schema = @Schema(implementation = SimCardDto.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input data"),
        @ApiResponse(responseCode = "403", description = "Access denied - Admin role required")
    })
    public ResponseEntity<SimCardDto> createSimCard(
            @Parameter(description = "SIM activation request", required = true)
            @Valid @RequestBody SimActivationRequest request) {
        log.info("Creating SIM card for user ID: {}", request.getUserId());
        
        SimCard simCard = simCardService.createSimCard(
                request.getUserId(), 
                request.getSimType().name(), 
                request.getActivationNotes()
        );
        
        SimCardDto simCardDto = modelMapper.map(simCard, SimCardDto.class);
        return ResponseEntity.status(HttpStatus.CREATED).body(simCardDto);
    }
    
    @PutMapping("/{id}/activate")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Activate SIM card", description = "Activates an existing SIM card (Admin only)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "SIM card activated successfully"),
        @ApiResponse(responseCode = "404", description = "SIM card not found"),
        @ApiResponse(responseCode = "403", description = "Access denied - Admin role required")
    })
    public ResponseEntity<SimCardDto> activateSimCard(
            @Parameter(description = "SIM card ID", required = true)
            @PathVariable("id") Long id) {
        log.info("Activating SIM card with ID: {}", id);
        
        SimCard simCard = simCardService.activateSimCard(id);
        SimCardDto simCardDto = modelMapper.map(simCard, SimCardDto.class);
        return ResponseEntity.ok(simCardDto);
    }
    
    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update SIM card status", description = "Updates the status of a SIM card (Admin only)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "SIM card status updated successfully"),
        @ApiResponse(responseCode = "404", description = "SIM card not found"),
        @ApiResponse(responseCode = "403", description = "Access denied - Admin role required")
    })
    public ResponseEntity<SimCardDto> updateSimCardStatus(
            @Parameter(description = "SIM card ID", required = true)
            @PathVariable("id") Long id,
            @Parameter(description = "New status", required = true)
            @RequestParam SimStatus status,
            @Parameter(description = "Status notes")
            @RequestParam(required = false) String notes) {
        log.info("Updating SIM card status to {} for ID: {}", status, id);
        
        SimCard simCard = simCardService.updateSimCardStatus(id, status, notes);
        SimCardDto simCardDto = modelMapper.map(simCard, SimCardDto.class);
        return ResponseEntity.ok(simCardDto);
    }
    
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all SIM cards", description = "Retrieves all SIM cards (Admin only)")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved SIM cards")
    public ResponseEntity<List<SimCardDto>> getAllSimCards() {
        log.info("Fetching all SIM cards");
        List<SimCard> simCards = simCardService.getAllSimCards();
        List<SimCardDto> simCardDtos = simCards.stream()
                .map(simCard -> modelMapper.map(simCard, SimCardDto.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(simCardDtos);
    }
    
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    @Operation(summary = "Get SIM cards by user ID", description = "Retrieves SIM cards for a specific user")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved SIM cards"),
        @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<SimCardDto>> getSimCardsByUserId(
            @Parameter(description = "User ID", required = true)
            @PathVariable("userId") Long userId) {
        log.info("Fetching SIM cards for user ID: {}", userId);
        List<SimCard> simCards = simCardService.getSimCardsByUserId(userId);
        List<SimCardDto> simCardDtos = simCards.stream()
                .map(simCard -> modelMapper.map(simCard, SimCardDto.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(simCardDtos);
    }
    
    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get SIM cards by status", description = "Retrieves SIM cards with a specific status (Admin only)")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved SIM cards")
    public ResponseEntity<List<SimCardDto>> getSimCardsByStatus(
            @Parameter(description = "SIM card status", required = true)
            @PathVariable("status") SimStatus status) {
        log.info("Fetching SIM cards with status: {}", status);
        List<SimCard> simCards = simCardService.getSimCardsByStatus(status);
        List<SimCardDto> simCardDtos = simCards.stream()
                .map(simCard -> modelMapper.map(simCard, SimCardDto.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(simCardDtos);
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get SIM card by ID", description = "Retrieves a specific SIM card by ID (Admin only)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved SIM card"),
        @ApiResponse(responseCode = "404", description = "SIM card not found"),
        @ApiResponse(responseCode = "403", description = "Access denied - Admin role required")
    })
    public ResponseEntity<SimCardDto> getSimCardById(
            @Parameter(description = "SIM card ID", required = true)
            @PathVariable("id") Long id) {
        log.info("Fetching SIM card with ID: {}", id);
        SimCard simCard = simCardService.getSimCardById(id);
        SimCardDto simCardDto = modelMapper.map(simCard, SimCardDto.class);
        return ResponseEntity.ok(simCardDto);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete SIM card", description = "Deletes a SIM card (Admin only)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "SIM card deleted successfully"),
        @ApiResponse(responseCode = "404", description = "SIM card not found"),
        @ApiResponse(responseCode = "403", description = "Access denied - Admin role required")
    })
    public ResponseEntity<Void> deleteSimCard(
            @Parameter(description = "SIM card ID", required = true)
            @PathVariable("id") Long id) {
        log.info("Deleting SIM card with ID: {}", id);
        simCardService.deleteSimCard(id);
        return ResponseEntity.noContent().build();
    }
} 