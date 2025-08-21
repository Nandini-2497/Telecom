package com.project.Telecom.Repository;

import com.project.Telecom.Entity.SimCard;
import com.project.Telecom.Entity.SimStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SimCardRepository extends JpaRepository<SimCard, Long> {
    
    Optional<SimCard> findBySimNumber(String simNumber);
    
    Optional<SimCard> findByIccid(String iccid);
    
    List<SimCard> findByUserId(Long userId);
    
    List<SimCard> findByStatus(SimStatus status);
    
    @Query("SELECT s FROM SimCard s WHERE s.user.id = :userId AND s.status = :status")
    List<SimCard> findByUserIdAndStatus(@Param("userId") Long userId, @Param("status") SimStatus status);
    
    boolean existsBySimNumber(String simNumber);
    
    boolean existsByIccid(String iccid);
    
    @Query("SELECT COUNT(s) FROM SimCard s WHERE s.status = :status")
    long countByStatus(@Param("status") SimStatus status);
} 