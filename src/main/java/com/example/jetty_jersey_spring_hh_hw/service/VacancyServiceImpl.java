package com.example.jetty_jersey_spring_hh_hw.service;

import com.example.jetty_jersey_spring_hh_hw.dto.VacancyRequestDto;
import com.example.jetty_jersey_spring_hh_hw.dto.VacancyResponseDto;
import com.example.jetty_jersey_spring_hh_hw.model.Vacancy;
import com.example.jetty_jersey_spring_hh_hw.repository.VacancyRepository;
import lombok.RequiredArgsConstructor;

import com.example.jetty_jersey_spring_hh_hw.exception.VacancyNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VacancyServiceImpl implements VacancyService{
    private final VacancyRepository repository;

    @Override
    public List<VacancyResponseDto> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public VacancyResponseDto findById(Long id) {
        return repository.findById(id)
                .map(this::toResponseDto)
                .orElseThrow(() -> new VacancyNotFoundException(id));
    }

    @Override
    public VacancyResponseDto create(VacancyRequestDto vacancyRequestDto) {
        Vacancy vacancy = new Vacancy();
        vacancy.setCompany(vacancyRequestDto.company());
        vacancy.setTitle(vacancyRequestDto.title());
        vacancy.setSalary(vacancyRequestDto.salary());
        return toResponseDto(repository.save(vacancy));
    }

    @Override
    public void delete(Long id) {
        if(repository.findById(id).isEmpty()){
            throw new VacancyNotFoundException(id);
        }
        repository.deleteById(id);
    }
    private VacancyResponseDto toResponseDto(Vacancy vacancy){
        return new VacancyResponseDto(vacancy.getId(),
                vacancy.getTitle(),
                vacancy.getCompany(),
                vacancy.getSalary());
    }
}
