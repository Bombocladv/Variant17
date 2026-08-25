package ua.edu.metering.model;

import java.io.Serializable;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public abstract class Meter implements Serializable {
    private final String id;
    private final String userId;
    private final String serialNumber;
    private final String title;
    private final MeterType type;
    private final List<Reading> readings = new ArrayList<>();

    protected Meter(String id, String userId, String serialNumber,
                    String title, MeterType type) {
        this.id = requireText(id, "Ідентифікатор");
        this.userId = requireText(userId, "Власник");
        this.serialNumber = requireText(serialNumber, "Серійний номер");
        this.title = requireText(title, "Назва");
        this.type = type;
    }

    public void addReading(Reading reading) {
        if (hasReading(reading.getMonth())) {
            throw new IllegalArgumentException("Показник за цей місяць уже внесено");
        }

        Reading latest = getLatestReading();
        if (latest != null && reading.getMonth().isAfter(latest.getMonth())
                && reading.getValue() < latest.getValue()) {
            throw new IllegalArgumentException("Новий показник не може бути меншим за попередній");
        }

        readings.add(reading);
        readings.sort(Comparator.comparing(Reading::getMonth));
    }

    public double getConsumption(YearMonth month) {
        List<Reading> ordered = getReadings();
        for (int i = 1; i < ordered.size(); i++) {
            if (ordered.get(i).getMonth().equals(month)) {
                return ordered.get(i).getValue() - ordered.get(i - 1).getValue();
            }
        }
        throw new IllegalStateException("Для розрахунку потрібні показники за два місяці");
    }

    public boolean hasReading(YearMonth month) {
        return readings.stream().anyMatch(r -> r.getMonth().equals(month));
    }

    public Reading getLatestReading() {
        return readings.stream()
                .max(Comparator.comparing(Reading::getMonth))
                .orElse(null);
    }

    public List<Reading> getReadings() {
        return readings.stream()
                .sorted(Comparator.comparing(Reading::getMonth))
                .toList();
    }

    public abstract String getInputHint();

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public String getTitle() {
        return title;
    }

    public MeterType getType() {
        return type;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " не може бути порожнім");
        }
        return value.trim();
    }
}
