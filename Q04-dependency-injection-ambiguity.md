# 🔀 Q04. Dependency Injection: Ambiguity

![topic](https://img.shields.io/badge/topic-Dependency%20Injection-6DB33F?style=flat-square&logo=spring)

## ❌ Buggy code

```java
public interface Notifier { void send(String msg); }

@Component
public class EmailNotifier implements Notifier {
    public void send(String msg) { /* email */ }
}

@Component
public class SmsNotifier implements Notifier {
    public void send(String msg) { /* sms */ }
}

@Service
public class AlertService {
    private final Notifier notifier;

    public AlertService(Notifier notifier) {
        this.notifier = notifier;
    }
}
```

## 🔍 What is wrong

1. `NoUniqueBeanDefinitionException` (reported as `UnsatisfiedDependencyException` at startup).
2. Two beans implement `Notifier`, so Spring cannot choose which one to inject.

## ✅ Corrected code

```java
// Fix 1: @Primary
@Component
@Primary
public class EmailNotifier implements Notifier { ... }

// Fix 2: @Qualifier
public AlertService(@Qualifier("emailNotifier") Notifier notifier) {
    this.notifier = notifier;
}
```

> 💡 Injecting `List<Notifier>` also works if every implementation is needed.

[⬅ Back to index](../README.md)
