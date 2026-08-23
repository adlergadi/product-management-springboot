package br.com.gadioli.spring_boot_essentials.service;

import br.com.gadioli.spring_boot_essentials.database.model.ProductEntity;
import br.com.gadioli.spring_boot_essentials.database.repository.ProductRepository;
import br.com.gadioli.spring_boot_essentials.dto.ProductDto;
import br.com.gadioli.spring_boot_essentials.exception.IllegalArgumentException;
import br.com.gadioli.spring_boot_essentials.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {
    private  final ProductRepository productsRepository;

    public ProductService (ProductRepository productRepository) {
        this.productsRepository = productRepository;
    }

    public List<ProductEntity> findAll() {
        return productsRepository.findAll();
    }

    public ProductEntity findById(Integer id) throws NotFoundException {
        return productsRepository.findAll()
                .stream()
                .filter(product -> product.getId().equals(id))
                .findAny()
                .orElseThrow(() -> new NotFoundException("Product not found"));
    }

    public ProductEntity findByName(String name) throws NotFoundException {
        return productsRepository.findAll()
                .stream()
                .filter(product -> product.getName().equalsIgnoreCase(name))
                .findAny()
                .orElseThrow(() -> new NotFoundException("Product not found"));
    }

    public List<ProductEntity> findByCategory(String category) throws NotFoundException {
        List<ProductEntity> products = productsRepository.findAll()
                .stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .toList();

        if (products.isEmpty()) {
            throw new NotFoundException("Category not found");
        }

        return products;
    }

    public List<ProductEntity> findByPriceRange(BigDecimal min, BigDecimal max) throws IllegalArgumentException {
        if (min.compareTo(max) > 0){
            throw new IllegalArgumentException("Minimum price cannot be greater than maximum price");
        }

        return productsRepository.findAll()
                .stream()
                .filter(product -> product.getPrice().compareTo(min) >= 0
                        && product.getPrice().compareTo(max) <= 0)
                .toList();
    }

    public ProductEntity createProduct(ProductDto productDto) {

        Integer identifier = productsRepository.findAll().stream()
                .mapToInt(ProductEntity::getId)
                .max()
                .orElse(0) + 1;

        ProductEntity newProduct = ProductEntity.builder()
                .id(identifier)
                .name(productDto.getName())
                .price(productDto.getPrice())
                .quantity(productDto.getQuantity())
                .category(productDto.getCategory())
                .build();

        productsRepository.add(newProduct);

        return newProduct;
    }

    public ProductEntity updateProduct(ProductDto productDto, Integer id) throws NotFoundException {
        ProductEntity product = findById(id);

        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setQuantity(productDto.getQuantity());
        product.setCategory(productDto.getCategory());

        return product;
    }

    public void deleteProduct(Integer id) {
        productsRepository.removeById(id);
    }
}
