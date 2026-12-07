# 🏷️ Q02. Annotation: Stereotypes

![topic](https://img.shields.io/badge/topic-Annotation-6DB33F?style=flat-square&logo=spring)

## ❌ Buggy code

```java
@Repository
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public List<Order> findAll() {
        return orderRepository.findAll();
    }
}

public class OrderRepository {
    public List<Order> findAll() { return new ArrayList<>(); }
}
```

## 🔍 What is wrong

1. `OrderService` holds business logic but is annotated `@Repository`; it should be `@Service`.
2. `OrderRepository` has no stereotype annotation, so component scanning never registers it as a bean.
3. Injection therefore fails with `NoSuchBeanDefinitionException` (wrapped in `UnsatisfiedDependencyException`).

## ✅ Corrected code

```java
@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }
}

@Repository
public class OrderRepository {
    public List<Order> findAll() { return new ArrayList<>(); }
}
```

[⬅ Back to index](../README.md)
