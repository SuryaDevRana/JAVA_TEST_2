package com.test2;

public class Student {

    String name;
    int marksObtained;

    static String collegeName = "LPU";
    static final int MAX_MARKS = 100;

    public Student(String name, int marksObtained) {
        this.name = name;
        this.marksObtained = marksObtained;
    }

    public void printPercentage() {
        double percentage = ((double) marksObtained / MAX_MARKS) * 100;
        System.out.printf("Percentage: %.2f%%\n", percentage);
    }
}
