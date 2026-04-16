package com.example.backend.service;

import com.example.backend.util.SkillExtractorUtil;
import com.example.backend.util.ScoreCalculatorUtil;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ResumeAnalyzerService {

    public Map<String,Object> analyze(String resumeText,String jobDescription){

        resumeText = resumeText.toLowerCase();
        jobDescription = jobDescription.toLowerCase();

        List<String> resumeSkills = SkillExtractorUtil.extractSkills(resumeText);
        List<String> jdSkills = SkillExtractorUtil.extractSkills(jobDescription);

        int skillScore = ScoreCalculatorUtil.calculateScore(resumeSkills,jdSkills);

        int structureScore = 0;

        if(resumeText.contains("education")) structureScore += 25;
        if(resumeText.contains("skills")) structureScore += 25;
        if(resumeText.contains("project")) structureScore += 25;
        if(resumeText.contains("experience")) structureScore += 25;

        int keywordScore = Math.min(resumeSkills.size() * 5, 100);

        int atsScore = (skillScore * 40 + keywordScore * 30 + structureScore * 30) / 100;

        List<String> suggestions = new ArrayList<>();

        if(skillScore < 50){
            suggestions.add("Your resume does not match enough skills from the job description.");
        }

        if(structureScore < 100){
            suggestions.add("Your resume is missing important sections like education, skills, projects or experience.");
        }

        if(resumeSkills.size() < 6){
            suggestions.add("Add more relevant technical skills.");
        }

        if(!resumeText.contains("achieved")){
            suggestions.add("Add quantified achievements (example: improved performance by 30%).");
        }

        Map<String,Object> result = new HashMap<>();

        result.put("atsScore",atsScore);
        result.put("skillsFound",resumeSkills);
        result.put("suggestions",suggestions);

        return result;

    }
}