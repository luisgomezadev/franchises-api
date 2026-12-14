package com.lgsoftworks.franchises.service.impl;

import com.lgsoftworks.franchises.dto.ProductResponse;
import com.lgsoftworks.franchises.exception.ResourceNotFoundException;
import com.lgsoftworks.franchises.model.Branch;
import com.lgsoftworks.franchises.model.Product;
import com.lgsoftworks.franchises.repository.BranchRepository;
import com.lgsoftworks.franchises.repository.ProductRepository;
import com.lgsoftworks.franchises.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final BranchRepository branches;
    private final ProductRepository products;

    @Override
    public ProductResponse create(Long franchiseId, Long branchId, String name, int stock) {
        Branch branch = getBranch(franchiseId, branchId);
        return ProductResponse.from(products.save(new Product(branch, name, stock)));
    }

    @Override
    public ProductResponse updateStock(Long franchiseId, Long branchId, Long productId, int stock) {
        Product product = getProduct(franchiseId, branchId, productId);
        product.setStock(stock);
        return ProductResponse.from(products.save(product));
    }

    @Override
    public void delete(Long franchiseId, Long branchId, Long productId) {
        Product product = getProduct(franchiseId, branchId, productId);
        products.delete(product);
    }

    @Override
    public ProductResponse rename(Long franchiseId, Long branchId, Long productId, String name) {
        Product product = getProduct(franchiseId, branchId, productId);
        product.setName(name);
        return ProductResponse.from(products.save(product));
    }

    private Branch getBranch(Long franchiseId, Long branchId) {
        return branches.findByIdAndFranchiseId(branchId, franchiseId)
                .orElseThrow(() -> new ResourceNotFoundException("la sucursal", branchId));
    }

    private Product getProduct(Long franchiseId, Long branchId, Long productId) {
        getBranch(franchiseId, branchId);
        return products.findByIdAndBranchId(productId, branchId)
                .orElseThrow(() -> new ResourceNotFoundException("el producto", productId));
    }

}
