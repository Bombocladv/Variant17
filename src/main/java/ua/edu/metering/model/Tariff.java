package ua.edu.metering.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Tariff implements Serializable {
    private final MeterType type;
    private final double pricePerUnit;
    private final LocalDate validFrom;

    public Tariff(MeterType type, double pricePerUnit, LocalDate validFrom) {
        if (pricePerUnit < 0) {
            throw new IllegalArgumentException("Тариф не може бути від'ємним");
        }
        this.type = type;
        this.pricePerUnit = pricePerUnit;
        this.validFrom = validFrom;
    }

    public MeterType getType() {
        return type;
    }

    public double getPricePerUnit() {
        return pricePerUnit;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }
}
