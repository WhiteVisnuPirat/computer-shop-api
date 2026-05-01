package com.computershop.enums;

public enum FormFactor {
    DESKTOP("desktop", "Десктоп"),
    NETTOP("nettop", "Неттоп"),
    ALL_IN_ONE("all_in_one", "Моноблок");

    private final String code;
    private final String displayName;

    FormFactor(String code, String displayName) {
        this.code = code;
        this.displayName = displayName;
    }

    public String getCode() { return code; }
    public String getDisplayName() { return displayName; }
}