package org.example.productservice.controller;

import org.example.productservice.models.ProductResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class productController {

   @Value("${server.port}")
   private String port;

   @Value("${app.message}")
   private String message;

   @GetMapping("/{id}")
   public ProductResponse getProduct(
           @PathVariable Long id) {

      System.out.println("Request handled by Product Service on port: " + port);
      return new ProductResponse(
              id,
              "Laptop",
              75000.0
      );
   }

   @GetMapping("/config-check")
   public String configCheck() {
      return message;
   }


}

