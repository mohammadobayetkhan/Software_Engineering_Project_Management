# 🛡️ Q10. REST API: HTTP Semantics & Error Handling

![topic](https://img.shields.io/badge/topic-REST%20API-6DB33F?style=flat-square&logo=spring)

## ❌ Buggy code

```java
@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) {
        return repo.findById(id).get();
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "deleted";
    }
}
```

## 🔍 What is wrong

1. `findById(id).get()` throws `NoSuchElementException` (HTTP 500) when nothing is found; it should return **404**.
2. Deletion uses `POST /delete/{id}`; REST convention is `DELETE /api/products/{id}`.
3. Returning the string `"deleted"` gives a vague 200; a successful delete should return **204 No Content**.
4. Field injection should be constructor injection (best practice).

## ✅ Corrected code

```java
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable Long id) {
        return repo.findById(id)
                   .map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
```

[⬅ Back to index](../README.md)
