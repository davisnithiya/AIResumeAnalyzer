// ...existing code...
package com.resumeanalyzer.controller;

import com.resumeanalyzer.service.ResumeAnalyzerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

import org.springframework.web.bind.annotation.RequestPart;

@RestController
@RequestMapping("/api")
public class ResumeAnalyzerController {

    @PostMapping("/generate-resume")
    public ResponseEntity<Map<String, Object>> generateResume(
            @RequestPart("resume") MultipartFile resume,
            @RequestPart("jobDescription") String jobDescription) {
        try {
            String resumeText = resumeAnalyzerService.extractTextFromPdf(resume);
            String newResume = resumeAnalyzerService.generateNewResume(resumeText, jobDescription);
            return ResponseEntity.ok(Map.of("newResume", newResume));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to generate new resume"));
        }
    }

    @Autowired
    private ResumeAnalyzerService resumeAnalyzerService;

    @PostMapping("/analyze")
    public ResponseEntity<Map<String, Object>> analyzeResume(
            @RequestPart("resume") MultipartFile resume,
            @RequestPart("jobDescription") String jobDescription) {
        try {
            String resumeText = resumeAnalyzerService.extractTextFromPdf(resume);
            Map<String, Object> result = resumeAnalyzerService.scoreResume(resumeText, jobDescription);
            return ResponseEntity.ok(result);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to analyze resume"));
        }
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadResume(@RequestParam("file") MultipartFile file) {
        try {
            String resumeText = resumeAnalyzerService.extractTextFromPdf(file);
            return ResponseEntity.ok(resumeText);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to extract text from PDF");
        }
    }

    @PostMapping("/score")
    public ResponseEntity<Map<String, Object>> scoreResume(
            @RequestParam("resumeText") String resumeText,
            @RequestParam("jobDescription") String jobDescription) {
        Map<String, Object> result = resumeAnalyzerService.scoreResume(resumeText, jobDescription);
        return ResponseEntity.ok(result);
    }
}
