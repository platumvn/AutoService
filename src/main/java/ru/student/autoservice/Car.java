package ru.student.autoservice;

import java.util.Objects;

/** Представляет автомобиль клиента; VIN является ключом равенства. */
public final class Car {
    private final String vin;
    private final String brand;
    private final String model;
    private final int year;
    private final Client owner;

    /** Создаёт автомобиль с уникальным VIN. */
    public Car(String vin, String brand, String model, int year, Client owner) {
        Objects.requireNonNull(vin, "VIN не должен быть null");
        String normalizedVin = vin.trim().toUpperCase();
        if (normalizedVin.length() != 17 || normalizedVin.contains("I") || normalizedVin.contains("O") || normalizedVin.contains("Q"))
            throw new IllegalArgumentException("VIN должен содержать 17 допустимых символов");
        this.vin = normalizedVin;
        this.brand = requireText(brand, "Марка");
        this.model = requireText(model, "Модель");
        if (year < 1886 || year > 2100) throw new IllegalArgumentException("Некорректный год выпуска");
        this.year = year;
        this.owner = Objects.requireNonNull(owner, "Владелец не должен быть null");
    }

    private static String requireText(String value, String field) {
        Objects.requireNonNull(value, field + " не должен быть null");
        if (value.isBlank()) throw new IllegalArgumentException(field + " не должен быть пустым");
        return value.trim();
    }

    /** Возвращает VIN автомобиля. */
    public String getVin() { return vin; }
    /** Возвращает марку автомобиля. */
    public String getBrand() { return brand; }
    /** Возвращает модель автомобиля. */
    public String getModel() { return model; }
    /** Возвращает год выпуска автомобиля. */
    public int getYear() { return year; }
    /** Возвращает владельца автомобиля. */
    public Client getOwner() { return owner; }

    /** Сравнивает автомобили по VIN без учёта регистра. */
    @Override public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Car car)) return false;
        return vin.equals(car.vin);
    }

    /** Возвращает хеш-код, вычисленный по VIN. */
    @Override public int hashCode() { return vin.hashCode(); }

    /** Возвращает краткое описание автомобиля. */
    @Override public String toString() { return brand + " " + model + " (" + vin + ")"; }
}
