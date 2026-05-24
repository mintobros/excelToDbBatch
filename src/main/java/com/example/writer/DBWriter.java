package com.example.writer;


import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.model.Employee;

import jakarta.persistence.EntityManagerFactory;

@Configuration
public class DBWriter {
    @Bean
    public JpaItemWriter<Employee> writer(EntityManagerFactory emf) {
        JpaItemWriter<Employee> writer = new JpaItemWriter<>();
        writer.setEntityManagerFactory(emf);
        return writer;
    }
}
