# BaseEntity.java

## Source Code
```java
package com.agrisphere.model;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;

public abstract class BaseEntity {
    protected Long id;
    protected LocalDateTime createdAt;
    protected LocalDateTime updatedAt;

    private static final AtomicLong idGenerator = new AtomicLong(1);

    public BaseEntity() {
        this.id = idGenerator.getAndIncrement();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
```

## Important Parts & Notes
- **Abstract Base**: Provides common properties for all entities in the system.
- **`id` Generation**: Uses an `AtomicLong` to thread-safely generate unique IDs in-memory. *Note: For production, this would be replaced by database-generated IDs.*
- **Timestamps**: Automatically sets `createdAt` and `updatedAt` when an object is instantiated.
