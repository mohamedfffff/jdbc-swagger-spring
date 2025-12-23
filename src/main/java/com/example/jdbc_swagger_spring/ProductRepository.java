package com.example.jdbc_swagger_spring;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository
public class ProductRepository {
    
    private final JdbcTemplate jdbc;

    public ProductRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Product> findAll() {
        return jdbc.query("SELECT * FROM product", (resutlSet, rowNumber) ->
            new Product(resutlSet.getLong("id"), resutlSet.getString("name"), resutlSet.getDouble("price"))
        );
    }

    public Product findByName(String name) {
        List<Product> list = jdbc.query("SELECT * FROM product WHERE name = ?",
            (resutlSet, rowNumber) -> new Product(
                resutlSet.getLong("id"),
                resutlSet.getString("name"),
                resutlSet.getDouble("price")
            ), 
            name
        );
        return list.isEmpty() ? null : list.get(0);
    }

    public int save(Product product) {
        return jdbc.update("INSERT INTO product (name, price) VALUES (?, ?)", product.getName(), product.getPrice());
    }

    public int update(Product product, Long id) {
        return jdbc.update("UPDATE product SET name = ?, price = ? WHERE id = ?", product.getName(), product.getPrice(), id);
    }

    public int deleteById(Long id) {
        return jdbc.update("DELETE FROM product WHERE id = ?", id);
    }
}
