package com.example.batch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import com.example.model.Employee;

@Configuration
public class BatchConfig {

    @Bean
    public Step csvStep(JobRepository jobRepository,
                        PlatformTransactionManager transactionManager,
                        ItemReader<Employee> reader,
                        ItemWriter<Employee> writer) {

        return new StepBuilder("csvStep", jobRepository)
                .<Employee, Employee>chunk(10, transactionManager)
                .reader(reader)
                .processor(new Processor())
                .writer(writer)
                .build();
    }

    @Bean
    public Job importCsvJob(JobRepository jobRepository, Step csvStep) {
        return new JobBuilder("importCsvJob", jobRepository)
                .start(csvStep)
                .build();
    }
    
    @Configuration
    public class TransactionManagerConfig {

        @Bean
        public PlatformTransactionManager transactionManager(javax.sql.DataSource dataSource) {
            return new org.springframework.jdbc.datasource.DataSourceTransactionManager(dataSource);
        }
    }

}
