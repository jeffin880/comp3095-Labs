package com.jeffin.comp3095.productservice.repo;

import com.jeffin.comp3095.productservice.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {}

