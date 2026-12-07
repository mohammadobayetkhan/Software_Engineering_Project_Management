# 💉 Q03. Dependency Injection

![topic](https://img.shields.io/badge/topic-Dependency%20Injection-6DB33F?style=flat-square&logo=spring)

## ❌ Buggy code

```java
@Service
public class PaymentService {

    @Autowired
    private PaymentGateway gateway;

    public PaymentService() {
        gateway.init();
    }
}
```

## 🔍 What is wrong

1. A `NullPointerException` occurs at startup.
2. Spring injects `@Autowired` fields **after** the constructor finishes, so `gateway` is still `null` when `gateway.init()` runs.

## ✅ Corrected code

```java
// Fix 1: constructor injection
@Service
public class PaymentService {
    private final PaymentGateway gateway;

    public PaymentService(PaymentGateway gateway) {
        this.gateway = gateway;
        this.gateway.init();
    }
}

// Fix 2: lifecycle callback
@Service
public class PaymentService {
    @Autowired
    private PaymentGateway gateway;

    @PostConstruct
    public void init() {
        gateway.init();   // runs after injection is complete
    }
}
```

[⬅ Back to index](../README.md)
