package csd230.lab1.controllers.exceptions;

public class DiscMagNotFoundException extends RuntimeException {

    public DiscMagNotFoundException(Long id) {
        super("Disc Magazine not found with id: " + id);
    }
}
