package br.com.gadioli.spring_boot_essentials.controller;

import br.com.gadioli.spring_boot_essentials.database.model.ProductEntity;
import br.com.gadioli.spring_boot_essentials.dto.ProductDto;
import br.com.gadioli.spring_boot_essentials.exception.IllegalArgumentException;
import br.com.gadioli.spring_boot_essentials.exception.NotFoundException;
import br.com.gadioli.spring_boot_essentials.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/products")
public class ProductController {

    private final ProductService produtoService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductEntity> findAll() {
        return produtoService.findAll();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductEntity findById(@PathVariable Integer id) throws NotFoundException {
        return produtoService.findById(id);
    }

    @GetMapping("/name/{name}")
    @ResponseStatus(HttpStatus.OK)
    public ProductEntity findByName(@PathVariable String name) throws NotFoundException {
        return produtoService.findByName(name);
    }

    @GetMapping("/category/{category}")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductEntity> findByCategory(@PathVariable String category) throws NotFoundException {
        return produtoService.findByCategory(category);
    }

    @GetMapping("/price")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductEntity> findByPriceRange(@RequestParam BigDecimal min,
                                                @RequestParam BigDecimal max) throws IllegalArgumentException {
        return produtoService.findByPriceRange(min, max);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductEntity createProduct(@Valid @RequestBody ProductDto productDto) {
        return produtoService.createProduct(productDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductEntity updateProduct(@PathVariable Integer id,
                                       @Valid
                                       @RequestBody ProductDto productDto) throws NotFoundException {
        return produtoService.updateProduct(productDto, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Integer id) {
        produtoService.deleteProduct(id);
    }
}
