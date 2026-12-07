# 🚀 Q01. Framework Basics (Main Class)

![topic](https://img.shields.io/badge/topic-Framework-6DB33F?style=flat-square&logo=spring)

## ❌ Buggy code

```java
package com.example.demo;

public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class);
    }
}
```

## 🔍 What is wrong

1. No `@SpringBootApplication`, so there is no auto-configuration or component scanning.
2. `SpringApplication` is used without its import (compile error).
3. `args` is not passed to `run()`, so command-line arguments are ignored (minor).

## ✅ Corrected code

```java
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
```

[⬅ Back to index](../README.md)
