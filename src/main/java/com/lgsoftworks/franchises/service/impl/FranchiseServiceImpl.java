package com.lgsoftworks.franchises.service.impl;

import com.lgsoftworks.franchises.dto.FranchiseResponse;
import com.lgsoftworks.franchises.dto.TopStockProductResponse;
import com.lgsoftworks.franchises.exception.ResourceNotFoundException;
import com.lgsoftworks.franchises.model.Franchise;
import com.lgsoftworks.franchises.repository.FranchiseRepository;
import com.lgsoftworks.franchises.repository.ProductRepository;
import com.lgsoftworks.franchises.service.FranchiseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class FranchiseServiceImpl implements FranchiseService {

    private final FranchiseRepository franchises;
    private final ProductRepository products;

    @Override
    public FranchiseResponse create(String name) {
        return FranchiseResponse.from(franchises.save(new Franchise(name)));
    }

    @Override
    public FranchiseResponse rename(Long franchiseId, String newName) {
        Franchise franchise = get(franchiseId);
        franchise.setName(newName);
        return FranchiseResponse.from(franchise);
    }

    @Transactional(readOnly = true)
    @Override
    public List<TopStockProductResponse> getTopStockProducts(Long franchiseId) {
        get(franchiseId);
        return products.findTopStockByFranchiseId(franchiseId)
                .stream()
                .map(TopStockProductResponse::from)
                .toList();
    }

    private Franchise get(Long franchiseId) {
        return franchises.findById(franchiseId)
                .orElseThrow(() -> new ResourceNotFoundException("la franquicia", franchiseId));
    }

}
