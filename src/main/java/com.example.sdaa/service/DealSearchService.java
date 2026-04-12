package com.example.sdaa.service;

import com.example.sdaa.record.Product;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * External tools for the Smart Deal Finder AI Agent.
 * These methods are invoked autonomously by the LLM.
 */
@Service
public class DealSearchService {

    @Tool(description = "Search for products on Amazon based on a category such as laptop, mobile, or headphone")
    public List<Product> searchAmazon(String category) {
        return sampleProducts("Amazon", category);
    }

    @Tool(description = "Search for products on Flipkart based on a category such as laptop, mobile, or headphone")
    public List<Product> searchFlipkart(String category) {
        return sampleProducts("Flipkart", category);
    }

    @Tool(description = "Filter products within the specified budget")
    public List<Product> filterByBudget(List<Product> products, int budget) {
        return products.stream()
                .filter(product -> product.price() <= budget)
                .collect(Collectors.toList());
    }

    @Tool(description = "Compare products based on rating and price to determine the best deals")
    public List<Product> compareProducts(List<Product> products) {
        return products.stream()
                .sorted(Comparator
                        .comparingDouble(Product::rating).reversed()
                        .thenComparingInt(Product::price))
                .collect(Collectors.toList());
    }

    /**
     * Sample in-memory dataset. Replace with real APIs or scrapers.
     */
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
                    4.4,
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
        } else if (lowerQuery.contains("mobile")) {
            products.add(new Product(
                    "iQOO Z6 5G",
                    15999,
                    4.3,
                    platform,
                    platformUrl(platform, "iqoo-z6-5g"),
                    "6GB RAM, Snapdragon Processor"
            ));
            products.add(new Product(
                    "Samsung Galaxy M34",
                    17999,
                    4.4,
                    platform,
                    platformUrl(platform, "samsung-galaxy-m34"),
                    "6000mAh Battery, AMOLED Display"
            ));
        } else if (lowerQuery.contains("headphone")) {
            products.add(new Product(
                    "Sony WH-CH520",
                    4499,
                    4.5,
                    platform,
                    platformUrl(platform, "sony-wh-ch520"),
                    "Wireless Bluetooth Headphones"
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
            case "amazon" -> "https://www.amazon.in/" + slug;
            case "flipkart" -> "https://www.flipkart.com/" + slug;
            default -> "https://example.com/" + slug;
        };
    }
}