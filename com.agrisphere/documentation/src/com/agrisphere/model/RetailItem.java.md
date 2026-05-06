# RetailItem.java

## Source Code
```java
package com.agrisphere.model;

public class RetailItem {
    private String description;
    private double unitsOnHand;
    private double price;

    public RetailItem(String description, double unitsOnHand, double price) {
        this.description = description;
        this.unitsOnHand = unitsOnHand;
        this.price = price;
    }

    // [Getters and Setters...]
}
```

## Important Parts & Notes
- **Lightweight DTO**: Unlike other models, this doesn't extend `BaseEntity`, suggesting it's used as a Data Transfer Object for specific UI views rather than a core persistent entity.
- **Basic Attributes**: focuses on description and stock levels for quick retail summaries.
