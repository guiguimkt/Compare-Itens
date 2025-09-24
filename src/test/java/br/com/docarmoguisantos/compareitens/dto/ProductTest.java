package br.com.docarmoguisantos.compareitens.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void shouldCreateProductWithValidData() {
        Product product = new Product("Produto 1", "url1", "desc1", 10.0, 4.5, "spec1");

        assertNotNull(product);
        assertEquals("Produto 1", product.productName());
        assertEquals("url1", product.imgUrl());
        assertEquals("desc1", product.description());
        assertEquals(10.0, product.price());
        assertEquals(4.5, product.rating());
        assertEquals("spec1", product.specifications());
    }

    @Test
    void shouldHandleEmptyStringsForProductFields() {
        Product product = new Product("", "", "", 0.0, 0.0, "");

        assertNotNull(product);
        assertEquals("", product.productName());
        assertEquals("", product.imgUrl());
        assertEquals("", product.description());
        assertEquals(0.0, product.price());
        assertEquals(0.0, product.rating());
        assertEquals("", product.specifications());
    }

    @Test
    void shouldHandleNullValuesForProductFields() {
        Product product = new Product(null, null, null, 0.0, 0.0, null);

        assertNotNull(product);
        assertNull(product.productName());
        assertNull(product.imgUrl());
        assertNull(product.description());
        assertEquals(0.0, product.price());
        assertEquals(0.0, product.rating());
        assertNull(product.specifications());
    }
}