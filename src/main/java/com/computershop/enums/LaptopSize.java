package com.computershop.enums;

public enum LaptopSize {
    SIZE_13(13, "13 дюймов"),
    SIZE_14(14, "14 дюймов"),
    SIZE_15(15, "15 дюймов"),
    SIZE_17(17, "17 дюймов");

    private final int inches;
    private final String displayName;

    LaptopSize(int inches, String displayName) {
        this.inches = inches;
        this.displayName = displayName;
    }

    public int getInches() { return inches; }
    public String getDisplayName() { return displayName; }
}