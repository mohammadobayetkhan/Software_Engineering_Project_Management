# 🔄 Q05. IoC: Bean Configuration

![topic](https://img.shields.io/badge/topic-IoC-6DB33F?style=flat-square&logo=spring)

## ❌ Buggy code

```java
@Configuration
public class AppConfig {

    @Bean
    public DataSource dataSource() {
        return new HikariDataSource();
    }
}

@Service
public class ReportService {
    public void run() {
        DataSource ds = new AppConfig().dataSource();
        // use ds
    }
}
```

## 🔍 What is wrong

1. `new AppConfig().dataSource()` bypasses the container, so the `DataSource` is not the managed singleton.
2. Every call can create another connection pool.
3. Spring's lifecycle handling (init/close) and the `@Configuration` proxy do not apply.
4. `ReportService` is tightly coupled to `AppConfig`, which makes testing harder.

## ✅ Corrected code

```java
@Configuration
public class AppConfig {
    @Bean
    public DataSource dataSource() {
        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl("jdbc:mysql://localhost:3306/db");
        ds.setUsername("user");
        ds.setPassword("pass");
        return ds;
    }
}

@Service
public class ReportService {
    private final DataSource ds;

    public ReportService(DataSource ds) {
        this.ds = ds;
    }

    public void run() {
        // use ds
    }
}
```

[⬅ Back to index](../README.md)
