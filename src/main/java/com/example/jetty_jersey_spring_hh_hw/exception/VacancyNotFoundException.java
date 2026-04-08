package com.example.jetty_jersey_spring_hh_hw.exception;

public class VacancyNotFoundException extends RuntimeException {
    public VacancyNotFoundException(Long id) {
        super("Vacancy not found with id: " + id);
    }
}
