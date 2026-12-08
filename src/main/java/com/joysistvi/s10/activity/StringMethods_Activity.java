package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        String sentence = "Katelynn enjoys learning computer programming.";
        System.out.println("contains(): " + sentence.contains("programming"));

        String fileName = "EngineeringProject.java";
        System.out.println("endsWith(): " + fileName.endsWith(".java"));

        String subject = "Calculus is an interesting subject.";
        System.out.println("startsWith(): " + subject.startsWith("Calculus"));

        String course = "Physics and Engineering Drawing";
        System.out.println("indexOf(): " + course.indexOf("Engineering"));

        String studentName = "   Katelynn Dizon   ";
        System.out.println("trim(): [" + studentName.trim() + "]");

        String message = "I love studying Math.";
        System.out.println("replace(): " + message.replace("Math", "Java"));

        String school = "STEM";
        char[] letters = school.toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(letters));

        int totalStudents = 35;
        String studentCount = String.valueOf(totalStudents);
        System.out.println("String.valueOf(): " + studentCount);

    }
}
