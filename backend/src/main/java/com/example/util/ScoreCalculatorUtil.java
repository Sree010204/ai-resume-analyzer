package com.example.backend.util;

import java.util.List;

public class ScoreCalculatorUtil {

    public static int calculateScore(List<String> resumeSkills, List<String> jdSkills){

        if(jdSkills.size() == 0){
            return 40;
        }

        int matched = 0;

        for(String skill : jdSkills){

            if(resumeSkills.contains(skill)){
                matched++;
            }

        }

        double skillScore = ((double) matched / jdSkills.size()) * 100;

        double extraSkillsBonus = resumeSkills.size() * 2;

        double finalScore = (skillScore * 0.7) + (extraSkillsBonus * 0.3);

        if(finalScore > 100){
            finalScore = 100;
        }

        return (int) finalScore;
    }
}