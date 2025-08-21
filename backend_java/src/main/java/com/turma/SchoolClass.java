package com.turma;

import java.util.List;
import java.util.ArrayList;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SchoolClass {
    private List<Student> students;
    private List<Double> averageGrades;
    private List<String> studentsAboveAverage;
    private List<String> specialsStudents;

    public SchoolClass() {
        this.students = new ArrayList<>();
        this.averageGrades = new ArrayList<>();
        this.studentsAboveAverage = new ArrayList<>();
        this.specialsStudents = new ArrayList<>();
    }

    // Calculate the average grade of the class (DTO?)
    public double[] calculateClassAverage() {
        double[] sum = new double[5];
        for (Student student: students) {
            double[] grades = student.getGrades();
            for (int i = 0; i < grades.length; i++) {
                sum[i] += grades[i];
            }
        }
        double[] average = new double[5];
        for (int i = 0; i < sum.length; i++) {
            average[i] = sum[i] / students.size();
        }
        return average;
    }


    public void isSpecialStudent () {
        for (Student student: students) {
            if (student.isSpecial()) {
                specialsStudents.add(student.getName());
            }
        }
    }

    public void isAboveAverage() {
        double[] average = calculateClassAverage();
        double sum = 0;
        for (double avg: average) {
            sum += avg;
        }

        sum = sum / average.length;
        for (Student student: students) {
            double averageGrade = student.calculateAverageGrade();
            if (averageGrade > sum) {
                studentsAboveAverage.add(student.getName());
            }
        }
    }
}