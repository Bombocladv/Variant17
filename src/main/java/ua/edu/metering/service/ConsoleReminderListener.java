package ua.edu.metering.service;

import ua.edu.metering.model.Meter;
import ua.edu.metering.model.User;

import java.time.YearMonth;

public class ConsoleReminderListener implements ReminderListener {
    @Override
    public void onReadingMissing(User user, Meter meter, YearMonth month) {
        System.out.printf(
                "Нагадування для %s: внесіть показник '%s' за %s.%n",
                user.getFullName(), meter.getTitle(), month
        );
    }
}
