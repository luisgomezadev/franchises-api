package com.lgsoftworks.franchises.dto;

import com.lgsoftworks.franchises.repository.TopStockView;

public record TopStockProductResponse(
        Long branchId,
        String branchName,
        Long productId,
        String productName,
        Integer stock
) {

    public static TopStockProductResponse from(TopStockView topStockView) {
        return new TopStockProductResponse(
                topStockView.getBranchId(),
                topStockView.getBranchName(),
                topStockView.getProductId(),
                topStockView.getProductName(),
                topStockView.getStock()
        );
    }

}
