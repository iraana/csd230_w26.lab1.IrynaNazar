package csd230.lab1.controllers.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionAdvice{

    // =========================
    // BOOK
    // =========================
    @ExceptionHandler(BookNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleBookNotFound(BookNotFoundException ex) {
        return ex.getMessage();
    }

    // =========================
    // MAGAZINE
    // =========================
    @ExceptionHandler(MagazineNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleMagazineNotFound(MagazineNotFoundException ex) {
        return ex.getMessage();
    }

    // =========================
    // DISCMAG
    // =========================
    @ExceptionHandler(DiscMagNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleDiscMagNotFound(DiscMagNotFoundException ex) {
        return ex.getMessage();
    }

    // =========================
    // TICKET
    // =========================
    @ExceptionHandler(TicketNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleTicketNotFound(TicketNotFoundException ex) {
        return ex.getMessage();
    }

    // =========================
    // LAPTOP
    // =========================
    @ExceptionHandler(LaptopNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleLaptopNotFound(LaptopNotFoundException ex) {
        return ex.getMessage();
    }

    // =========================
    // PHONE
    // =========================
    @ExceptionHandler(PhoneNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handlePhoneNotFound(PhoneNotFoundException ex) {
        return ex.getMessage();
    }
}
