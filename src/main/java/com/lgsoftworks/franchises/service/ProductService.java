package com.lgsoftworks.franchises.service;

import com.lgsoftworks.franchises.dto.ProductResponse;

public interface ProductService {

    ProductResponse create(Long franchiseId, Long branchId, String name, int stock);
    ProductResponse updateStock(Long franchiseId, Long branchId, Long productId, int stock);
    void delete(Long franchiseId, Long branchId, Long productId);
    ProductResponse rename(Long franchiseId, Long branchId, Long productId, String name);

}
