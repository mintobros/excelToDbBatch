package com.example.batch;


import org.springframework.batch.item.ItemProcessor;

import com.example.model.Employee;

public class Processor implements ItemProcessor<Employee, Employee> {
    @Override
    public Employee process(Employee item) {
        return item; // Can add validation or transformation here
    }
}
