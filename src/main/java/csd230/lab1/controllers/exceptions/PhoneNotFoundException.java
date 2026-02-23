package csd230.lab1.controllers.exceptions;

public class PhoneNotFoundException extends RuntimeException {

    public PhoneNotFoundException(Long id) {
        super("Could not find phone with ID: " + id);
    }
}
