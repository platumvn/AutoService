package ru.student.autoservice;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class RepairRequestTest {
    private RepairRequest request() {
        Client client = new Client(1, "Иван", "+70000000000");
        Car car = new Car("XTA00000000000001", "Lada", "Granta", 2020, client);
        return new RepairRequest(1, car, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 5),
                List.of(new DiagnosticWork("Диагностика", 10000, 1), new RepairWork("Ремонт", 25000, 2)));
    }
    @Test void initialStatusIsAccepted() { assertEquals(RequestStatus.ACCEPTED, request().getStatus()); }
    @Test void validLifecycleWorks() throws Exception {
        RepairRequest r=request();
        for (RequestStatus s : List.of(RequestStatus.DIAGNOSTICS, RequestStatus.APPROVAL, RequestStatus.REPAIR, RequestStatus.READY, RequestStatus.ISSUED)) r.changeStatus(s);
        assertEquals(RequestStatus.ISSUED, r.getStatus());
    }
    @Test void invalidTransitionThrowsException() { assertThrows(InvalidTransitionException.class, () -> request().changeStatus(RequestStatus.ISSUED)); }
    @Test void cancelledRequestCannotContinue() throws Exception {
        RepairRequest r=request(); r.changeStatus(RequestStatus.CANCELLED);
        assertThrows(InvalidTransitionException.class, () -> r.changeStatus(RequestStatus.DIAGNOSTICS));
    }
    @Test void requestCostIsSumOfWorks() { assertEquals(35000, request().calculateCostKopecks()); }
    @Test void worksListIsDefensiveCopy() {
        List<Work> works = new ArrayList<>(); works.add(new RepairWork("Ремонт", 100, 1));
        RepairRequest r = new RepairRequest(2, request().getCar(), LocalDate.now(), LocalDate.now(), works);
        works.clear(); assertEquals(1, r.getWorks().size());
        assertThrows(UnsupportedOperationException.class, () -> r.getWorks().clear());
    }
    @Test void promisedDateBeforeCreatedDateIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new RepairRequest(3, request().getCar(), LocalDate.of(2026,2,2), LocalDate.of(2026,2,1), List.of(new RepairWork("Работа", 1, 1))));
    }
    @Test void issuedRequestIsNotInProgress() throws Exception {
        RepairRequest r=request();
        for (RequestStatus s : List.of(RequestStatus.DIAGNOSTICS, RequestStatus.APPROVAL, RequestStatus.REPAIR, RequestStatus.READY, RequestStatus.ISSUED)) r.changeStatus(s);
        assertFalse(r.isInProgressOn(LocalDate.of(2026,1,3)));
    }
}
