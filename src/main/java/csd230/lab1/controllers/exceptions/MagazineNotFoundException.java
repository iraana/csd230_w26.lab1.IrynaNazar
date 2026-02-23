package csd230.lab1.controllers.exceptions;

public class MagazineNotFoundException extends RuntimeException {

    public MagazineNotFoundException(Long id) {
        super("Magazine not found with id: " + id);
    }
}
