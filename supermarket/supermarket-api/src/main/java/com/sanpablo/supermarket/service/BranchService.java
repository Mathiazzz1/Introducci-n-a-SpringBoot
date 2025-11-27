package com.sanpablo.supermarket.service;

import com.sanpablo.supermarket.dto.BranchDTO;
import com.sanpablo.supermarket.entity.Branch;
import com.sanpablo.supermarket.exception.BusinessException;
import com.sanpablo.supermarket.exception.ResourceNotFoundException;
import com.sanpablo.supermarket.repository.BranchRepository;
import com.sanpablo.supermarket.repository.SaleRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BranchService {

    private final BranchRepository branchRepository;
    private final SaleRepository saleRepository;

    public BranchService(BranchRepository branchRepository, SaleRepository saleRepository) {
        this.branchRepository = branchRepository;
        this.saleRepository = saleRepository;
    }

    public List<BranchDTO> getAll() {
        return branchRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public BranchDTO getById(Long id) {
        Branch branch = branchRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Branch not found: " + id));
        return toDTO(branch);
    }

    public BranchDTO create(BranchDTO dto) {
        Branch branch = new Branch();
        branch.setName(dto.getName());
        branch.setAddress(dto.getAddress());
        branch.setPhone(dto.getPhone());
        branch.setBranchCode(dto.getBranchCode());
        Branch saved = branchRepository.save(branch);
        return toDTO(saved);
    }

    public BranchDTO update(Long id, BranchDTO dto) {
        Branch branch = branchRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Branch not found: " + id));
        branch.setName(dto.getName());
        branch.setAddress(dto.getAddress());
        branch.setPhone(dto.getPhone());
        branch.setBranchCode(dto.getBranchCode());
        Branch saved = branchRepository.save(branch);
        return toDTO(saved);
    }

    public void delete(Long id) {
        if (!branchRepository.existsById(id)) {
            throw new ResourceNotFoundException("Branch not found: " + id);
        }
        if (saleRepository.existsByBranch_BranchId(id)) {
            throw new BusinessException("No se puede eliminar una sucursal con ventas registradas");
        }
        branchRepository.deleteById(id);
    }

    private BranchDTO toDTO(Branch branch) {
        return new BranchDTO(branch.getBranchId(), branch.getName(), branch.getAddress(), branch.getPhone(), branch.getBranchCode());
    }
}
