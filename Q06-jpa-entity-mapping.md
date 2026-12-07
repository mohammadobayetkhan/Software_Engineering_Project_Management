# 🗃️ Q06. JPA: Entity Mapping

![topic](https://img.shields.io/badge/topic-JPA-6DB33F?style=flat-square&logo=spring)

## ❌ Buggy code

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

## 🔍 What is wrong

1. `id` has no `@Id`, so the entity has no primary key.
2. Missing semicolon after `private String email` (syntax error).
3. No JPA imports (`jakarta.persistence.*`, or `javax.persistence.*` on older Spring Boot).
4. No `@GeneratedValue` (best practice).
5. No getters and setters (best practice).

## ✅ Corrected code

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

[⬅ Back to index](../README.md)
