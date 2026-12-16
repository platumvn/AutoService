package ru.student.autoservice;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Управляет автомобилями и заявками автосервиса. */
public final class AutoService {
    private final List<Car> cars = new ArrayList<>();
    private final List<RepairRequest> requests = new ArrayList<>();

    /** Добавляет автомобиль; повторный VIN не допускается. */
    public void addCar(Car car) {
        Objects.requireNonNull(car, "Автомобиль не должен быть null");
        if (cars.contains(car)) throw new IllegalArgumentException("Автомобиль с таким VIN уже добавлен");
        cars.add(car);
    }

    /** Добавляет заявку на зарегистрированный автомобиль. */
    public void addRequest(RepairRequest request) {
        Objects.requireNonNull(request, "Заявка не должна быть null");
        if (!cars.contains(request.getCar())) throw new IllegalArgumentException("Автомобиль заявки не зарегистрирован в автосервисе");
        if (requests.stream().anyMatch(item -> item.getId() == request.getId()))
            throw new IllegalArgumentException("Заявка с таким номером уже существует");
        requests.add(request);
    }

    /** Ищет автомобиль по VIN без учёта регистра. */
    public Optional<Car> findCarByVin(String vin) {
        Objects.requireNonNull(vin, "VIN не должен быть null");
        String normalized = vin.trim();
        return cars.stream().filter(car -> car.getVin().equalsIgnoreCase(normalized)).findFirst();
    }

    /** Возвращает копию списка заявок, находящихся в работе на указанную дату. */
    public List<RepairRequest> getRequestsInProgress(LocalDate date) {
        Objects.requireNonNull(date, "Дата не должна быть null");
        return requests.stream().filter(request -> request.isInProgressOn(date)).toList();
    }

    /** Возвращает неизменяемый снимок всех заявок. */
    public List<RepairRequest> getAllRequests() { return List.copyOf(requests); }
    /** Возвращает неизменяемый снимок всех автомобилей. */
    public List<Car> getAllCars() { return List.copyOf(cars); }
}
