package com.alejandroct.redisdemo.service;

import com.alejandroct.redisdemo.dto.ProductRequest;
import com.alejandroct.redisdemo.dto.ProductResponse;
import com.alejandroct.redisdemo.model.Product;
import com.alejandroct.redisdemo.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

//    private final CacheManager cacheManager;
//    public ProductService(ProductRepository productRepository, CacheManager cacheManager){
//        this.productRepository = productRepository;
//        this.cacheManager = cacheManager;
//    }


    @Cacheable(value = "PRODUCTS_CACHE", key = "'listProducts'")
    public List<ProductResponse> listProducts() {
        try{
            Thread.sleep(2000);
        }catch (InterruptedException e){
            System.out.println(e.getMessage());
        }
        return this.productRepository.findAll().stream()
                .map(product -> new ProductResponse(product.getId(), product.getName(), product.getPrice()))
                .toList();
    }

    public Product getProductById(Long id){
        return this.productRepository.findById(id)
                .orElseThrow(()->new EntityNotFoundException("product not found"));
    }

    @Cacheable(value = "PRODUCT_CACHE", key = "#id")
    public ProductResponse getProduct(Long id) {
        Product product = this.getProductById(id);

        try{
            Thread.sleep(2000);

        }catch (InterruptedException e){
            System.out.println(e.getMessage());
        }

        return new ProductResponse(product.getId(), product.getName(), product.getPrice());
    }


    @CacheEvict(value = "PRODUCTS_CACHE", key = "'listProducts'")
    @CachePut(value = "PRODUCT_CACHE", key = "#result.id()")
    public ProductResponse createProduct(ProductRequest request) {
        Product product = new Product();
        product.setName(request.name());
        product.setPrice(request.price());

        Product saved = this.productRepository.save(product);

//        Cache productCache = this.cacheManager.getCache("PRODUCT_CACHE");
//        productCache.put(saved.getId(), saved);

        return new ProductResponse(saved.getId(), saved.getName(), saved.getPrice());
    }

    @CacheEvict(value = "PRODUCTS_CACHE", key = "'listProducts'")
    @CachePut(value = "PRODUCT_CACHE", key = "#result.id()")
    public ProductResponse updateProduct(ProductRequest request, Long id) {
        Product product = this.getProductById(id);

        product.setName(request.name());
        product.setPrice(request.price());
        Product saved = this.productRepository.save(product);
        return new ProductResponse(saved.getId(), saved.getName(), saved.getPrice());
    }

   @Caching(evict = {
           @CacheEvict(value = "PRODUCT_CACHE", key = "#id"),
           @CacheEvict(value = "PRODUCTS_CACHE", key = "'listProducts'")
   })
    public void deleteProduct(Long id) {
       Product product = this.getProductById(id);
       this.productRepository.deleteById(id);
    }
}
