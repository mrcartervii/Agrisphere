# UserService.java

## Source Code
```java
package com.agrisphere.service;

import com.agrisphere.model.*;
import com.agrisphere.repository.*;
import org.mindrot.jbcrypt.BCrypt;
import java.time.LocalDateTime;
import java.util.*;

public class UserService {
    private final UserRepository userRepository;

    public User register(User user, String password) {
        user.setPasswordHash(BCrypt.hashpw(password, BCrypt.gensalt()));
        return userRepository.save(user);
    }

    public User authenticate(String email, String password) {
        // [Login logic with BCrypt validation...]
    }

    public User verifyEmail(Long userId) {
        // [Verification and activation logic...]
    }
}
```

## Important Parts & Notes
- **Secure Identity**: Uses **BCrypt** for one-way password hashing during registration and verification during login.
- **Profile Management**: `updateProfile` allows users to maintain their company details and geographical context.
- **Lifecycle Management**: Handles the transition from `PENDING` to `ACTIVE` status via the `verifyEmail` stub.
- **Discovery**: `getAllFarmers` and `getAllBuyers` facilitate role-specific networking within the platform.
