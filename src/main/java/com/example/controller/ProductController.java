package com.example.controller;

import com.example.entity.Product;
import com.example.service.OllamaService;
import com.example.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@AllArgsConstructor
public class ProductController {

    private final ProductService service;
    //private final OllamaService ollamaService;

    @PostMapping
    public Product create(@RequestBody Product p){
        return service.save(p);
    }

    @GetMapping
    public List<Product> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id){
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product p){
        return service.update(id,p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

    //call procedure
    @PutMapping("/update-price/{id}")
    public String updatePrice(@PathVariable Long id, @RequestBody Double price){
        service.updatePriceUsingProcedure(id,price);
        return "Price updated using Oracle procedure 21c";
    }

    @GetMapping("/recommend")
    public String recommend(@RequestParam String query){
        return service.recommendProducts(query);
    }
}
