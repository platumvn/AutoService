package ru.student.autoservice;

import java.util.Objects;

/** Описывает диагностическую работу. */
public final class DiagnosticWork implements Work {
    private final String name;
    private final int priceKopecks;
    private final double standardHours;

    /** Создаёт диагностическую работу. */
    public DiagnosticWork(String name, int priceKopecks, double standardHours) {
        this.name = requireName(name);
        if (priceKopecks < 0) throw new IllegalArgumentException("Цена не может быть отрицательной");
        if (!Double.isFinite(standardHours) || standardHours < 0) throw new IllegalArgumentException("Нормо-часы должны быть неотрицательными");
        this.priceKopecks = priceKopecks;
        this.standardHours = standardHours;
    }
    private static String requireName(String value) {
        Objects.requireNonNull(value, "Название не должно быть null");
        if (value.isBlank()) throw new IllegalArgumentException("Название не должно быть пустым");
        return value.trim();
    }
    /** {@inheritDoc} */ public String getName() { return name; }
    /** {@inheritDoc} */ public int getPriceKopecks() { return priceKopecks; }
    /** {@inheritDoc} */ public double getStandardHours() { return standardHours; }
    /** {@inheritDoc} */ @Override public int calculateCostKopecks() { return priceKopecks; }
}
