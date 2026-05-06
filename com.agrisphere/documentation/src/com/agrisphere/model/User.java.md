# User.java

## Source Code
```java
package com.agrisphere.model;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class User extends BaseEntity {
    private String email;
    private String passwordHash;
    private String firstName;
    private String lastName;
    private String phone;
    private UserRole role;
    private UserStatus status;
    private String companyName;
    private String address;
    private String country;
    private String continent;
    private String preferredLanguage;
    private LocalDateTime lastLogin;
    private boolean emailVerified;
    private Map<String, Object> preferences = new HashMap<>();

    public User() {
        super();
        this.status = UserStatus.PENDING;
        this.emailVerified = false;
        this.preferredLanguage = "en";
    }

    // [Getters and Setters...]
}
```

## Important Parts & Notes
- **Global Context**: Includes `continent` and `preferredLanguage` fields, supporting the global nature of the AgriSphere platform.
- **Security**: Stores a `passwordHash` rather than plan text.
- **Roles & Status**: Uses `UserRole` and `UserStatus` enums to manage access control and account lifecycle.
- **Flexible Preferences**: A `Map<String, Object>` allows for storing UI preferences or notification settings without changing the database schema.
- **Initialization**: Defaults to `PENDING` status until verified.
