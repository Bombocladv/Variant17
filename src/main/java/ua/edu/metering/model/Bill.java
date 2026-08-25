package ua.edu.metering.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.YearMonth;

public class Bill implements Serializable {
    private final String id;
    private final String meterId;
    private final YearMonth month;
    private final double consumption;
    private final double tariff;
    private final double amount;
    private final LocalDateTime createdAt;

    public Bill(String id, String meterId, YearMonth month, double consumption,
                double tariff, double amount) {
        this.id = id;
        this.meterId = meterId;
        this.month = month;
        this.consumption = consumption;
        this.tariff = tariff;
        this.amount = amount;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getMeterId() {
        return meterId;
    }

    public YearMonth getMonth() {
        return month;
    }

    public double getConsumption() {
        return consumption;
    }

    public double getTariff() {
        return tariff;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
