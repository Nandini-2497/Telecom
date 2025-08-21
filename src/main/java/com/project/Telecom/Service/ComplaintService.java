package com.project.Telecom.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.Telecom.Dto.ComplaintDto;
import com.project.Telecom.Entity.Complaint;
import com.project.Telecom.Entity.ComplaintStatus;
import com.project.Telecom.Entity.User;
import com.project.Telecom.Repository.ComplaintRepository;
import com.project.Telecom.Repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class ComplaintService{

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private UserRepository userRepository;

    private ComplaintDto mapToDTO(Complaint c) {
        ComplaintDto dto = new ComplaintDto();
        dto.setId(c.getId());
        dto.setTitle(c.getTitle());
        dto.setDescription(c.getDescription());
        dto.setComplaintStatus(c.getComplaintStatus());
        dto.setCreated_At(c.getCreated_At());
        dto.setResolved_At(c.getResolved_At());
        return dto;
    }

    
    public ComplaintDto raiseComplaint(ComplaintDto dto, Long userId) {
        Complaint complaint = new Complaint();
        complaint.setTitle(dto.getTitle());
        complaint.setDescription(dto.getDescription());
        complaint.setComplaintStatus(ComplaintStatus.open);
        complaint.setCreated_At(LocalDateTime.now());

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        complaint.setUser(user);
        complaintRepository.save(complaint);

        return mapToDTO(complaint);
    }

    
    public List<ComplaintDto> getUserComplaints(Long userId) {
        return complaintRepository.findByUserId(userId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    
    public List<ComplaintDto> getAllComplaints() {
        return complaintRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public ComplaintDto updateComplaintStatus(Long id, String newStatus) {
        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        ComplaintStatus status = ComplaintStatus.valueOf(newStatus.toUpperCase());

        complaint.setComplaintStatus(status);
        if (status == ComplaintStatus.Resolved) {
            complaint.setResolved_At(LocalDateTime.now());
        }

        complaintRepository.save(complaint);
        return mapToDTO(complaint);
    }
}
	
