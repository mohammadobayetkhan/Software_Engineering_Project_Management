# Spring Boot Cognitive Skills Assessment

Study notes for a Spring Boot assessment. Each of the 10 questions shows broken code, explains what is wrong and why, and gives a corrected version.

Topics covered: Framework, JPA, Annotations, Dependency Injection, IoC, JDBC, REST API.

Note: These are learning notes. If you are working on a graded assignment, write your own answers from your understanding and follow your institution's academic integrity policy.

## Index

| # | Question | Topic | Solution |
|---|----------|-------|----------|
| 01 | Framework Basics (Main Class) | `Framework` | [View solution](solutions/Q01-framework-basics-main-class.md) |
| 02 | Annotation: Stereotypes | `Annotation` | [View solution](solutions/Q02-annotation-stereotypes.md) |
| 03 | Dependency Injection | `Dependency Injection` | [View solution](solutions/Q03-dependency-injection.md) |
| 04 | Dependency Injection: Ambiguity | `Dependency Injection` | [View solution](solutions/Q04-dependency-injection-ambiguity.md) |
| 05 | IoC: Bean Configuration | `IoC` | [View solution](solutions/Q05-ioc-bean-configuration.md) |
| 06 | JPA: Entity Mapping | `JPA` | [View solution](solutions/Q06-jpa-entity-mapping.md) |
| 07 | JPA: Repository | `JPA` | [View solution](solutions/Q07-jpa-repository.md) |
| 08 | JDBC | `JDBC` | [View solution](solutions/Q08-jdbc.md) |
| 09 | REST API: Controller | `REST API` | [View solution](solutions/Q09-rest-api-controller.md) |
| 10 | REST API: HTTP Semantics & Error Handling | `REST API` | [View solution](solutions/Q10-rest-api-http-semantics-and-error-handling.md) |

## Quick Reference

| Concept | Remember this |
|---------|---------------|
| Entry point | `@SpringBootApplication` enables auto-configuration and component scanning |
| Stereotypes | `@Component` is generic; `@Service` for logic; `@Repository` for data access; `@Controller` / `@RestController` for web |
| Injection | Prefer constructor injection; fields are injected after the constructor runs |
| Ambiguity | Use `@Primary`, `@Qualifier`, or inject a `List<T>` |
| IoC | Never call `new` on a `@Configuration` class; let the container inject beans |
| JPA entity | Needs `@Entity`, `@Id`, and a no-arg constructor |
| Spring Data | A repository is an interface with `<Entity, IdType>` |
| JDBC | Use `PreparedStatement` and try-with-resources, or `JdbcTemplate` |
| REST | `@RestController`, `@PathVariable`, `@RequestBody` |
| HTTP | GET reads, POST creates, DELETE removes; return 201, 204 and 404 appropriately |

## Repository Structure

```
spring-boot-assessment-solutions/
  README.md
  LICENSE
  .gitignore
  docs/
    spring_boot_solutions.pdf
  solutions/
    Q01-framework-basics-main-class.md
    ...
    Q10-rest-api-http-semantics-and-error-handling.md
```

## How to Use

1. Clone the repository:

```bash
git clone https://github.com/<your-username>/spring-boot-assessment-solutions.git
```

2. Open the `solutions/` folder.
3. Try each question yourself first, then compare with the explanation.

## License

Released under the MIT License. See [LICENSE](LICENSE).
