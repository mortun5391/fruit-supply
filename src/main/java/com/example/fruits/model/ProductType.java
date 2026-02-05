package com.example.fruits.model;

public enum ProductType {
    APPLE_GALA(ProductCategory.APPLE, "Apple Gala"),
    APPLE_GOLDEN(ProductCategory.APPLE, "Apple Golden"),
    PEAR_CONFERENCE(ProductCategory.PEAR, "Pear Conference"),
    PEAR_WILLIAMS(ProductCategory.PEAR, "Pear Williams");

    private final ProductCategory category;
    private final String displayName;

    ProductType(ProductCategory category, String displayName) {
        this.category = category;
        this.displayName = displayName;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public String getDisplayName() {
        return displayName;
    }
}
