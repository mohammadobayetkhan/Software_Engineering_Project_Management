# 🔌 Q08. JDBC

![topic](https://img.shields.io/badge/topic-JDBC-6DB33F?style=flat-square&logo=spring)

## ❌ Buggy code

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

## 🔍 What is wrong

1. **SQL injection:** user input `city` is concatenated into the query.
2. **Resource leak:** `Connection`, `Statement` and `ResultSet` are never closed.

## ✅ Corrected code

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

[⬅ Back to index](../README.md)
