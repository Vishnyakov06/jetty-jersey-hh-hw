package com.example.jetty_jersey_spring_hh_hw.repository;

import com.example.jetty_jersey_spring_hh_hw.model.Vacancy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VacancyRepository extends JpaRepository<Vacancy,Long> {
}
