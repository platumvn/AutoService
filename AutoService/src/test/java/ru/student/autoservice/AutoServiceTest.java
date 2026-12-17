package ru.student.autoservice;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AutoServiceTest {
    private Car car(String vin) { return new Car(vin, "Lada", "Granta", 2020, new Client(1, "Иван", "+70000000000")); }
    private RepairRequest request(int id, Car car) { return new RepairRequest(id, car, LocalDate.of(2026,1,1), LocalDate.of(2026,1,4), List.of(new RepairWork("Ремонт", 1000, 1))); }
    @Test void findsCarByVinIgnoringCase() { AutoService s=new AutoService(); Car c=car("XTA00000000000001"); s.addCar(c); assertTrue(s.findCarByVin("xta00000000000001").isPresent()); }
    @Test void unknownVinReturnsEmpty() { assertTrue(new AutoService().findCarByVin("XTA00000000000001").isEmpty()); }
    @Test void duplicateVinIsRejected() { AutoService s=new AutoService(); s.addCar(car("XTA00000000000001")); assertThrows(IllegalArgumentException.class, () -> s.addCar(car("XTA00000000000001"))); }
    @Test void requestForUnregisteredCarIsRejected() { AutoService s=new AutoService(); assertThrows(IllegalArgumentException.class, () -> s.addRequest(request(1, car("XTA00000000000001")))); }
    @Test void returnsRequestsInProgressOnDate() { AutoService s=new AutoService(); Car c=car("XTA00000000000001"); s.addCar(c); s.addRequest(request(1,c)); assertEquals(1,s.getRequestsInProgress(LocalDate.of(2026,1,2)).size()); }
    @Test void returnedRequestListCannotBeChanged() { AutoService s=new AutoService(); Car c=car("XTA00000000000001"); s.addCar(c); s.addRequest(request(1,c)); assertThrows(UnsupportedOperationException.class, () -> s.getAllRequests().clear()); }
}
