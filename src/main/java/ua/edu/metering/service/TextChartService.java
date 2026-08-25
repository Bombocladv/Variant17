package ua.edu.metering.service;

import ua.edu.metering.model.Meter;
import ua.edu.metering.model.Reading;

import java.util.ArrayList;
import java.util.List;

public class TextChartService {
    public String buildConsumptionChart(Meter meter) {
        List<Reading> readings = meter.getReadings();
        if (readings.size() < 2) {
            return "Для графіка потрібно щонайменше два показники.";
        }

        List<Double> values = new ArrayList<>();
        for (int i = 1; i < readings.size(); i++) {
            values.add(readings.get(i).getValue() - readings.get(i - 1).getValue());
        }
        double max = values.stream().mapToDouble(Double::doubleValue).max().orElse(1);

        StringBuilder chart = new StringBuilder();
        chart.append("Динаміка споживання: ").append(meter.getTitle()).append('\n');
        for (int i = 0; i < values.size(); i++) {
            double value = values.get(i);
            int barLength = max == 0 ? 0 : (int) Math.round(value / max * 25);
            chart.append(readings.get(i + 1).getMonth())
                    .append(" | ")
                    .append("█".repeat(barLength))
                    .append(String.format(" %.2f %s%n", value, meter.getType().getUnit()));
        }
        return chart.toString();
    }
}
