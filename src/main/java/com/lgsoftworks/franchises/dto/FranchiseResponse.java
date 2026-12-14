package com.lgsoftworks.franchises.dto;

import com.lgsoftworks.franchises.model.Franchise;

public record FranchiseResponse(
        Long id,
        String name
) {

    public static FranchiseResponse from(Franchise franchise) {
        return new FranchiseResponse(franchise.getId(), franchise.getName());
    }
}
