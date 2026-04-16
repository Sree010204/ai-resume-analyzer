package com.example.backend.controller;

import com.example.backend.service.ResumeAnalyzerService;
import com.example.backend.util.PDFParserUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/auth/resume")
@CrossOrigin(origins = "http://localhost:3000")
public class ResumeController {

    @Autowired
    private ResumeAnalyzerService analyzerService;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadResume(
            @RequestParam("file") MultipartFile file,
            @RequestParam("role") String role,
            @RequestParam("experience") String experience,
            @RequestParam("jobDescription") String jobDescription
    ){

        try{

            String resumeText = PDFParserUtil.extractText(file.getInputStream());

            Map<String,Object> result = analyzerService.analyze(resumeText, jobDescription);

            return ResponseEntity.ok(result);

        }catch(Exception e){

            e.printStackTrace();
            return ResponseEntity.internalServerError().body(e.getMessage());

        }

    }
}