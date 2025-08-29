package com.example.masteringrestapi.controller;

import com.example.masteringrestapi.dto.ProductDTO;
import com.example.masteringrestapi.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Tag(name = "Products V1", description = "Basic CRUD")
@RestController
@RequestMapping("/api/v1/products")
public class ProductControllerV1 {

    private final ProductService service;
    public ProductControllerV1(ProductService service) { this.service = service; }

    @Operation(summary = "List all products")
    @GetMapping
    public List<ProductDTO> getAll() { return service.getAll(); }

    @Operation(summary = "Get product by id")
    @GetMapping("/{id}")
    public ProductDTO get(@PathVariable Long id) { return service.getById(id); }

    @Operation(summary = "Create product")
    @PostMapping
    public ResponseEntity<ProductDTO> create(@Valid @RequestBody ProductDTO dto) {
        return ResponseEntity.status(201).body(service.create(dto));
    }

    @Operation(summary = "Update product")
    @PutMapping("/{id}")
    public ProductDTO update(@PathVariable Long id, @Valid @RequestBody ProductDTO dto) {
        return service.update(id, dto);
    }

    @Operation(summary = "Delete product")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
