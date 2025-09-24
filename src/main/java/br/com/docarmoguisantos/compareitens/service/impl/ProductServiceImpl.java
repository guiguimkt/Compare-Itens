package br.com.docarmoguisantos.compareitens.service.impl;

import br.com.docarmoguisantos.compareitens.dto.Product;
import br.com.docarmoguisantos.compareitens.service.ProductService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final String filePath;

    public ProductServiceImpl(@Value("${products.file.path}") String filePath) {
        this.filePath = filePath;
    }

    public List<Product> getAllProducts() {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(
                    new File(filePath),
                    new TypeReference<>() {
                    }
            );
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler ou parsear products.json", e);
        }
    }

    @Override
    public List<Product> findProductByName(String name) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            List<Product> products = mapper.readValue(
                    new File(filePath),
                    new TypeReference<>() {
                    }
            );

            return filterProductsByName(products, name);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler ou parsear products.json", e);
        }
    }

    @Override
    public List<Product> findTopRatedProducts(int numberOfProducts) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            List<Product> products = mapper.readValue(
                    new File(filePath),
                    new TypeReference<>() {}
            );
            return filterTopRatedProducts(products, numberOfProducts);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler ou parsear products.json", e);
        }
    }

    private List<Product> filterProductsByName(List<Product> products, String name) {
        return products.stream()
                .filter(product -> product.productName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    private List<Product> filterTopRatedProducts(List<Product> products, int numberOfProducts) {
        return products.stream()
                .sorted((p1, p2) -> Double.compare(p2.rating(), p1.rating()))
                .limit(numberOfProducts)
                .toList();
    }
}