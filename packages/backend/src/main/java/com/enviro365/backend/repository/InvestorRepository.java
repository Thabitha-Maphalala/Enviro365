package com.enviro365.backend.repository;

import com.enviro365.backend.model.Investor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InvestorRepository extends JpaRepository<Investor, Long> {
    Optional<Investor> findByInvestorId(String investorId);
    Optional<Investor> findBySaId(String saId);
    Optional<Investor> findByEmail(String email);
    Optional<Investor> findByUsername(String username);
}
