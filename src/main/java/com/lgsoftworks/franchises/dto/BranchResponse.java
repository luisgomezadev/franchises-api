package com.lgsoftworks.franchises.dto;

import com.lgsoftworks.franchises.model.Branch;

public record BranchResponse(
        Long id,
        Long franchiseId,
        String name
) {

    public static BranchResponse from(Branch branch) {
        return new BranchResponse(branch.getId(), branch.getFranchise().getId(), branch.getName());
    }

}
