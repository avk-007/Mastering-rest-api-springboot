package com.example.masteringrestapi.controller;

import com.example.masteringrestapi.dto.ProductDTO;
import com.example.masteringrestapi.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Products V2", description = "Paginated and documented")
@RestController
@RequestMapping("/api/v2/products")
public class ProductControllerV2 {
    private final ProductService service;
    public ProductControllerV2(ProductService service) { this.service = service; }

    @Operation(summary = "List products (paginated)")
    @GetMapping
    public Page<ProductDTO> getAll(Pageable pageable) { return service.getAllPaged(pageable); }
}
