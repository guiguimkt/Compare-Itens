package br.com.docarmoguisantos.compareitens.service;

import br.com.docarmoguisantos.compareitens.dto.Product;
import br.com.docarmoguisantos.compareitens.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

public class ProductServiceImplTest {

    @InjectMocks
    private ProductServiceImpl productService;

    private Path tempFile;

    @BeforeEach
    void setUp() throws IOException {
        // Criar arquivo temporário para simular o products.json
        tempFile = Files.createTempFile("products", ".json");

        String json = """
                [
                  {
                    "productName": "Notebook Dell Inspiron 15",
                    "imgUrl": "https://picsum.photos/200",
                    "description": "Notebook para uso diário",
                    "price": 3500.00,
                    "rating": 4.5,
                    "specifications": "Intel i5, 8GB RAM, 256GB SSD"
                  }
                ]
                """;

        try (FileWriter writer = new FileWriter(tempFile.toFile())) {
            writer.write(json);
        }

        productService = new ProductServiceImpl(tempFile.toString());
    }

    @Test
    void shouldReturnProductsWhenJsonIsValid() {
        List<Product> products = productService.getAllProducts();

        assertNotNull(products);
        assertEquals(1, products.size());
        assertEquals("Notebook Dell Inspiron 15", products.getFirst().productName());
    }

    @Test
    void shouldThrowRuntimeExceptionWhenFileNotFound() {
        ProductServiceImpl brokenService = new ProductServiceImpl("invalid-path.json");

        assertThrows(RuntimeException.class, brokenService::getAllProducts);
    }

    @Test
    void shouldThrowRuntimeExceptionWhenJsonIsInvalid() throws IOException {
        try (FileWriter writer = new FileWriter(tempFile.toFile())) {
            writer.write("INVALID_JSON");
        }

        assertThrows(RuntimeException.class, productService::getAllProducts);
    }

    @Test
    void shouldThrowRuntimeExceptionWhenJsonFileIsInvalid() {
        ProductServiceImpl brokenService = new ProductServiceImpl("invalid-path.json");

        assertThrows(RuntimeException.class, () -> brokenService.findProductByName("Dell"));
    }

    @Test
    void shouldReturnInternalServerErrorWhenServiceThrowsExceptionOnTopRated() {

        ProductServiceImpl brokenService = new ProductServiceImpl("invalid-path.json");

        assertThrows(RuntimeException.class, () -> brokenService.findTopRatedProducts(2));
    }

    @Test
    void shouldReturnOkResponseWithProductsMatchingName() {
        // O arquivo já contém um produto "Notebook Dell Inspiron 15"
        List<Product> response = productService.findProductByName("Dell");

        assertNotNull(response);
        assertEquals(1, response.size());
        assertEquals("Notebook Dell Inspiron 15", response.getFirst().productName());
    }

    @Test
    void shouldReturnOkResponseWithTopRatedProducts() {
        // O arquivo só tem um produto, então ele será o top rated
        List<Product> response = productService.findTopRatedProducts(2);

        assertNotNull(response);
        assertEquals(1, response.size());
        assertEquals("Notebook Dell Inspiron 15", response.getFirst().productName());
    }
}