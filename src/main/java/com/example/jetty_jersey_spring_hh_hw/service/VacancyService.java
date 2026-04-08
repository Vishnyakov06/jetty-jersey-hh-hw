package com.example.jetty_jersey_spring_hh_hw.service;

import com.example.jetty_jersey_spring_hh_hw.dto.VacancyRequestDto;
import com.example.jetty_jersey_spring_hh_hw.dto.VacancyResponseDto;

import java.util.List;

public interface VacancyService {
    List<VacancyResponseDto> findAll();
    VacancyResponseDto findById(Long id);
    VacancyResponseDto create(VacancyRequestDto vacancyRequestDto);
    void delete(Long id);
}
