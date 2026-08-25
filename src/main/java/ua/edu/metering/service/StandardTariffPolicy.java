package ua.edu.metering.service;

import ua.edu.metering.model.Tariff;

public class StandardTariffPolicy implements TariffPolicy {
    @Override
    public double calculate(double consumption, Tariff tariff) {
        double amount = consumption * tariff.getPricePerUnit();
        return Math.round(amount * 100.0) / 100.0;
    }
}
