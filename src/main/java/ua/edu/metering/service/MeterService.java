package ua.edu.metering.service;

import ua.edu.metering.data.ApplicationData;
import ua.edu.metering.model.ElectricityMeter;
import ua.edu.metering.model.GasMeter;
import ua.edu.metering.model.Meter;
import ua.edu.metering.model.MeterType;
import ua.edu.metering.model.Reading;
import ua.edu.metering.model.User;
import ua.edu.metering.model.WaterMeter;
import ua.edu.metering.util.IdGenerator;

import java.time.YearMonth;
import java.util.List;

public class MeterService {
    private final ApplicationData data;

    public MeterService(ApplicationData data) {
        this.data = data;
    }

    public User registerUser(String fullName, String email) {
        String id = IdGenerator.next("USR");
        User user = new User(id, fullName, email);
        data.getUsers().put(id, user);
        return user;
    }

    public Meter addMeter(String userId, MeterType type,
                          String serialNumber, String title) {
        User user = findUser(userId);
        String id = IdGenerator.next("MTR");

        Meter meter = switch (type) {
            case WATER -> new WaterMeter(id, userId, serialNumber, title);
            case ELECTRICITY -> new ElectricityMeter(id, userId, serialNumber, title);
            case GAS -> new GasMeter(id, userId, serialNumber, title);
        };

        data.getMeters().put(id, meter);
        user.addMeter(id);
        return meter;
    }

    public Reading addReading(String meterId, YearMonth month, double value) {
        Meter meter = findMeter(meterId);
        Reading reading = new Reading(month, value);
        meter.addReading(reading);
        return reading;
    }

    public User findUser(String id) {
        User user = data.getUsers().get(id);
        if (user == null) {
            throw new IllegalArgumentException("Користувача не знайдено: " + id);
        }
        return user;
    }

    public Meter findMeter(String id) {
        Meter meter = data.getMeters().get(id);
        if (meter == null) {
            throw new IllegalArgumentException("Лічильник не знайдено: " + id);
        }
        return meter;
    }

    public List<Meter> getAllMeters() {
        return List.copyOf(data.getMeters().values());
    }
}
