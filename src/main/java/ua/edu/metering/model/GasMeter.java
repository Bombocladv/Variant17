package ua.edu.metering.model;

public class GasMeter extends Meter {
    public GasMeter(String id, String userId, String serialNumber, String title) {
        super(id, userId, serialNumber, title, MeterType.GAS);
    }

    @Override
    public String getInputHint() {
        return "Введіть загальний показник газу у м3";
    }
}
