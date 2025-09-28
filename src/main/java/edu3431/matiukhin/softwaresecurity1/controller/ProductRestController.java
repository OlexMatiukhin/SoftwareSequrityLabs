package edu3431.matiukhin.softwaresecurity1.controller;/*
@author sasha
@project SoftwareSecurity1
@class ProductRestController
@version 1.0.0
@since 28.09.2025 - 11 - 51
*/


import edu3431.matiukhin.softwaresecurity1.request.CreateProductRequest;
import edu3431.matiukhin.softwaresecurity1.request.ProductRequest;
import edu3431.matiukhin.softwaresecurity1.request.UpdateProductRequest;
import edu3431.matiukhin.softwaresecurity1.service.ProductService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@AllArgsConstructor
@RestController
@RequestMapping({"/api/v1/products"})
public class ProductRestController {
    private final ProductService itemService;

    @GetMapping
    public List<ProductRequest> getAllItems() {
        return this.itemService.getAll();
    }

    @GetMapping({"/{id}"})
    public ProductRequest getItemById(@PathVariable String id) {
        return this.itemService.getById(id);
    }

    @PostMapping
    public ProductRequest createItem(@RequestBody CreateProductRequest item) {
        return this.itemService.createItem(item);
    }

    @PutMapping
    public ProductRequest updateItem(@RequestBody UpdateProductRequest item) {
        return this.itemService.updateItem(item);
    }

    @DeleteMapping({"/{id}"})
    public void deleteItem(@PathVariable String id) {
        this.itemService.deleteById(id);
    }


}