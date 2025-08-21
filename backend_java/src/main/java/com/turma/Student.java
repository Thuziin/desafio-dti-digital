package com.turma;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Student {
   private String name;
   private double[] grades = new double[5];
   private double frequency;
   private double averageGrade;
   private boolean isSpecial;

    public Student(String name, double[] grades, double frequency) {
        this.name = name;
        this.grades = grades;
        this.frequency = frequency;
        this.isSpecial = isFrequent(frequency);
    }

    private boolean isFrequent(double frequency) {
        return frequency < 75;
    }

    public double calculateAverageGrade() {
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }

}
