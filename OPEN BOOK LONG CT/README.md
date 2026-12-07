# Spring Boot Cognitive Skills Assessment

Study notes for a Spring Boot assessment. Each question shows broken code, explains what is wrong and why, and gives a corrected version.

Topics covered: Framework, JPA, Annotations, Dependency Injection, IoC, JDBC, REST API.

Note: These are learning notes. If you are working on a graded assignment, write your own answers from your understanding and follow your institution's academic integrity policy.

## Index

- [Q01. Framework Basics (Main Class)](#q01-framework-basics-main-class)
- [Q02. Annotation: Stereotypes](#q02-annotation-stereotypes)
- [Q03. Dependency Injection](#q03-dependency-injection)
- [Q04. Dependency Injection: Ambiguity](#q04-dependency-injection-ambiguity)
- [Q05. IoC: Bean Configuration](#q05-ioc-bean-configuration)
- [Q06. JPA: Entity Mapping](#q06-jpa-entity-mapping)
- [Q07. JPA: Repository](#q07-jpa-repository)
- [Q08. JDBC](#q08-jdbc)
- [Q09. REST API: Controller](#q09-rest-api-controller)
- [Q10. REST API: HTTP Semantics & Error Handling](#q10-rest-api-http-semantics--error-handling)

---

## Q01. Framework Basics (Main Class)

Topic: Framework

### Buggy code

```java
package com.example.demo;

public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class);
    }
}
```

### What is wrong

1. No `@SpringBootApplication`, so there is no auto-configuration or component scanning.
2. `SpringApplication` is used without its import (compile error).
3. `args` is not passed to `run()`, so command-line arguments are ignored (minor).

### Corrected code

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

---

## Q02. Annotation: Stereotypes

Topic: Annotation

### Buggy code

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

### What is wrong

1. `OrderService` holds business logic but is annotated `@Repository`; it should be `@Service`.
2. `OrderRepository` has no stereotype annotation, so component scanning never registers it as a bean.
3. Injection therefore fails with `NoSuchBeanDefinitionException` (wrapped in `UnsatisfiedDependencyException`).

### Corrected code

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

---

## Q03. Dependency Injection

Topic: Dependency Injection

### Buggy code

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

### What is wrong

1. A `NullPointerException` occurs at startup.
2. Spring injects `@Autowired` fields **after** the constructor finishes, so `gateway` is still `null` when `gateway.init()` runs.

### Corrected code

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

---

## Q04. Dependency Injection: Ambiguity

Topic: Dependency Injection

### Buggy code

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

### What is wrong

1. `NoUniqueBeanDefinitionException` (reported as `UnsatisfiedDependencyException` at startup).
2. Two beans implement `Notifier`, so Spring cannot choose which one to inject.

### Corrected code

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

Note: Injecting `List<Notifier>` also works if every implementation is needed.

---

## Q05. IoC: Bean Configuration

Topic: IoC

### Buggy code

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

### What is wrong

1. `new AppConfig().dataSource()` bypasses the container, so the `DataSource` is not the managed singleton.
2. Every call can create another connection pool.
3. Spring's lifecycle handling (init/close) and the `@Configuration` proxy do not apply.
4. `ReportService` is tightly coupled to `AppConfig`, which makes testing harder.

### Corrected code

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

---

## Q06. JPA: Entity Mapping

Topic: JPA

### Buggy code

```java
@Entity
public class Student {

    private Long id;
    private String name;

    @Column(name = "email")
    private String email

    public Student() {}
}
```

### What is wrong

1. `id` has no `@Id`, so the entity has no primary key.
2. Missing semicolon after `private String email` (syntax error).
3. No JPA imports (`jakarta.persistence.*`, or `javax.persistence.*` on older Spring Boot).
4. No `@GeneratedValue` (best practice).
5. No getters and setters (best practice).

### Corrected code

```java
import jakarta.persistence.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "email")
    private String email;

    public Student() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
```

---

## Q07. JPA: Repository

Topic: JPA

### Buggy code

```java
@Repository
public class StudentRepository extends JpaRepository<Student> {

    List<Student> findByNameAndAge(String name);
}
```

### What is wrong

1. It is a `class`; it must be an `interface` so Spring Data can generate the implementation.
2. `JpaRepository` needs two type arguments: the entity and its ID type, `<Student, Long>`.
3. `findByNameAndAge` has one parameter but two properties in its name; it needs `(String name, int age)`, and `Student` needs an `age` field.
4. `@Repository` is optional on a Spring Data interface.

### Corrected code

```java
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByNameAndAge(String name, int age);
}
```

---

## Q08. JDBC

Topic: JDBC

### Buggy code

```java
public List<String> getNames(String city) throws SQLException {
    Connection conn = DriverManager.getConnection(url, user, pass);
    Statement stmt = conn.createStatement();
    ResultSet rs = stmt.executeQuery(
        "SELECT name FROM users WHERE city = '" + city + "'");

    List<String> names = new ArrayList<>();
    while (rs.next()) {
        names.add(rs.getString("name"));
    }
    return names;
}
```

### What is wrong

1. **SQL injection:** user input `city` is concatenated into the query.
2. **Resource leak:** `Connection`, `Statement` and `ResultSet` are never closed.

### Corrected code

```java
// PreparedStatement + try-with-resources
public List<String> getNames(String city) throws SQLException {
    String sql = "SELECT name FROM users WHERE city = ?";
    List<String> names = new ArrayList<>();

    try (Connection conn = DriverManager.getConnection(url, user, pass);
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, city);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                names.add(rs.getString("name"));
            }
        }
    }
    return names;
}

// Spring JdbcTemplate alternative
public List<String> getNames(String city) {
    return jdbcTemplate.queryForList(
        "SELECT name FROM users WHERE city = ?", String.class, city);
}
```

---

## Q09. REST API: Controller

Topic: REST API

### Buggy code

```java
@Controller
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public User getUser(Long id) {
        return userService.findById(id);
    }

    @PostMapping
    public User create(User user) {
        return userService.save(user);
    }
}
```

### What is wrong

1. `@Controller` treats return values as view names; use `@RestController` (or `@ResponseBody`).
2. `getUser(Long id)` lacks `@PathVariable`, so `id` is never bound from `/api/users/5`.
3. `create(User user)` lacks `@RequestBody`, so the JSON body is not deserialized.

### Corrected code

```java
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@RequestBody User user) {
        return userService.save(user);
    }
}
```

---

## Q10. REST API: HTTP Semantics & Error Handling

Topic: REST API

### Buggy code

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

### What is wrong

1. `findById(id).get()` throws `NoSuchElementException` (HTTP 500) when nothing is found; it should return **404**.
2. Deletion uses `POST /delete/{id}`; REST convention is `DELETE /api/products/{id}`.
3. Returning the string `"deleted"` gives a vague 200; a successful delete should return **204 No Content**.
4. Field injection should be constructor injection (best practice).

### Corrected code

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

---

Released under the MIT License.
