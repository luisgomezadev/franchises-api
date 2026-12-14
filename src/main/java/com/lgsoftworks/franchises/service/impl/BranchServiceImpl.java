package com.lgsoftworks.franchises.service.impl;

import com.lgsoftworks.franchises.dto.BranchResponse;
import com.lgsoftworks.franchises.exception.ResourceNotFoundException;
import com.lgsoftworks.franchises.model.Branch;
import com.lgsoftworks.franchises.model.Franchise;
import com.lgsoftworks.franchises.repository.BranchRepository;
import com.lgsoftworks.franchises.repository.FranchiseRepository;
import com.lgsoftworks.franchises.service.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class BranchServiceImpl implements BranchService {

    private final FranchiseRepository franchises;
    private final BranchRepository branches;

    @Override
    public BranchResponse create(Long franchiseId, String name) {
        Franchise franchise = franchises.findById(franchiseId)
                .orElseThrow(() -> new ResourceNotFoundException("la franquicia", franchiseId));
        return BranchResponse.from(branches.save(new Branch(franchise, name)));
    }

    @Override
    public BranchResponse rename(Long franchiseId, Long branchId, String name) {
        Branch branch = branches.findByIdAndFranchiseId(branchId, franchiseId)
                .orElseThrow(() -> new ResourceNotFoundException("la sucursal", branchId));
        branch.setName(name);
        return BranchResponse.from(branch);
    }
}
