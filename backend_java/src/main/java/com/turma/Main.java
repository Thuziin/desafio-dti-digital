package com.turma;
import com.turma.SchoolClass;
import com.turma.Student;

public class Main {
    public static void main(String[] args) {
        // Create students
        Student aluno1 = new Student("Joao", new double[]{5, 8, 6, 9, 10}, 80);
        Student aluno2 = new Student("Maria", new double[]{7, 8, 6, 9, 10}, 74.3);

        // Create class and add students
        SchoolClass turma = new SchoolClass();
        turma.getStudents().add(aluno1);
        turma.getStudents().add(aluno2);

        // Calculate and print class average
        double[] classAverage = turma.calculateClassAverage();
        System.out.print("Class average for each grade: ");
        for (double avg : classAverage) {
            System.out.printf("%.2f ", avg);
        }
        System.out.println();

        // Print each student's average
        for (Student aluno : turma.getStudents()) {
            double avg = aluno.calculateAverageGrade();
            System.out.printf("%s's average: %.2f\n", aluno.getName(), avg);
        }

        // Find and print special students
        turma.isSpecialStudent();
        System.out.println("Special students: " + turma.getSpecialsStudents());

        // Find and print students above average
        turma.isAboveAverage();
        System.out.println("Students above average: " + turma.getStudentsAboveAverage());
    }
}