package ua.edu.metering.model;

import java.io.Serializable;

public enum MeterType implements Serializable {
    WATER("Вода", "м3"),
    ELECTRICITY("Електроенергія", "кВт·год"),
    GAS("Газ", "м3");

    private final String title;
    private final String unit;

    MeterType(String title, String unit) {
        this.title = title;
        this.unit = unit;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }
}
