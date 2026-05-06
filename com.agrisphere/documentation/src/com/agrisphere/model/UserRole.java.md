# UserRole.java

## Source Code
```java
package com.agrisphere.model;

public enum UserRole {
    FARMER, BUYER, LOGISTICS_PROVIDER, SME_BUSINESS, ADMIN, EXPORTER, WHOLESALER
}
```

## Important Parts & Notes
- **Role-Based Access Control (RBAC)**: Defines all valid user personas in the system.
- **Key Roles**:
    - `FARMER`: Sells raw products.
    - `LOGISTICS_PROVIDER`: Manages global shipping.
    - `SME_BUSINESS`: Retailers or small businesses using the SME dashboard.
    - `ADMIN`: Platform oversight.
- **Frontend Impact**: This enum is used in `app.js` to show/hide navigation items.
