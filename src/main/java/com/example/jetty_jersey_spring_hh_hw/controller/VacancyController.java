package com.example.jetty_jersey_spring_hh_hw.controller;

import com.example.jetty_jersey_spring_hh_hw.dto.VacancyRequestDto;
import com.example.jetty_jersey_spring_hh_hw.service.VacancyServiceImpl;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Path("/vacancies")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Component
@RequiredArgsConstructor
public class VacancyController {
    private final VacancyServiceImpl vacancyService;

    @GET
    public Response getAll(){
        return Response.ok(vacancyService.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id")Long  id){
        return Response.ok(vacancyService.findById(id)).build();
    }

    @POST
    public Response create(VacancyRequestDto vacancyRequestDto){
        return Response.status(201).entity(vacancyService.create(vacancyRequestDto)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id")Long  id){
        vacancyService.delete(id);
        return Response.noContent().build();
    }


}
