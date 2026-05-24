package com.example.reader;


import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

import com.example.model.Employee;


@Configuration
public class CsvReaderConfig {

	@Bean
	@StepScope
	public FlatFileItemReader<Employee> csvReader(@Value("#{jobParameters['filePath']}") String path) {
	    return new FlatFileItemReaderBuilder<Employee>()
	            .name("productCsvReader")
	            .resource(new FileSystemResource(path))
	            .linesToSkip(1)
	            .delimited()
	            .names("employeeId", "empName", "packet", "rate", "sales", "ta", "da", "tada", "salary", "day", "salaryperday", "profitnloss", "date" , "village", "post", "district", "state")
	            .fieldSetMapper(new BeanWrapperFieldSetMapper<>() {{
	                setTargetType(Employee.class);
	            }})
	            .build();
	}


}
