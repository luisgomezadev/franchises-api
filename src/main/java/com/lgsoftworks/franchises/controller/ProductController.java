package com.lgsoftworks.franchises.controller;

import com.lgsoftworks.franchises.dto.NameRequest;
import com.lgsoftworks.franchises.dto.ProductRequest;
import com.lgsoftworks.franchises.dto.ProductResponse;
import com.lgsoftworks.franchises.dto.StockRequest;
import com.lgsoftworks.franchises.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/franchises/{franchiseId}/branches/{branchId}/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> create(@PathVariable("franchiseId") Long franchiseId,
                                                  @PathVariable("branchId") Long branchId,
                                                  @Valid @RequestBody ProductRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.create(franchiseId, branchId, request.name(), request.stock()));
    }

    @DeleteMapping("/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("franchiseId") Long franchiseId,
                       @PathVariable("branchId") Long branchId,
                       @PathVariable("productId") Long productId) {
        productService.delete(franchiseId, branchId, productId);
    }

    @PatchMapping("/{productId}/stock")
    public ResponseEntity<ProductResponse> updateStock(@PathVariable("franchiseId") Long franchiseId,
                                                       @PathVariable("branchId") Long branchId,
                                                       @PathVariable("productId") Long productId,
                                                       @Valid @RequestBody StockRequest request) {
        return ResponseEntity.ok(productService.updateStock(franchiseId, branchId, productId, request.stock()));
    }

    @PatchMapping("/{productId}")
    public ResponseEntity<ProductResponse> rename(@PathVariable("franchiseId") Long franchiseId,
                                                  @PathVariable("branchId") Long branchId,
                                                  @PathVariable("productId") Long productId,
                                                  @Valid @RequestBody NameRequest request) {
        return ResponseEntity.ok(productService.rename(franchiseId, branchId, productId, request.name()));
    }

}
