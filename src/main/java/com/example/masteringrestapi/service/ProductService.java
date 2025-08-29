package com.example.masteringrestapi.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.example.masteringrestapi.dto.ProductDTO;
import java.util.List;

public interface ProductService {
    List<ProductDTO> getAll();
    Page<ProductDTO> getAllPaged(Pageable pageable);
    ProductDTO getById(Long id);
    ProductDTO create(ProductDTO dto);
    ProductDTO update(Long id, ProductDTO dto);
    void delete(Long id);
}
