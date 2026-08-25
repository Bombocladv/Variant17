package ua.edu.metering.service;

import ua.edu.metering.data.ApplicationData;
import ua.edu.metering.model.Meter;
import ua.edu.metering.model.User;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class ReminderService {
    private final ApplicationData data;
    private final List<ReminderListener> listeners = new ArrayList<>();

    public ReminderService(ApplicationData data) {
        this.data = data;
    }

    public void addListener(ReminderListener listener) {
        listeners.add(listener);
    }

    public int checkMissingReadings(YearMonth month) {
        int count = 0;
        for (Meter meter : data.getMeters().values()) {
            if (!meter.hasReading(month)) {
                User user = data.getUsers().get(meter.getUserId());
                listeners.forEach(listener ->
                        listener.onReadingMissing(user, meter, month));
                count++;
            }
        }
        return count;
    }
}
