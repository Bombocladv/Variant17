package ua.edu.metering.model;

public class WaterMeter extends Meter {
    public WaterMeter(String id, String userId, String serialNumber, String title) {
        super(id, userId, serialNumber, title, MeterType.WATER);
    }

    @Override
    public String getInputHint() {
        return "Введіть загальний показник води у м3";
    }
}
