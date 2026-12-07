# 🌐 Q09. REST API: Controller

![topic](https://img.shields.io/badge/topic-REST%20API-6DB33F?style=flat-square&logo=spring)

## ❌ Buggy code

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

## 🔍 What is wrong

1. `@Controller` treats return values as view names; use `@RestController` (or `@ResponseBody`).
2. `getUser(Long id)` lacks `@PathVariable`, so `id` is never bound from `/api/users/5`.
3. `create(User user)` lacks `@RequestBody`, so the JSON body is not deserialized.

## ✅ Corrected code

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

[⬅ Back to index](../README.md)
