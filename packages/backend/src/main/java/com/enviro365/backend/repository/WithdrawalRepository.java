package com.enviro365.backend.repository;

import com.enviro365.backend.model.Withdrawal;
import com.enviro365.backend.model.WithdrawalStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface WithdrawalRepository extends JpaRepository<Withdrawal, Long> {
    List<Withdrawal> findByInvestorId(Long investorId);
    List<Withdrawal> findByInvestorIdAndStatus(Long investorId, WithdrawalStatus status);
    List<Withdrawal> findByInvestorIdAndCreatedAtBetween(Long investorId, LocalDateTime start, LocalDateTime end);
}
