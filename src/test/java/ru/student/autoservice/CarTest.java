package ru.student.autoservice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarTest {
    private Client client() { return new Client(1, "Иван", "+70000000000"); }
    private Car car(String vin) { return new Car(vin, "Lada", "Granta", 2020, client()); }

    @Test void carsWithSameVinAreEqual() { assertEquals(car("XTA00000000000001"), car("XTA00000000000001")); }
    @Test void equalCarsHaveSameHashCode() { Car a=car("XTA00000000000001"); Car b=car("XTA00000000000001"); assertEquals(a.hashCode(), b.hashCode()); }
    @Test void carsWithDifferentVinAreNotEqual() { assertNotEquals(car("XTA00000000000001"), car("XTA00000000000002")); }
    @Test void vinIsNormalized() { assertEquals("XTA00000000000001", car("xta00000000000001").getVin()); }
    @Test void invalidVinThrowsException() { assertThrows(IllegalArgumentException.class, () -> car("123")); }
    @Test void invalidClientIdThrowsException() { assertThrows(IllegalArgumentException.class, () -> new Client(0, "Имя", "Телефон")); }
}
