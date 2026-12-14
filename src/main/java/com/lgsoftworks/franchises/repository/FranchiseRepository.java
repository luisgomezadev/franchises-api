package com.lgsoftworks.franchises.repository;

import com.lgsoftworks.franchises.model.Franchise;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FranchiseRepository extends JpaRepository<Franchise, Long> {
}
