package com.example.service;

import java.io.File;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FileUploadService {

    private final JobLauncher jobLauncher;
    private final Job importCsvJob;

    public String handleCsvUpload(MultipartFile file) throws Exception {
        // 1. Save the file to a temp location
        String tempDir = System.getProperty("java.io.tmpdir");
        String filePath = tempDir + File.separator + file.getOriginalFilename();
        File savedFile = new File(filePath);
        file.transferTo(savedFile);

        // 2. Pass path as job parameter
        JobParameters jobParameters = new JobParametersBuilder()
                .addString("filePath", savedFile.getAbsolutePath())
                .addLong("timestamp", System.currentTimeMillis())
                .toJobParameters();

        // 3. Launch the job
        jobLauncher.run(importCsvJob, jobParameters);

        return "✅ CSV Job Started with uploaded file!";
    }
}
