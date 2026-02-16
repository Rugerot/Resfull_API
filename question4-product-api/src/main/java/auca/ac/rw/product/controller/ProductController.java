package auca.ac.rw.product.controller;

import auca.ac.rw.product.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();


    public ProductController() {
        products.add(new Product(1L, "iPhone 13", "Latest Apple phone", 999.0, "Electronics", 10, "Apple"));
        products.add(new Product(2L, "Galaxy S21", "Samsung flagship", 899.0, "Electronics", 15, "Samsung"));
        products.add(new Product(3L, "MacBook Pro", "M1 Chip laptop", 1299.0, "Electronics", 5, "Apple"));
        products.add(new Product(4L, "Dell XPS 13", "Windows ultrabook", 1100.0, "Electronics", 8, "Dell"));
        products.add(new Product(5L, "Nike Air Max", "Running shoes", 120.0, "Footwear", 50, "Nike"));
        products.add(new Product(6L, "Adidas Ultraboost", "Comfort shoes", 140.0, "Footwear", 40, "Adidas"));
        products.add(new Product(7L, "Levi's 501", "Classic jeans", 60.0, "Clothing", 100, "Levi's"));
        products.add(new Product(8L, "T-Shirt", "Cotton plain tee", 20.0, "Clothing", 200, "H&M"));
        products.add(new Product(9L, "Sony WH-1000XM4", "Noise cancelling headphones", 350.0, "Electronics", 0, "Sony")); // Out of stock
        products.add(new Product(10L, "Kindle Paperwhite", "E-reader", 130.0, "Electronics", 25, "Amazon"));
    }


    @GetMapping
    public List<Product> getAllProducts(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit) {

        int start = (page - 1) * limit;
        int end = Math.min(start + limit, products.size());

        if (start >= products.size()) return new ArrayList<>();
        return products.subList(start, end);
    }


    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProductById(@PathVariable Long productId) {
        for (Product p : products) {
            if (p.getProductId().equals(productId)) return new ResponseEntity<>(p, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }


    @GetMapping("/brand/{brand}")
    public List<Product> getByBrand(@PathVariable String brand) {
        return products.stream()
                .filter(p -> p.getBrand().equalsIgnoreCase(brand))
                .collect(Collectors.toList());
    }


    @GetMapping("/search")
    public List<Product> search(@RequestParam String keyword) {
        String key = keyword.toLowerCase();
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(key) || p.getDescription().toLowerCase().contains(key))
                .collect(Collectors.toList());
    }


    @GetMapping("/price-range")
    public List<Product> getByPriceRange(@RequestParam double min, @RequestParam double max) {
        return products.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());
    }


    @GetMapping("/in-stock")
    public List<Product> getInStock() {
        return products.stream()
                .filter(p -> p.getStockQuantity() > 0)
                .collect(Collectors.toList());
    }


    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        products.add(product);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }


    @PutMapping("/{productId}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long productId, @RequestBody Product update) {
        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                p.setName(update.getName());
                p.setDescription(update.getDescription());
                p.setPrice(update.getPrice());
                p.setCategory(update.getCategory());
                p.setStockQuantity(update.getStockQuantity());
                p.setBrand(update.getBrand());
                return new ResponseEntity<>(p, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @PatchMapping("/{productId}/stock")
    public ResponseEntity<Product> updateStock(@PathVariable Long productId, @RequestParam int quantity) {
        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                p.setStockQuantity(quantity);
                return new ResponseEntity<>(p, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {
        boolean removed = products.removeIf(p -> p.getProductId().equals(productId));
        return removed ? new ResponseEntity<>(HttpStatus.NO_CONTENT) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}