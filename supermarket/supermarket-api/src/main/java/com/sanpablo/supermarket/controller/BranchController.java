package com.sanpablo.supermarket.controller;

import com.sanpablo.supermarket.dto.BranchDTO;
import com.sanpablo.supermarket.service.BranchService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/branches")
public class BranchController {

    private final BranchService branchService;

    public BranchController(BranchService branchService) {
        this.branchService = branchService;
    }

    @PostMapping
    public ResponseEntity<BranchDTO> create(@RequestBody BranchDTO dto) {
        BranchDTO created = branchService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<BranchDTO> getAll() {
        return branchService.getAll();
    }

    @GetMapping("/{branchId}")
    public BranchDTO getById(@PathVariable Long branchId) {
        return branchService.getById(branchId);
    }

    @PutMapping("/{branchId}")
    public BranchDTO update(@PathVariable Long branchId, @RequestBody BranchDTO dto) {
        return branchService.update(branchId, dto);
    }

    @DeleteMapping("/{branchId}")
    public ResponseEntity<Void> delete(@PathVariable Long branchId) {
        branchService.delete(branchId);
        return ResponseEntity.noContent().build();
    }
}
