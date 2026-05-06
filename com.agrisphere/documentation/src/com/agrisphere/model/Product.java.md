# Product.java

## Source Code
```java
package com.agrisphere.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Product extends BaseEntity {
    private Long farmerId;
    private String name;
    private String category;
    private String variety;
    private double quantity;
    private String unit;
    private double pricePerUnit;
    private String currency;
    private String qualityGrade;
    private String originCountry;
    private String originContinent;
    private String originRegion;
    private String certification;
    private String description;
    private List<String> images = new ArrayList<>();
    private ProductStatus status;
    private LocalDateTime harvestDate;
    private LocalDateTime expiryDate;
    private boolean organic;
    private Map<String, Object> specifications = new HashMap<>();

    public Product() {
        super();
        this.status = ProductStatus.AVAILABLE;
        this.organic = false;
    }

    // [Getters and Setters...]
}
```

## Important Parts & Notes
- **Agricultural Specifics**: Includes `harvestDate`, `variety`, and `organic` flag, which are critical for agricultural trade.
- **Traceability**: `originCountry`, `originContinent`, and `originRegion` ensure buyers can trace the source of their products.
- **Visuals**: A list of `images` URLs allows for a rich marketplace display.
- **Quality Control**: `qualityGrade` and `certification` handle standards compliance.
- **Flexibility**: `specifications` map allows for crop-specific data (e.g., moisture content for grains, acidity for coffee) without rigid fields.
