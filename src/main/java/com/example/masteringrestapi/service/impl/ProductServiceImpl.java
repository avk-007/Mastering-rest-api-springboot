package com.example.masteringrestapi.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.masteringrestapi.dto.ProductDTO;
import com.example.masteringrestapi.entity.Product;
import com.example.masteringrestapi.mapper.ProductMapper;
import com.example.masteringrestapi.repository.ProductRepository;
import com.example.masteringrestapi.service.ProductService;
import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;
    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> getAll() {
        return repo.findAll().stream().map(ProductMapper::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductDTO> getAllPaged(Pageable pageable) {
        return repo.findAll(pageable).map(ProductMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductDTO getById(Long id) {
        Product p = repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Product not found"));
        return ProductMapper.toDto(p);
    }

    @Override
    public ProductDTO create(ProductDTO dto) {
        Product p = ProductMapper.toEntity(dto);
        return ProductMapper.toDto(repo.save(p));
    }

    @Override
    public ProductDTO update(Long id, ProductDTO dto) {
        Product p = repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Product not found"));
        ProductMapper.updateEntity(p, dto);
        return ProductMapper.toDto(repo.save(p));
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Product not found");
        repo.deleteById(id);
    }
}
