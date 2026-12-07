# 📦 Q07. JPA: Repository

![topic](https://img.shields.io/badge/topic-JPA-6DB33F?style=flat-square&logo=spring)

## ❌ Buggy code

```java
@Repository
public class StudentRepository extends JpaRepository<Student> {

    List<Student> findByNameAndAge(String name);
}
```

## 🔍 What is wrong

1. It is a `class`; it must be an `interface` so Spring Data can generate the implementation.
2. `JpaRepository` needs two type arguments: the entity and its ID type, `<Student, Long>`.
3. `findByNameAndAge` has one parameter but two properties in its name; it needs `(String name, int age)`, and `Student` needs an `age` field.
4. `@Repository` is optional on a Spring Data interface.

## ✅ Corrected code

```java
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByNameAndAge(String name, int age);
}
```

[⬅ Back to index](../README.md)
