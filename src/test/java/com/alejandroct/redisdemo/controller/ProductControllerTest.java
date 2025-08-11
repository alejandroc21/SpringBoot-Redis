package com.alejandroct.redisdemo.controller;

import com.alejandroct.redisdemo.dto.ProductRequest;
import com.alejandroct.redisdemo.dto.ProductResponse;
import com.alejandroct.redisdemo.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.hamcrest.CoreMatchers;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;


@WebMvcTest(controllers = ProductController.class)
@AutoConfigureMockMvc(addFilters = false)
@ExtendWith(MockitoExtension.class)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    ProductRequest PRODUCT_REQUEST = new ProductRequest("product", new BigDecimal("1000"));

    ProductResponse PRODUCT_RESPONSE = new ProductResponse(1L, "product", new BigDecimal("10000"));

    @Test
    void should_list_all_products() throws Exception {
        Mockito.when(productService.listProducts()).thenReturn(List.of(PRODUCT_RESPONSE));

        ResultActions response = mockMvc.perform(get("/products"));

        response.andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$", CoreMatchers.is(hasSize(1))));
    }

    @Test
    void should_return_a_product() throws Exception {
        Mockito.when(productService.getProduct(1L)).thenReturn(PRODUCT_RESPONSE);

        ResultActions response = mockMvc.perform(get("/products/1"));

        response.andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.name", CoreMatchers.is(PRODUCT_RESPONSE.name())));
    }

    @Test
    void should_create_a_product() throws Exception {
        given(productService.createProduct(any())).willReturn(PRODUCT_RESPONSE);

        ResultActions response = mockMvc.perform(post("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(PRODUCT_REQUEST)));

        response.andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.name", CoreMatchers.is(PRODUCT_RESPONSE.name())));
    }

    @Test
    void should_update_a_product() throws Exception {
        Mockito.when(productService.updateProduct(PRODUCT_REQUEST, 1L)).thenReturn(PRODUCT_RESPONSE);

        ResultActions response = mockMvc.perform(put("/products/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(PRODUCT_REQUEST)));

        response.andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.name", CoreMatchers.is(PRODUCT_RESPONSE.name())));
    }


    @Test
    void should_delete_product() throws Exception{
        Mockito.doNothing().when(productService).deleteProduct(1L);
        ResultActions response = mockMvc.perform(delete("/products/1"));
        response.andExpect(MockMvcResultMatchers.status().isNoContent());
    }
}