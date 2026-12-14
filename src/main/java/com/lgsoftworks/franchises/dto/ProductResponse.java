package com.lgsoftworks.franchises.dto;

import com.lgsoftworks.franchises.model.Product;

public record ProductResponse(Long id, Long branchId, String name, int stock) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(product.getId(), product.getBranch().getId(), product.getName(), product.getStock());
    }
}
