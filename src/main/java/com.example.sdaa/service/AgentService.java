package com.example.sdaa.service;

import com.example.sdaa.record.AgentRequest;
import com.example.sdaa.record.AgentResponse;
import com.example.sdaa.record.Product;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Smart Deal Finder agent service.
 */
@Service
public class AgentService {

    private static final Pattern BUDGET_PATTERN = Pattern.compile("(\\d+[\\,\\d]*)");
    private final ChatClient chatClient;
    private final DealSearchService dealSearchService;

    public AgentService(ChatClient.Builder builder, ChatModel chatModel, DealSearchService dealSearchService) {
        this.chatClient = builder.build();
        this.dealSearchService = dealSearchService;
    }

    public AgentResponse processAgentRequest(AgentRequest request) {
        String query = request.message();
        int budget = parseBudget(query).orElse(60000);
        String category = parseCategory(query);

        List<Product> amazonResults = dealSearchService.searchAmazon(category);
        List<Product> flipkartResults = dealSearchService.searchFlipkart(category);

        List<Product> mergedResults = Stream.concat(amazonResults.stream(), flipkartResults.stream())
                .collect(Collectors.toList());

        List<Product> filteredResults = dealSearchService.filterByBudget(mergedResults, budget);
        List<Product> rankedResults = dealSearchService.compareProducts(filteredResults);
        List<Product> topProducts = rankedResults.stream().limit(3).collect(Collectors.toList());

        String response = buildTopDealsResponse(topProducts, budget, category);
        return new AgentResponse(response, request.sessionId());
    }

    private Optional<Integer> parseBudget(String query) {
        Matcher matcher = BUDGET_PATTERN.matcher(query.replaceAll("₹", ""));
        if (matcher.find()) {
            String amount = matcher.group(1).replaceAll(",", "");
            try {
                return Optional.of(Integer.parseInt(amount));
            } catch (NumberFormatException e) {
                return Optional.empty();
            }
        }
        return Optional.empty();
    }

    private String parseCategory(String query) {
        String lower = query.toLowerCase(Locale.ROOT);
        if (lower.contains("laptop")) {
            return "laptop";
        }
        if (lower.contains("phone") || lower.contains("mobile")) {
            return "mobile";
        }
        if (lower.contains("headphone") || lower.contains("earbud")) {
            return "headphone";
        }
        return "laptop";
    }

    private String buildTopDealsResponse(List<Product> products, int budget, String category) {
        if (products.isEmpty()) {
            return "I couldn't find any top deals under ₹" + budget + ". Try increasing the budget or changing the category.";
        }

        StringBuilder builder = new StringBuilder();
        builder.append("Top ").append(products.size()).append(" ").append(category).append(" deals under ₹").append(budget).append(":\n\n");
        for (int index = 0; index < products.size(); index++) {
            Product product = products.get(index);
            builder.append(index + 1).append(". ").append(product.name()).append("\n")
                    .append(product.url()).append("\n\n");
        }
        return builder.toString().trim();
    }
}
