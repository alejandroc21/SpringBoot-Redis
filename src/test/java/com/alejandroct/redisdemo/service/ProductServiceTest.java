package com.alejandroct.redisdemo.service;

import com.alejandroct.redisdemo.dto.ProductRequest;
import com.alejandroct.redisdemo.dto.ProductResponse;
import com.alejandroct.redisdemo.model.Product;
import com.alejandroct.redisdemo.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @InjectMocks
    private ProductService productService;

    @Mock
    private ProductRepository productRepository;

    ProductRequest PRODUCT_REQUEST = new ProductRequest("nuevo", new BigDecimal("1000"));
    Product PRODUCT = new Product(1L, "product", new BigDecimal("10000"));

    @Test
    void should_list_all_products(){
        Mockito.when(productRepository.findAll()).thenReturn(List.of(PRODUCT));
        List<ProductResponse> responses = productService.listProducts();
        assertEquals(1, responses.size());
        assertEquals(1L, responses.getFirst().id());
    }

    @Test
    void should_find_a_product() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Mockito.when(productRepository.findById(1L)).thenReturn(Optional.ofNullable(PRODUCT));
        Method findProductById = ProductService.class.getDeclaredMethod("getProductById", Long.class);
        findProductById.setAccessible(true);
        Product product = (Product) findProductById.invoke(productService, 1L);
        assertNotNull(product);
    }

    @Test
    void should_save_a_product(){
        Mockito.when(productRepository.save(any(Product.class))).thenReturn(PRODUCT);
        ProductResponse response = productService.createProduct(PRODUCT_REQUEST);
        assertEquals(1L, response.id());
    }


    @Test
    void update_throw_not_found(){
        Mockito.when(productRepository.findById(0L)).thenThrow(EntityNotFoundException.class);
        assertThrows(EntityNotFoundException.class,()-> productService.updateProduct(PRODUCT_REQUEST,0L));
    }

    @Test
    void should_delete_a_product(){
        Mockito.when(productRepository.findById(1L)).thenReturn(Optional.ofNullable(PRODUCT));
        Mockito.doNothing().when(productRepository).deleteById(1L);
        productService.deleteProduct(1L);
        Mockito.verify(productRepository,Mockito.times(1)).deleteById(1L);
    }

    @Test
    void delete_throw_not_found(){
        Mockito.when(productRepository.findById(0L)).thenThrow(EntityNotFoundException.class);
        assertThrows(EntityNotFoundException.class,()-> productService.deleteProduct(0L));
    }
}