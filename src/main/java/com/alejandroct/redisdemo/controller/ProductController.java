package com.alejandroct.redisdemo.controller;

import com.alejandroct.redisdemo.dto.ProductRequest;
import com.alejandroct.redisdemo.dto.ProductResponse;
import com.alejandroct.redisdemo.service.ProductService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Tag(name = "Products")
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping
    @ResponseStatus(value = HttpStatus.OK)
    public List<ProductResponse> listProducts(){
        return this.productService.listProducts();
    }

    @GetMapping("/{id}")
    @ResponseStatus(value = HttpStatus.OK)
    public ProductResponse getProduct(@PathVariable Long id){
        return this.productService.getProduct(id);
    }

    @PostMapping
    @ResponseStatus(value = HttpStatus.CREATED)
    public ProductResponse createProduct(@RequestBody @Valid ProductRequest request){
        return this.productService.createProduct(request);
    }

    @PutMapping("/{id}")
    @ResponseStatus(value = HttpStatus.OK)
    public ProductResponse updateProduct(@RequestBody ProductRequest request, @PathVariable Long id){
        return this.productService.updateProduct(request, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id){
        this.productService.deleteProduct(id);
    }
}
