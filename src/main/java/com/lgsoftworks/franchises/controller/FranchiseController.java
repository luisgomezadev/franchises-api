package com.lgsoftworks.franchises.controller;

import com.lgsoftworks.franchises.dto.FranchiseResponse;
import com.lgsoftworks.franchises.dto.NameRequest;
import com.lgsoftworks.franchises.dto.TopStockProductResponse;
import com.lgsoftworks.franchises.service.FranchiseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/franchises")
@RequiredArgsConstructor
public class FranchiseController {

    private final FranchiseService franchiseService;

    @PostMapping
    public ResponseEntity<FranchiseResponse> create(@Valid @RequestBody NameRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(franchiseService.create(request.name()));
    }

    @PatchMapping("/{franchiseId}")
    public ResponseEntity<FranchiseResponse> rename(@PathVariable("franchiseId") Long franchiseId,
                                                    @Valid @RequestBody NameRequest request) {
        return ResponseEntity.ok(franchiseService.rename(franchiseId, request.name()));
    }

    @GetMapping("/{franchiseId}/top-stock-products")
    public ResponseEntity<List<TopStockProductResponse>> topStockProducts(@PathVariable("franchiseId") Long franchiseId) {
        return ResponseEntity.ok(franchiseService.getTopStockProducts(franchiseId));
    }

}
