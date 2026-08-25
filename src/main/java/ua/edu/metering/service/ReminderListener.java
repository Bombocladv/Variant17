package ua.edu.metering.service;

import ua.edu.metering.model.Meter;
import ua.edu.metering.model.User;

import java.time.YearMonth;

public interface ReminderListener {
    void onReadingMissing(User user, Meter meter, YearMonth month);
}
