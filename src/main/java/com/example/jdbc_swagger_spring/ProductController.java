package com.example.jdbc_swagger_spring;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/products")
public class ProductController {
    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Product> getAll() { return repo.findAll(); }

    @GetMapping("/product/{name}")
    public Product getByName(@PathVariable String name) { 
        return repo.findByName(name);
    }

    @PostMapping
    public String create(@RequestBody Product product) { 
        if (repo.save(product) == 1) return "Product saved";
        else return "Can't create product";
    }

    @PutMapping("/{id}")
    public String update(@RequestBody Product product, @PathVariable Long id) { 
        if (repo.update(product, id) == 1) return "Product updated";
        else return "Can't update product";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) { 
        if (repo.deleteById(id) == 1) return "Product deleted";
        else return "Can't delete product";
    }
}
