package com.resumeanalyzer.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;
import java.util.stream.Collectors;

@Service
public class ResumeAnalyzerService {

    @Value("${openai.api.key}")
    private String openaiApiKey;

    public String extractTextFromPdf(MultipartFile file) throws IOException {
        try (PDDocument document = PDDocument.load(file.getInputStream())) {
            PDFTextStripper pdfStripper = new PDFTextStripper();
            return pdfStripper.getText(document);
        }
    }

    public Map<String, Object> scoreResume(String resumeText, String jobDescription) {
        // Simple keyword-based analysis
        Set<String> jdKeywords = Arrays.stream(jobDescription.toLowerCase().split("\\W+")).collect(Collectors.toSet());
        Set<String> resumeWords = Arrays.stream(resumeText.toLowerCase().split("\\W+")).collect(Collectors.toSet());
        Set<String> missingKeywords = new HashSet<>(jdKeywords);
        missingKeywords.removeAll(resumeWords);

        int totalKeywords = jdKeywords.size();
        int matched = totalKeywords - missingKeywords.size();
        int score = totalKeywords == 0 ? 0 : (int) (((double) matched / totalKeywords) * 100);

        Map<String, Object> result = new HashMap<>();
        result.put("score", score);
        result.put("missingKeywords", missingKeywords);
        result.put("suggestions", missingKeywords.isEmpty() ? "Your resume matches the job description well!" :
                "Consider adding these keywords: " + String.join(", ", missingKeywords));
        return result;
    }

    public String generateNewResume(String resumeText, String jobDescription) {
        // Simple approach: append missing keywords to the end of the resume
        Set<String> jdKeywords = Arrays.stream(jobDescription.toLowerCase().split("\\W+")).collect(Collectors.toSet());
        Set<String> resumeWords = Arrays.stream(resumeText.toLowerCase().split("\\W+")).collect(Collectors.toSet());
        Set<String> missingKeywords = new HashSet<>(jdKeywords);
        missingKeywords.removeAll(resumeWords);
        StringBuilder newResume = new StringBuilder(resumeText.trim());
        if (!missingKeywords.isEmpty()) {
            newResume.append("\n\n---\nKeywords relevant to the job description: ");
            newResume.append(String.join(", ", missingKeywords));
        }
        return newResume.toString();
    }
}
