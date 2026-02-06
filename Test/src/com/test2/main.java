package com.test2;

public class main {

    public static void main(String[] args) {

        Student s1 = new Student("Rahul", 87);
        Student s2 = new Student("Ananya", 92);

        System.out.println("Name: " + s1.name);
        System.out.println("College: " + Student.collegeName);
        System.out.println("Marks Obtained: " + s1.marksObtained);
        s1.printPercentage();

        System.out.println();

        System.out.println("Name: " + s2.name);
        System.out.println("College: " + Student.collegeName);
        System.out.println("Marks Obtained: " + s2.marksObtained);
        s2.printPercentage();
    }
}