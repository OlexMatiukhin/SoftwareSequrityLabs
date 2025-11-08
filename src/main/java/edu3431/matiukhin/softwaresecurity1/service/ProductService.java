package edu3431.matiukhin.softwaresecurity1.service;/*
@author sasha
@project SoftwareSecurity1
@class ProductService
@version 1.0.0
@since 28.09.2025 - 11 - 22
*/

import edu3431.matiukhin.softwaresecurity1.model.Product;
import edu3431.matiukhin.softwaresecurity1.repository.ProductRepository;
import edu3431.matiukhin.softwaresecurity1.request.CreateProductRequest;
import edu3431.matiukhin.softwaresecurity1.request.ProductRequest;

import edu3431.matiukhin.softwaresecurity1.request.UpdateProductRequest;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository itemRepository;



    // Optional hardcoded items for testing
    public List<Product> items = new ArrayList();
    {
        Product item1=new Product("1", "Smartphones and mobile phones", "Smartphone", "Redmi Note 5A", 3333, "00001", "Made in China.");
        Product item2=new Product("2", "Furniture", "Office chair", "Art Metal Furniture A-36 black", 4444, "00002", "Just usual office chair");
        Product item3=new Product("3", "Large household appliances", "Fridges", "MPM MPM-46-CJ-01", 3333, "00003", "Refrigerator with freezer compartment");
        item1.setCreateDate(LocalDateTime.now());
        item2.setCreateDate(LocalDateTime.now());
        item3.setCreateDate(LocalDateTime.now());
        items.add(item1);
        items.add(item2);
        items.add(item3);

    }

    @PostConstruct
    public void init() {
        this.itemRepository.deleteAll();
        this.itemRepository.saveAll(this.items);
    }

    public List<ProductRequest> getAll() {
        List<Product> items = itemRepository.findAll();
        return items.stream()
                .map(this::fromProductToProductRequest)
                .collect(Collectors.toList());
    }

    public ProductRequest getById(String id) {
        Product item = this.itemRepository.findById(id).orElse(null);
        return item != null ? fromProductToProductRequest(item) : null;
    }

    public ProductRequest createItem(CreateProductRequest productRequest) {
        Product itemFromRequest = fromCreateProdutRequstToProduct(productRequest);
        itemFromRequest.setCreateDate(LocalDateTime.now());
        itemFromRequest.setUpdateDates(new ArrayList<LocalDateTime>());
        Product savedItem = this.itemRepository.save(itemFromRequest);
        return fromProductToProductRequest(savedItem);  // Return the saved item as DTO
    }

    public ProductRequest updateItem(UpdateProductRequest productRequest) {
        Product itemPersisted = itemRepository.findById(productRequest.id()).orElse(null);
        if (itemPersisted != null) {

            List<LocalDateTime> updateDates = itemPersisted.getUpdateDates();
            if (updateDates == null) {
                updateDates=new ArrayList<>();
            }
            updateDates.add(LocalDateTime.now());

            Product itemToUpdate =Product.builder()
                    .id(productRequest.id())
                    .category(productRequest.category())
                    .type(productRequest.type())
                    .name(productRequest.name())
                    .price(productRequest.price())
                    .code(productRequest.code())
                    .description(productRequest.description())
                    .createDate(itemPersisted.getCreateDate())
                    .updateDates(updateDates)
                    .build();
            itemRepository.save(itemToUpdate);
            return fromProductToProductRequest(itemToUpdate);

        }
        return null;

    }

    public void deleteById(String id) {
        this.itemRepository.deleteById(id);
    }

    public ProductRequest fromProductToProductRequest(Product product) {

        return new ProductRequest(
                product.getId(),
                product.getCategory(),
                product.getType(),
                product.getName(),
                product.getPrice(),
                product.getCode(),
                product.getDescription(),
                product.getCreateDate(),
                product.getUpdateDates()
        );
    }

    public Product fromCreateProdutRequstToProduct(CreateProductRequest product) {
        return new Product(product.category(), product.type(), product.name(), product.price(), product.code(), product.description());
    }



}