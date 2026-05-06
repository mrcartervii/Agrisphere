# UserRepository.java

## Source Code
```java
package com.agrisphere.repository;

import com.agrisphere.config.DatabaseConfig;
import com.agrisphere.model.User;
import com.agrisphere.model.UserRole;
import java.sql.*;
import java.util.*;

public class UserRepository {

    public UserRepository() {
        DatabaseConfig.initializeDatabase();
    }

    public User save(User user) {
        if (user.getId() == null || findById(user.getId()).isEmpty()) {
            return insert(user);
        } else {
            return update(user);
        }
    }

    // [JDBC Methods: insert, update, findById, findByEmail...]

    private User mapRowToUser(ResultSet rs) throws SQLException {
        // [Mapping logic...]
    }
}
```

## Important Parts & Notes
- **SQLite Implementation**: Unlike the other repositories that use in-memory maps, `UserRepository` is a full **JDBC implementation** pointing to SQLite.
- **SQL Integration**: Contains raw SQL strings for `INSERT`, `UPDATE`, and `SELECT` operations.
- **Schema Lifecycle**: calls `DatabaseConfig.initializeDatabase()` in its constructor to ensure the `users` table exists.
- **Identity Management**: `findByEmail()` is critical for the authentication flow, allowing the system to locate user records during login.
- **Database Mapping**: `mapRowToUser()` handles the conversion of SQL `ResultSet` rows back into Java `User` objects.
