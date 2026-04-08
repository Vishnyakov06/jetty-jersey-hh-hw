package com.example.jetty_jersey_spring_hh_hw.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.Map;

@Provider
public class VacancyNotFoundExceptionMapper implements ExceptionMapper<VacancyNotFoundException> {
    @Override
    public Response toResponse(VacancyNotFoundException exception) {
        return Response.status(404)
                .entity(Map.of("error", exception.getMessage()))
                .build();
    }
}
