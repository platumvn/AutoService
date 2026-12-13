package ru.student.autoservice;

/** Статусы заявки и правила переходов между ними. */
public enum RequestStatus {
    ACCEPTED, DIAGNOSTICS, APPROVAL, REPAIR, READY, ISSUED, CANCELLED;

    /** Проверяет, разрешён ли переход из текущего статуса в указанный. */
    public boolean canTransitionTo(RequestStatus next) {
        if (next == null) return false;
        return switch (this) {
            case ACCEPTED -> next == DIAGNOSTICS || next == CANCELLED;
            case DIAGNOSTICS -> next == APPROVAL || next == CANCELLED;
            case APPROVAL -> next == REPAIR || next == CANCELLED;
            case REPAIR -> next == READY || next == CANCELLED;
            case READY -> next == ISSUED;
            case ISSUED, CANCELLED -> false;
        };
    }
}
