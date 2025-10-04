package com.jeffin.comp3095.productservice.web;

import com.jeffin.comp3095.productservice.model.Product;
import com.jeffin.comp3095.productservice.repo.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {
  private final ProductRepository repo;
  public ProductController(ProductRepository repo) { this.repo = repo; }

  @PostMapping
  public ResponseEntity<Product> create(@RequestBody Product p) {
    Product saved = repo.save(p);
    return ResponseEntity.created(URI.create("/api/product/" + saved.getId())).body(saved);
  }

  @GetMapping
  public ResponseEntity<List<Product>> all() {
    return ResponseEntity.ok(repo.findAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Product> byId(@PathVariable String id) {
    return repo.findById(id).map(ResponseEntity::ok)
               .orElse(ResponseEntity.notFound().build());
  }

  @PutMapping("/{id}")
  public ResponseEntity<Product> update(@PathVariable String id, @RequestBody Product in) {
    return repo.findById(id).map(ex -> {
      ex.setName(in.getName());
      ex.setDescription(in.getDescription());
      ex.setPrice(in.getPrice());
      return ResponseEntity.ok(repo.save(ex));
    }).orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable String id) {
    if (!repo.existsById(id)) return ResponseEntity.notFound().build();
    repo.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
