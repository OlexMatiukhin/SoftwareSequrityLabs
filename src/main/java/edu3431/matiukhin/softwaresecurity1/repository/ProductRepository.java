package edu3431.matiukhin.softwaresecurity1.repository;/*
@author sasha
@project SoftwareSecurity1
@class ProductRepository
@version 1.0.0
@since 28.09.2025 - 11 - 45
*/

import edu3431.matiukhin.softwaresecurity1.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product,String> {
}

