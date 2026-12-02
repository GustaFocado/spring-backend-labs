package io.github.product.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import io.github.product.api.model.entities.Product;

public interface ProductRepository extends
                JpaRepository<Product, String> {

        List<Product> findByName(String name);
}
