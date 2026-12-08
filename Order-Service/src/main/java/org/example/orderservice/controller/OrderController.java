package org.example.orderservice.controller;



import org.example.orderservice.models.ProductResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/orders")
public class OrderController {

   private final RestClient restClient;

   public OrderController(RestClient restClient) {
      this.restClient = restClient;
   }

   @GetMapping("/{productId}")
   public String createOrder(
           @PathVariable Long productId) {

      ProductResponse product = restClient.get()
              .uri("/products/{id}", productId)
              .retrieve()
              .body(ProductResponse.class);

      if (product == null) {
         throw new IllegalStateException(
                 "Product response was empty");
      }

      return "Order created successfully for "
              + product.name()
              + " with price "
              + product.price();
   }
}

