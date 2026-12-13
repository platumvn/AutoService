package ru.student.autoservice;

/** Возникает при попытке выполнить недопустимый переход статуса заявки. */
public class InvalidTransitionException extends Exception {
    /** Создаёт исключение с описанием запрещённого перехода. */
    public InvalidTransitionException(String message) { super(message); }
}
