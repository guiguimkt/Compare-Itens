package br.com.docarmoguisantos.compareitens.controller;

import br.com.docarmoguisantos.compareitens.dto.Product;
import br.com.docarmoguisantos.compareitens.service.ProductService;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;

public class ProductControllerTest {

    @InjectMocks
    private ProductController productController;

    @Mock
    private ProductService productService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnOkResponseWithListOfProducts() throws Exception {
        List<Product> products = Arrays.asList(
                new Product("Produto 1", "url1", "desc1", 10.0, 4.5, "spec1"),
                new Product("Produto 2", "url2", "desc2", 20.0, 4.0, "spec2")
        );
        when(productService.getAllProducts()).thenReturn(products);

        ResponseEntity<?> response = productController.getAllProducts();

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(products, response.getBody());
    }

    @Test
    void shouldReturnInternalServerErrorWhenServiceThrowsException() throws Exception {
        when(productService.getAllProducts()).thenThrow(new RuntimeException("Service error"));

        ResponseEntity<?> response = productController.getAllProducts();

        assertNotNull(response);
        assertEquals(500, response.getStatusCodeValue());
        assertTrue(response.getBody().toString().contains("Erro ao buscar produtos"));
    }

    @Test
    void shouldReturnOkResponseWithProductsMatchingName() {
        List<Product> products = List.of(
                new Product("Notebook Dell", "url1", "desc1", 10.0, 4.5, "spec1")
        );
        when(productService.findProductByName("Dell")).thenReturn(products);

        ResponseEntity<?> response = productController.getProductsByName("Dell");

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(products, response.getBody());
    }

    @Test
    void shouldReturnInternalServerErrorWhenServiceThrowsExceptionOnSearchByName() {
        when(productService.findProductByName("Dell")).thenThrow(new RuntimeException("Service error"));

        ResponseEntity<?> response = productController.getProductsByName("Dell");

        assertNotNull(response);
        assertEquals(500, response.getStatusCodeValue());
        assertTrue(response.getBody().toString().contains("Erro ao buscar produtos por nome"));
    }

    @Test
    void shouldReturnOkResponseWithTopRatedProducts() {
        List<Product> products = List.of(
                new Product("Produto Top", "url1", "desc1", 10.0, 5.0, "spec1"),
                new Product("Produto Bom", "url2", "desc2", 20.0, 4.8, "spec2")
        );
        when(productService.findTopRatedProducts(2)).thenReturn(products);

        ResponseEntity<?> response = productController.findTopRatedProducts(2);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(products, response.getBody());
    }

    @Test
    void shouldReturnInternalServerErrorWhenServiceThrowsExceptionOnTopRated() {
        when(productService.findTopRatedProducts(2)).thenThrow(new RuntimeException("Service error"));

        ResponseEntity<?> response = productController.findTopRatedProducts(2);

        assertNotNull(response);
        assertEquals(500, response.getStatusCodeValue());
        assertTrue(response.getBody().toString().contains("Erro ao buscar produtos"));
    }
}