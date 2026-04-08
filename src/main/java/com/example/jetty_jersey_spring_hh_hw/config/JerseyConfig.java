package com.example.jetty_jersey_spring_hh_hw.config;

import com.example.jetty_jersey_spring_hh_hw.controller.VacancyController;
import com.example.jetty_jersey_spring_hh_hw.exception.VacancyNotFoundExceptionMapper;
import com.example.jetty_jersey_spring_hh_hw.filter.LoggingFilter;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JerseyConfig extends ResourceConfig {
   public JerseyConfig(){
       register(LoggingFilter.class);
       register(VacancyController.class);
       register(VacancyNotFoundExceptionMapper.class);
   }
}
