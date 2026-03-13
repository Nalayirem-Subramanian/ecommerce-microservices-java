package com.ecommerce.productservice.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

@GetMapping
public String getProducts(){
return "Product list";
}

@PostMapping
public String addProduct(){
return "Product added";
}
}