package com.dharani.ecommerce.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.util.List;

@Component
public class FakeStoreClient {
    private final RestClient restClient;

    public FakeStoreClient(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("https://fakestoreapi.com").build();
    }

    public List<FakeStoreProduct> getProducts() {
        List<FakeStoreProduct> products = restClient.get()
                .uri("/products")
                .retrieve()
                .body(new org.springframework.core.ParameterizedTypeReference<>() {});
        return products == null ? List.of() : products;
    }

    public FakeStoreProduct getProduct(Long id) {
        return restClient.get().uri("/products/{id}", id).retrieve().body(FakeStoreProduct.class);
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record FakeStoreProduct(Long id, String title, BigDecimal price,
                                   String description, String category, String image) {}
}
