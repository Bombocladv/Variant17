package ua.edu.metering.service;

import ua.edu.metering.model.Tariff;

public interface TariffPolicy {
    double calculate(double consumption, Tariff tariff);
}
