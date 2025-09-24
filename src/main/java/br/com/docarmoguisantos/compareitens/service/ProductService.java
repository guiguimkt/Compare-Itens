package br.com.docarmoguisantos.compareitens.service;

import br.com.docarmoguisantos.compareitens.dto.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();

    List<Product> findProductByName(String name);

    List<Product> findTopRatedProducts(int numberOfProducts);
}
