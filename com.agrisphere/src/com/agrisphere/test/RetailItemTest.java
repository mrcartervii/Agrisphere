package com.agrisphere.test;

import com.agrisphere.model.RetailItem;

public class RetailItemTest {
    public static void main(String[] args) {
        RetailItem item1 = new RetailItem("Jacket", 12, 59.95);
        RetailItem item2 = new RetailItem("Designer Jeans", 40, 34.95);
        RetailItem item3 = new RetailItem("Shirt", 20, 24.95);

        System.out.println("Item 1: " + item1.getDescription() +
                ", Units: " + item1.getUnitsOnHand() +
                ", Price: $" + item1.getPrice());

        System.out.println("Item 2: " + item2.getDescription() +
                ", Units: " + item2.getUnitsOnHand() +
                ", Price: $" + item2.getPrice());

        System.out.println("Item 3: " + item3.getDescription() +
                ", Units: " + item3.getUnitsOnHand() +
                ", Price: $" + item3.getPrice());
    }
}
