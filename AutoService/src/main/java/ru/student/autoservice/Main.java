package ru.student.autoservice;

import java.time.LocalDate;
import java.util.List;

/** Запускает демонстрацию базовых возможностей автосервиса. */
public class Main {
    /** Создаёт демонстрационные данные и показывает операции базового уровня. */
    public static void main(String[] args) {
        AutoService service = new AutoService();
        DiagnosticWork diagnostics = new DiagnosticWork("Диагностика", 150000, 1.5);
        RepairWork repair = new RepairWork("Замена тормозных колодок", 320000, 2.0);
        LocalDate today = LocalDate.now();

        for (int i = 1; i <= 30; i++) {
            Client client = new Client(i, "Клиент " + i, "+7-900-000-" + String.format("%04d", i));
            String vin = String.format("XTA000000000%05d", i);
            Car car = new Car(vin, "Lada", "Модель " + i, 2015 + i % 9, client);
            service.addCar(car);
            RepairRequest request = new RepairRequest(i, car, today.minusDays(i % 4), today.plusDays(5), List.of(diagnostics, repair));
            service.addRequest(request);
        }

        System.out.println("=== Автосервис: демонстрация ===");
        System.out.println("Добавлено автомобилей: " + service.getAllCars().size());
        System.out.println("Добавлено заявок: " + service.getAllRequests().size());

        RepairRequest first = service.getAllRequests().get(0);
        System.out.println("\nЖизненный цикл первой заявки:");
        try {
            for (RequestStatus status : List.of(RequestStatus.DIAGNOSTICS, RequestStatus.APPROVAL,
                    RequestStatus.REPAIR, RequestStatus.READY, RequestStatus.ISSUED)) {
                first.changeStatus(status);
                System.out.println(first);
            }
            first.changeStatus(RequestStatus.REPAIR);
        } catch (InvalidTransitionException exception) {
            System.out.println("Обработка ошибки перехода: " + exception.getMessage());
        }

        System.out.println("\nСтоимость второй заявки: " + service.getAllRequests().get(1).calculateCostKopecks() + " коп.");
        List<RepairRequest> requestsInProgress = service.getRequestsInProgress(today);
        System.out.println("\nЗаявки в работе на сегодня (" + requestsInProgress.size() + "):");
        requestsInProgress.forEach(System.out::println);

        String searchVin = service.getAllCars().get(9).getVin();
        System.out.println("Поиск автомобиля по VIN " + searchVin + ": " + service.findCarByVin(searchVin).orElse(null));
        System.out.println("Демонстрация завершена.");
    }
}
