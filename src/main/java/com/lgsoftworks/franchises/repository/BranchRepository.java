package com.lgsoftworks.franchises.repository;

import com.lgsoftworks.franchises.model.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BranchRepository extends JpaRepository<Branch, Long> {

    Optional<Branch> findByIdAndFranchiseId(Long id, Long franchiseId);

}
