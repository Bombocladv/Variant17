package ua.edu.metering.service;

import ua.edu.metering.model.MeterType;
import ua.edu.metering.model.Tariff;

import java.time.LocalDate;
import java.util.EnumMap;
import java.util.Map;

public class TariffCatalog {
    private final Map<MeterType, Tariff> tariffs = new EnumMap<>(MeterType.class);

    public TariffCatalog() {
        update(MeterType.WATER, 30.00);
        update(MeterType.ELECTRICITY, 4.32);
        update(MeterType.GAS, 8.00);
    }

    public void update(MeterType type, double pricePerUnit) {
        tariffs.put(type, new Tariff(type, pricePerUnit, LocalDate.now()));
    }

    public Tariff get(MeterType type) {
        Tariff tariff = tariffs.get(type);
        if (tariff == null) {
            throw new IllegalStateException("Тариф для послуги не задано");
        }
        return tariff;
    }
}
