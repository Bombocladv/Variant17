package ua.edu.metering.model;

public class ElectricityMeter extends Meter {
    public ElectricityMeter(String id, String userId, String serialNumber, String title) {
        super(id, userId, serialNumber, title, MeterType.ELECTRICITY);
    }

    @Override
    public String getInputHint() {
        return "Введіть загальний показник електроенергії у кВт·год";
    }
}
