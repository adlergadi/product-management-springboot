package br.com.gadioli.spring_boot_essentials.database.repository;

import br.com.gadioli.spring_boot_essentials.database.model.ProductEntity;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepository {
    private final List<ProductEntity> products = new ArrayList<>();

    public ProductRepository() {
        products.add(ProductEntity.builder()
                .id(1)
                .name("10 Subject Notebook")
                .price(new BigDecimal("25.90"))
                .quantity(30)
                .category("Notebooks")
                .build());

        products.add(ProductEntity.builder()
                .id(2)
                .name("96 Sheet Notebook")
                .price(new BigDecimal("9.50"))
                .quantity(42)
                .category("Notebooks")
                .build());

        products.add(ProductEntity.builder()
                .id(3)
                .name("Black Pen")
                .price(new BigDecimal("2.50"))
                .quantity(103)
                .category("Pens")
                .build());

        products.add(ProductEntity.builder()
                .id(4)
                .name("Blue Pen")
                .price(new BigDecimal("2.50"))
                .quantity(95)
                .category("Pens")
                .build());

        products.add(ProductEntity.builder()
                .id(5)
                .name("Red Pen")
                .price(new BigDecimal("2.50"))
                .quantity(71)
                .category("Pens")
                .build());
    }

    public List<ProductEntity> findAll() {
        return products;
    }

    public void add(ProductEntity product){
        products.add(product);
    }

    public void removeById(Integer id){
        products.removeIf(p -> p.getId().equals(id));
    }
}