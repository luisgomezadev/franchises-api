package com.lgsoftworks.franchises.service;

import com.lgsoftworks.franchises.dto.BranchResponse;

public interface BranchService {
    BranchResponse create(Long franchiseId, String name);
    BranchResponse rename(Long franchiseId, Long branchId, String name);
}
