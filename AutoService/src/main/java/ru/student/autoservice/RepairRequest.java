package ru.student.autoservice;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/** Заявка на ремонт автомобиля. */
public final class RepairRequest {
    private final int id;
    private final Car car;
    private final LocalDate createdDate;
    private final LocalDate promisedDate;
    private final List<Work> works;
    private RequestStatus status;

    /** Создаёт заявку с копией списка работ. */
    public RepairRequest(int id, Car car, LocalDate createdDate, LocalDate promisedDate, List<Work> works) {
        if (id <= 0) throw new IllegalArgumentException("ID заявки должен быть положительным");
        this.id = id;
        this.car = Objects.requireNonNull(car, "Автомобиль не должен быть null");
        this.createdDate = Objects.requireNonNull(createdDate, "Дата создания не должна быть null");
        this.promisedDate = Objects.requireNonNull(promisedDate, "Обещанная дата не должна быть null");
        if (promisedDate.isBefore(createdDate)) throw new IllegalArgumentException("Обещанная дата не может быть раньше даты создания");
        Objects.requireNonNull(works, "Список работ не должен быть null");
        if (works.isEmpty() || works.stream().anyMatch(Objects::isNull)) throw new IllegalArgumentException("В заявке должна быть хотя бы одна работа");
        this.works = List.copyOf(works);
        this.status = RequestStatus.ACCEPTED;
    }

    /** Возвращает номер заявки. */ public int getId() { return id; }
    /** Возвращает автомобиль заявки. */ public Car getCar() { return car; }
    /** Возвращает дату создания заявки. */ public LocalDate getCreatedDate() { return createdDate; }
    /** Возвращает обещанную дату выдачи. */ public LocalDate getPromisedDate() { return promisedDate; }
    /** Возвращает неизменяемый список работ. */ public List<Work> getWorks() { return works; }
    /** Возвращает текущий статус заявки. */ public RequestStatus getStatus() { return status; }

    /** Меняет статус, если переход разрешён; иначе выбрасывает исключение. */
    public void changeStatus(RequestStatus newStatus) throws InvalidTransitionException {
        Objects.requireNonNull(newStatus, "Новый статус не должен быть null");
        if (!status.canTransitionTo(newStatus))
            throw new InvalidTransitionException("Недопустимый переход из " + status + " в " + newStatus);
        status = newStatus;
    }

    /** Вычисляет общую стоимость работ в копейках. */
    public int calculateCostKopecks() {
        return works.stream().mapToInt(Work::calculateCostKopecks).sum();
    }

    /** Проверяет, считается ли заявка находящейся в работе на указанную дату по текущему статусу. */
    public boolean isInProgressOn(LocalDate date) {
        Objects.requireNonNull(date, "Дата не должна быть null");
        return !date.isBefore(createdDate) && status != RequestStatus.ISSUED && status != RequestStatus.CANCELLED;
    }

    /** Возвращает краткое описание заявки. */
    @Override public String toString() { return "Заявка №" + id + ", " + car + ", статус: " + status; }
}
