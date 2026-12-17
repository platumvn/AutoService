package ru.student.autoservice;

import java.util.Objects;

/** Представляет клиента автосервиса. */
public final class Client {
    private final int id;
    private final String name;
    private final String phone;

    /** Создаёт клиента. */
    public Client(int id, String name, String phone) {
        if (id <= 0) throw new IllegalArgumentException("ID клиента должен быть положительным");
        this.id = id;
        this.name = requireText(name, "Имя клиента");
        this.phone = requireText(phone, "Телефон клиента");
    }

    private static String requireText(String value, String field) {
        Objects.requireNonNull(value, field + " не должен быть null");
        if (value.isBlank()) throw new IllegalArgumentException(field + " не должен быть пустым");
        return value.trim();
    }

    /** Возвращает идентификатор клиента. */
    public int getId() { return id; }
    /** Возвращает имя клиента. */
    public String getName() { return name; }
    /** Возвращает телефон клиента. */
    public String getPhone() { return phone; }
}
