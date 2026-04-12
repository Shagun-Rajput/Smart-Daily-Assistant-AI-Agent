package com.example.sdaa.record;

/**
 * @author Shagun-Rajput
 */
public record Product(
        String name,
        int price,
        double rating,
        String platform,
        String url,
        String specs
) {}
