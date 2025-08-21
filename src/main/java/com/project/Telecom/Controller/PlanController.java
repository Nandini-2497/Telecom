package com.project.Telecom.Controller;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.Telecom.Dto.PlanDto;
import com.project.Telecom.Entity.Plan;
import com.project.Telecom.Exceptions.ResourceNotFoundException;
import com.project.Telecom.Service.PlanService;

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

@RestController
@RequestMapping("/api/plans")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Plan Management", description = "APIs for managing recharge plans")
public class PlanController {
    
    private final PlanService planService;
    private final ModelMapper modelMapper;
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create a new plan", description = "Creates a new recharge plan with the provided details (Admin only)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Plan created successfully",
                    content = @Content(schema = @Schema(implementation = PlanDto.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input data"),
        @ApiResponse(responseCode = "403", description = "Access denied - Admin role required")
    })
    public ResponseEntity<PlanDto> createPlan(
            @Parameter(description = "Plan details", required = true)
            @Valid @RequestBody PlanDto planDto) {
        log.info("Creating new plan: {}", planDto.getName());
        Plan plan = modelMapper.map(planDto, Plan.class);
        Plan savedPlan = planService.addPlan(plan);
        PlanDto savedPlanDto = modelMapper.map(savedPlan, PlanDto.class);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPlanDto);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update plan", description = "Updates an existing plan with the provided details (Admin only)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Plan updated successfully"),
        @ApiResponse(responseCode = "404", description = "Plan not found"),
        @ApiResponse(responseCode = "400", description = "Invalid input data"),
        @ApiResponse(responseCode = "403", description = "Access denied - Admin role required")
    })
    public ResponseEntity<PlanDto> updatePlan(
            @Parameter(description = "Plan ID", required = true)
            @PathVariable("id") Long id,
            @Parameter(description = "Updated plan details", required = true)
            @Valid @RequestBody PlanDto planDto) throws Exception {
        log.info("Updating plan with ID: {}", id);
        Plan plan = modelMapper.map(planDto, Plan.class);
        Plan updatedPlan = planService.updatePlan(id, plan);
        PlanDto updatedPlanDto = modelMapper.map(updatedPlan, PlanDto.class);
        return ResponseEntity.ok(updatedPlanDto);
    }
    
    @GetMapping
    @Operation(summary = "Get all plans", description = "Retrieves a list of all recharge plans (Public)")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved plans")
    public ResponseEntity<List<PlanDto>> getAllPlans() {
        log.info("Fetching all plans");
        List<Plan> planList = planService.getAllPlans();
        List<PlanDto> planDtoList = planList.stream()
                .map(plan -> modelMapper.map(plan, PlanDto.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(planDtoList);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get plan by ID", description = "Retrieves a specific plan by its ID (Public)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved plan"),
        @ApiResponse(responseCode = "404", description = "Plan not found")
    })
    public ResponseEntity<PlanDto> getPlanById(
            @Parameter(description = "Plan ID", required = true)
            @PathVariable("id") Long id) throws ResourceNotFoundException {
        log.info("Fetching plan with ID: {}", id);
        Plan plan = planService.getPlanById(id);
        PlanDto planDto = modelMapper.map(plan, PlanDto.class);
        return ResponseEntity.ok(planDto);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete plan", description = "Deletes a plan by its ID (Admin only)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Plan deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Plan not found"),
        @ApiResponse(responseCode = "403", description = "Access denied - Admin role required")
    })
    public ResponseEntity<Void> deletePlan(
            @Parameter(description = "Plan ID", required = true)
            @PathVariable("id") Long id) throws ResourceNotFoundException {
        log.info("Deleting plan with ID: {}", id);
        planService.deletePlan(id);
        return ResponseEntity.noContent().build();
    }
}
