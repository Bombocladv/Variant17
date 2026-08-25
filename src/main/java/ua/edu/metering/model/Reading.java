package ua.edu.metering.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.YearMonth;

public class Reading implements Serializable {
    private final YearMonth month;
    private final double value;
    private final LocalDateTime submittedAt;

    public Reading(YearMonth month, double value) {
        if (month == null) {
            throw new IllegalArgumentException("Місяць не вказано");
        }
        if (value < 0) {
            throw new IllegalArgumentException("Показник не може бути від'ємним");
        }
        this.month = month;
        this.value = value;
        this.submittedAt = LocalDateTime.now();
    }

    public YearMonth getMonth() {
        return month;
    }

    public double getValue() {
        return value;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }
}
