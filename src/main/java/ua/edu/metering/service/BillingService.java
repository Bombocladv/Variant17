package ua.edu.metering.service;

import ua.edu.metering.data.ApplicationData;
import ua.edu.metering.model.Bill;
import ua.edu.metering.model.Meter;
import ua.edu.metering.model.Tariff;
import ua.edu.metering.util.IdGenerator;

import java.time.YearMonth;

public class BillingService {
    private final ApplicationData data;
    private final MeterService meterService;
    private final TariffCatalog tariffCatalog;
    private final TariffPolicy tariffPolicy;

    public BillingService(ApplicationData data, MeterService meterService,
                          TariffCatalog tariffCatalog, TariffPolicy tariffPolicy) {
        this.data = data;
        this.meterService = meterService;
        this.tariffCatalog = tariffCatalog;
        this.tariffPolicy = tariffPolicy;
    }

    public Bill createBill(String meterId, YearMonth month) {
        Meter meter = meterService.findMeter(meterId);
        double consumption = meter.getConsumption(month);
        Tariff tariff = tariffCatalog.get(meter.getType());
        double amount = tariffPolicy.calculate(consumption, tariff);

        Bill bill = new Bill(
                IdGenerator.next("BILL"),
                meterId,
                month,
                consumption,
                tariff.getPricePerUnit(),
                amount
        );
        data.getBills().add(bill);
        return bill;
    }
}
