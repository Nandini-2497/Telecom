package com.project.Telecom.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.Telecom.Entity.Plan;
import com.project.Telecom.Exceptions.ResourceNotFoundException;
import com.project.Telecom.Repository.PlanRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class PlanService {
    
    private final PlanRepository planRepository;
    
    public Plan addPlan(Plan plan) {
        log.info("Adding new plan: {}", plan.getName());
        Plan savedPlan = planRepository.save(plan);
        log.info("Plan added successfully with ID: {}", savedPlan.getId());
        return savedPlan;
    }
    
    public Plan updatePlan(Long id, Plan planDetails) throws ResourceNotFoundException {
        log.info("Updating plan with ID: {}", id);
        Plan plan = planRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found with ID: " + id));
        
        plan.setName(planDetails.getName());
        plan.setValidity(planDetails.getValidity());
        plan.setPrice(planDetails.getPrice());
        plan.setType(planDetails.getType());
        plan.setDescription(planDetails.getDescription());
        
        Plan updatedPlan = planRepository.save(plan);
        log.info("Plan updated successfully with ID: {}", updatedPlan.getId());
        return updatedPlan;
    }

    public List<Plan> getAllPlans() {
        log.info("Fetching all plans");
        List<Plan> plans = planRepository.findAll();
        log.info("Found {} plans", plans.size());
        return plans;
    }
    
    public Plan getPlanById(Long id) throws ResourceNotFoundException {
        log.info("Fetching plan with ID: {}", id);
        return planRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found with ID: " + id));
    }
    
    public void deletePlan(Long id) throws ResourceNotFoundException {
        log.info("Deleting plan with ID: {}", id);
        Plan plan = planRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found with ID: " + id));
        
        planRepository.delete(plan);
        log.info("Plan deleted successfully with ID: {}", id);
    }
}
