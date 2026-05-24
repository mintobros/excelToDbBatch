package com.example.model;

import java.sql.Date;


import java.time.LocalDate;



import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvDate;

import org.apache.poi.ss.formula.functions.DateFunc;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name= "employee_id")
    private Long employeeId;
    
    @Column(name = "emp_name")
    private String empName;
    
    @Column(name = "packet")
    private double packet;
    
    @Column(name = "rate")
    private double rate;
    
    //private String category;
    @Column(name = "sales")
    private double sales;
    
    @Column(name = "ta")
    private double ta;
    
    @Column(name = "da")
    private double da;
    
    @Column(name = "ta+da")
    private double tada;
    
    @Column(name = "salary")
    private double salary;
    
    @Column(name = "day")
    private double day;
    
    @Column(name = "salary/day")
    private double salaryperday;
    
    @Column(name = "profit/loss")
    private double profitnloss;
    
    //@DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "date")
    private String date;
    
    
    @Column(name = "village")
    private String village;
    
    @Column(name = "post")
    private String post;
    
    @Column(name = "district")
    private String district;
    
    @Column(name = "state")
    private String state;
          


}
