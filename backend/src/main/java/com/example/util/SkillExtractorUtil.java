package com.example.backend.util;

import java.util.*;

public class SkillExtractorUtil {

    private static final List<String> SKILLS = Arrays.asList(

    "java","spring","spring boot","hibernate",
    "react","angular","vue",
    "javascript","typescript","html","css",

    "docker","kubernetes","aws","azure","gcp",

    "mysql","postgresql","mongodb","redis",

    "microservices","rest","rest api","graphql",

    "git","github","gitlab",

    "jenkins","ci","ci/cd","devops",

    "kafka","rabbitmq",

    "linux","unix",

    "python","c++","c","go",

    "node","nodejs","express"

    );

    public static List<String> extractSkills(String text){

        List<String> found = new ArrayList<>();

        String lowerText = text.toLowerCase();

        for(String skill : SKILLS){

            if(lowerText.contains(skill)){
                found.add(skill);
            }

        }

        return found;

    }

}