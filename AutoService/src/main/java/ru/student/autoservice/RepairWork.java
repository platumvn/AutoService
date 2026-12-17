package ru.student.autoservice;

import java.util.Objects;

/** Описывает ремонтную работу. */
public final class RepairWork implements Work {
    private final String name;
    private final int priceKopecks;
    private final double standardHours;

    /** Создаёт ремонтную работу. */
    public RepairWork(String name, int priceKopecks, double standardHours) {
        Objects.requireNonNull(name, "Название не должно быть null");
        if (name.isBlank()) throw new IllegalArgumentException("Название не должно быть пустым");
        if (priceKopecks < 0) throw new IllegalArgumentException("Цена не может быть отрицательной");
        if (!Double.isFinite(standardHours) || standardHours < 0) throw new IllegalArgumentException("Нормо-часы должны быть неотрицательными");
        this.name = name.trim();
        this.priceKopecks = priceKopecks;
        this.standardHours = standardHours;
    }
    /** {@inheritDoc} */ public String getName() { return name; }
    /** {@inheritDoc} */ public int getPriceKopecks() { return priceKopecks; }
    /** {@inheritDoc} */ public double getStandardHours() { return standardHours; }
    /** {@inheritDoc} */ @Override public int calculateCostKopecks() { return priceKopecks; }
}
