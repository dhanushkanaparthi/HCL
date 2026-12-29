package com.dharani.ecommerce.controller;

import com.dharani.ecommerce.client.FakeStoreClient;
import com.dharani.ecommerce.client.FakeStoreClient.FakeStoreProduct;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fakestore")
public class FakeStoreController {
    private final FakeStoreClient fakeStoreClient;

    public FakeStoreController(FakeStoreClient fakeStoreClient) {
        this.fakeStoreClient = fakeStoreClient;
    }

    @GetMapping("/products")
    public List<FakeStoreProduct> getExternalProducts() {
        return fakeStoreClient.getProducts();
    }

    @GetMapping("/products/{id}")
    public FakeStoreProduct getExternalProduct(@PathVariable Long id) {
        return fakeStoreClient.getProduct(id);
    }
}
