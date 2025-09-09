package org.example.parkinglot.exception;

public class InvalidEntryTicketException extends RuntimeException {

    public InvalidEntryTicketException(String message) {
        super(message);
    }
}
