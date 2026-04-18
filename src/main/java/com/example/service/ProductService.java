package com.example.service;

import com.example.entity.Product;
import com.example.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository repo;
    private final OllamaService ollamaService;

    //create
    public Product save(Product product){
        return repo.save(product);
    }

    //read
    public List<Product> getAll(){
        return repo.findAll();
    }

    //fetch by id
    public Product getById(Long id){
        return repo.findById(id)
                .orElseThrow(()->new RuntimeException("product not found"));
    }

    //update
    public Product update(Long id, Product p){
        Product existing= getById(id);
        existing.setName(p.getName());
        existing.setPrice(p.getPrice());
        return repo.save(existing);
    }

    //delete
    public void delete(Long id){
        repo.deleteById(id);
    }

    //custom method
    public Product getByName(String name){
        return repo.findByName(name);
    }

    //call oracle procedure
    public void updatePriceUsingProcedure(Long id, Double price){
        repo.updateProductPrice(id,price);
    }

    public String recommendProducts(String query) {

        List<Product> productList = repo.findAll();
        return ollamaService.getRecommendations(query, productList);
    }
}
