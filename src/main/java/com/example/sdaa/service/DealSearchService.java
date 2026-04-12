package com.example.sdaa.service;

import com.example.sdaa.record.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * In-memory deal search tool service for the Smart Deal Finder agent.
 */
@Service
public class DealSearchService {

    public List<Product> searchAmazon(String query) {
        return sampleProducts("Amazon", query);
    }

    public List<Product> searchFlipkart(String query) {
        return sampleProducts("Flipkart", query);
    }

    public List<Product> filterByBudget(List<Product> products, int budget) {
        return products.stream()
                .filter(product -> product.price() <= budget)
                .collect(Collectors.toList());
    }

    public List<Product> compareProducts(List<Product> products) {
        return products.stream()
                .sorted(Comparator.comparingDouble(Product::rating).reversed()
                        .thenComparingInt(Product::price))
                .collect(Collectors.toList());
    }

    private List<Product> sampleProducts(String platform, String query) {
        List<Product> products = new ArrayList<>();
        String lowerQuery = query.toLowerCase(Locale.ROOT);

        if (lowerQuery.contains("laptop")) {
            products.add(new Product(
                    "ASUS Vivobook Go 14",
                    57999,
                    4.3,
                    platform,
                    platformUrl(platform, "asus-vivobook-go-14"),
                    "Intel Core i3, 8GB RAM, 512GB SSD"
            ));
            products.add(new Product(
                    "Lenovo IdeaPad Slim 3",
                    58999,
                    4.2,
                    platform,
                    platformUrl(platform, "lenovo-ideapad-slim-3"),
                    "AMD Ryzen 5, 8GB RAM, 512GB SSD"
            ));
            products.add(new Product(
                    "Acer Aspire 5",
                    59999,
                    4.1,
                    platform,
                    platformUrl(platform, "acer-aspire-5"),
                    "Intel Core i5, 8GB RAM, 512GB SSD"
            ));
            products.add(new Product(
                    "HP 15s",
                    61999,
                    4.0,
                    platform,
                    platformUrl(platform, "hp-15s"),
                    "Intel Core i3, 8GB RAM, 512GB SSD"
            ));
        } else {
            products.add(new Product(
                    "Generic Smart Deal Item",
                    49999,
                    4.0,
                    platform,
                    platformUrl(platform, "smart-deal-item"),
                    "Best practice sample product"
            ));
        }

        return products;
    }

    private String platformUrl(String platform, String slug) {
        return switch (platform.toLowerCase(Locale.ROOT)) {
            case "amazon" -> "https://amazon.in/" + slug;
            case "flipkart" -> "https://flipkart.com/" + slug;
            default -> "https://example.com/" + slug;
        };
    }
}
