package br.com.docarmoguisantos.compareitens.dto;

public record Product(
    String productName,
    String imgUrl,
    String description,
    double price,
    double rating,
    String specifications
) {}
