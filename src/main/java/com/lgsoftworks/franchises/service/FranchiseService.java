package com.lgsoftworks.franchises.service;

import com.lgsoftworks.franchises.dto.FranchiseResponse;
import com.lgsoftworks.franchises.dto.TopStockProductResponse;

import java.util.List;

public interface FranchiseService {
    FranchiseResponse create(String name);
    FranchiseResponse rename(Long franchiseId, String newName);
    List<TopStockProductResponse> getTopStockProducts(Long franchiseId);
}
