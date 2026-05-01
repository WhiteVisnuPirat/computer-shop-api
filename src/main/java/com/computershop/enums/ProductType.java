package com.computershop.enums;

public enum ProductType {
    DESKTOP("desktops", "Настольный компьютер"),
    LAPTOP("laptops", "Ноутбук"),
    MONITOR("monitors", "Монитор"),
    HARD_DRIVE("hard-drives", "Жесткий диск");

    private final String apiPath;
    private final String description;

    ProductType(String apiPath, String description) {
        this.apiPath = apiPath;
        this.description = description;
    }

    public String getApiPath() { return apiPath; }
    public String getDescription() { return description; }
}