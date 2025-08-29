package com.example.masteringrestapi.mapper;

import com.example.masteringrestapi.dto.ProductDTO;
import com.example.masteringrestapi.entity.Product;

public class ProductMapper {
    public static ProductDTO toDto(Product e) {
        ProductDTO d = new ProductDTO();
        d.setId(e.getId());
        d.setName(e.getName());
        d.setPrice(e.getPrice());
        d.setCategory(e.getCategory());
        return d;
    }
    public static Product toEntity(ProductDTO d) {
        Product e = new Product();
        e.setName(d.getName());
        e.setPrice(d.getPrice());
        e.setCategory(d.getCategory());
        return e;
    }
    public static void updateEntity(Product e, ProductDTO d) {
        e.setName(d.getName());
        e.setPrice(d.getPrice());
        e.setCategory(d.getCategory());
    }
}
