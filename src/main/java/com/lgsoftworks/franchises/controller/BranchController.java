package com.lgsoftworks.franchises.controller;

import com.lgsoftworks.franchises.dto.BranchResponse;
import com.lgsoftworks.franchises.dto.NameRequest;
import com.lgsoftworks.franchises.service.BranchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/franchises/{franchiseId}/branches")
@RequiredArgsConstructor
public class BranchController {

    private final BranchService branchService;

    @PostMapping
    public ResponseEntity<BranchResponse> create(@PathVariable("franchiseId") Long franchiseId,
                                                 @Valid @RequestBody NameRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(branchService.create(franchiseId, request.name()));
    }

    @PatchMapping("/{branchId}")
    public ResponseEntity<BranchResponse> rename(@PathVariable("franchiseId") Long franchiseId,
                                                 @PathVariable("branchId") Long branchId,
                                                 @Valid @RequestBody NameRequest request) {
        return ResponseEntity.ok(branchService.rename(franchiseId, branchId, request.name()));
    }

}
