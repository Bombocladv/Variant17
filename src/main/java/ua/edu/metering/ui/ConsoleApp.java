package ua.edu.metering.ui;

import ua.edu.metering.data.ApplicationData;
import ua.edu.metering.model.Bill;
import ua.edu.metering.model.Meter;
import ua.edu.metering.model.MeterType;
import ua.edu.metering.model.User;
import ua.edu.metering.service.BillingService;
import ua.edu.metering.service.ConsoleReminderListener;
import ua.edu.metering.service.MeterService;
import ua.edu.metering.service.ReminderService;
import ua.edu.metering.service.StandardTariffPolicy;
import ua.edu.metering.service.TariffCatalog;
import ua.edu.metering.service.TextChartService;
import ua.edu.metering.storage.FileStorage;

import java.nio.file.Path;
import java.time.YearMonth;
import java.util.Scanner;

public class ConsoleApp {
    private final Scanner scanner = new Scanner(System.in);
    private final FileStorage fileStorage = new FileStorage();
    private final TariffCatalog tariffCatalog = new TariffCatalog();
    private final TextChartService chartService = new TextChartService();
    private ApplicationData data = new ApplicationData();
    private MeterService meterService;
    private BillingService billingService;
    private ReminderService reminderService;

    public ConsoleApp() {
        connectServices();
    }

    public void run() {
        System.out.println("Електронна система обліку лічильників");
        boolean running = true;
        while (running) {
            printMenu();
            String command = scanner.nextLine().trim();
            try {
                switch (command) {
                    case "1" -> registerUser();
                    case "2" -> addMeter();
                    case "3" -> addReading();
                    case "4" -> showMeters();
                    case "5" -> showChart();
                    case "6" -> createBill();
                    case "7" -> checkReminders();
                    case "8" -> save();
                    case "9" -> load();
                    case "10" -> createDemoData();
                    case "0" -> running = false;
                    default -> System.out.println("Невідомий пункт меню.");
                }
            } catch (Exception exception) {
                System.out.println("Помилка: " + exception.getMessage());
            }
        }
        System.out.println("Роботу програми завершено.");
    }

    private void registerUser() {
        System.out.print("ПІБ: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        User user = meterService.registerUser(name, email);
        System.out.println("Користувача створено: " + user.getId());
    }

    private void addMeter() {
        System.out.print("ID користувача: ");
        String userId = scanner.nextLine();
        MeterType type = readMeterType();
        System.out.print("Серійний номер: ");
        String serial = scanner.nextLine();
        System.out.print("Назва лічильника: ");
        String title = scanner.nextLine();
        Meter meter = meterService.addMeter(userId, type, serial, title);
        System.out.println("Лічильник додано: " + meter.getId());
    }

    private void addReading() {
        Meter meter = askMeter();
        System.out.println(meter.getInputHint());
        System.out.print("Місяць (РРРР-ММ): ");
        YearMonth month = YearMonth.parse(scanner.nextLine());
        System.out.print("Показник: ");
        double value = Double.parseDouble(scanner.nextLine().replace(',', '.'));
        meterService.addReading(meter.getId(), month, value);
        System.out.println("Показник збережено.");
    }

    private void showMeters() {
        if (meterService.getAllMeters().isEmpty()) {
            System.out.println("Лічильників ще немає.");
            return;
        }
        for (Meter meter : meterService.getAllMeters()) {
            String latest = meter.getLatestReading() == null
                    ? "немає показників"
                    : meter.getLatestReading().getMonth() + " = "
                    + meter.getLatestReading().getValue();
            System.out.printf("%s | %s | %s | %s%n",
                    meter.getId(), meter.getType().getTitle(), meter.getTitle(), latest);
        }
    }

    private void showChart() {
        Meter meter = askMeter();
        System.out.println(chartService.buildConsumptionChart(meter));
    }

    private void createBill() {
        Meter meter = askMeter();
        System.out.print("Місяць розрахунку (РРРР-ММ): ");
        YearMonth month = YearMonth.parse(scanner.nextLine());
        Bill bill = billingService.createBill(meter.getId(), month);
        System.out.printf("Споживання: %.2f %s%n",
                bill.getConsumption(), meter.getType().getUnit());
        System.out.printf("Тариф: %.2f грн; до сплати: %.2f грн%n",
                bill.getTariff(), bill.getAmount());
    }

    private void checkReminders() {
        System.out.print("Місяць перевірки (РРРР-ММ): ");
        YearMonth month = YearMonth.parse(scanner.nextLine());
        int count = reminderService.checkMissingReadings(month);
        System.out.println("Сформовано нагадувань: " + count);
    }

    private void save() throws Exception {
        fileStorage.save(data, Path.of("metering-data.bin"));
        System.out.println("Дані збережено у файл metering-data.bin");
    }

    private void load() throws Exception {
        data = fileStorage.load(Path.of("metering-data.bin"));
        connectServices();
        System.out.println("Дані завантажено.");
    }

    private void createDemoData() {
        User user = meterService.registerUser("Олена Петренко", "olena@example.com");
        Meter water = meterService.addMeter(user.getId(), MeterType.WATER,
                "W-20491", "Холодна вода");
        Meter electricity = meterService.addMeter(user.getId(), MeterType.ELECTRICITY,
                "E-81035", "Квартирний лічильник");

        meterService.addReading(water.getId(), YearMonth.of(2026, 4), 120.0);
        meterService.addReading(water.getId(), YearMonth.of(2026, 5), 126.4);
        meterService.addReading(water.getId(), YearMonth.of(2026, 6), 131.1);
        meterService.addReading(water.getId(), YearMonth.of(2026, 7), 138.3);

        meterService.addReading(electricity.getId(), YearMonth.of(2026, 4), 2410.0);
        meterService.addReading(electricity.getId(), YearMonth.of(2026, 5), 2565.0);
        meterService.addReading(electricity.getId(), YearMonth.of(2026, 6), 2690.0);
        meterService.addReading(electricity.getId(), YearMonth.of(2026, 7), 2870.0);

        System.out.println("Демонстраційні дані створено.");
        System.out.println("ID води: " + water.getId());
        System.out.println("ID електроенергії: " + electricity.getId());
    }

    private Meter askMeter() {
        System.out.print("ID лічильника: ");
        return meterService.findMeter(scanner.nextLine().trim());
    }

    private MeterType readMeterType() {
        System.out.print("Тип (1 - вода, 2 - електроенергія, 3 - газ): ");
        return switch (scanner.nextLine().trim()) {
            case "1" -> MeterType.WATER;
            case "2" -> MeterType.ELECTRICITY;
            case "3" -> MeterType.GAS;
            default -> throw new IllegalArgumentException("Невідомий тип лічильника");
        };
    }

    private void connectServices() {
        meterService = new MeterService(data);
        billingService = new BillingService(
                data, meterService, tariffCatalog, new StandardTariffPolicy());
        reminderService = new ReminderService(data);
        reminderService.addListener(new ConsoleReminderListener());
    }

    private void printMenu() {
        System.out.println("\n--- ГОЛОВНЕ МЕНЮ ---");
        System.out.println("1. Зареєструвати користувача");
        System.out.println("2. Додати лічильник");
        System.out.println("3. Внести щомісячний показник");
        System.out.println("4. Переглянути лічильники");
        System.out.println("5. Показати графік споживання");
        System.out.println("6. Розрахувати суму до сплати");
        System.out.println("7. Перевірити нагадування");
        System.out.println("8. Зберегти дані");
        System.out.println("9. Завантажити дані");
        System.out.println("10. Створити демонстраційні дані");
        System.out.println("0. Вийти");
        System.out.print("Оберіть пункт: ");
    }
}
