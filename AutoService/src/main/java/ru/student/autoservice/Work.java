package ru.student.autoservice;

/** Описывает работу, выполняемую автосервисом. */
public interface Work {
    /** Возвращает название работы. */
    String getName();
    /** Возвращает стоимость работы в целых копейках. */
    int getPriceKopecks();
    /** Возвращает нормативную трудоёмкость в часах. */
    double getStandardHours();
    /** Возвращает стоимость работы; метод реализуется конкретным видом работы. */
    default int calculateCostKopecks() { return getPriceKopecks(); }
}
