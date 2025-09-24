package br.com.docarmoguisantos.compareitens.controller;

import br.com.docarmoguisantos.compareitens.dto.Product;
import br.com.docarmoguisantos.compareitens.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@ControllerAdvice()
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public ResponseEntity<?> getAllProducts() {
        try {
            List<Product> products = productService.getAllProducts();
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            return ResponseEntity
                .status(500)
                .body("Erro ao buscar produtos: " + e.getMessage());
        }
    }

    @GetMapping("/products/search")
    public ResponseEntity<?> getProductsByName(@RequestParam String name) {
        try {
            List<Product> products = productService.findProductByName(name);
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            return ResponseEntity
                    .status(500)
                    .body("Erro ao buscar produtos por nome: " + e.getMessage());
        }
    }

    @GetMapping("/products/top-rated")
    public ResponseEntity<?> findTopRatedProducts(@RequestParam int numberOfProducts) {
        try {
            List<Product> products = productService.findTopRatedProducts(numberOfProducts);
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            return ResponseEntity
                    .status(500)
                    .body("Erro ao buscar produtos: " + e.getMessage());
        }
    }
}
