package com.unit1;

public class StudentGradeCalculator {

    public char calculateLetterGrade(int score) {
        if (score >= 90 && score <= 100) {
            return 'A';
        } else if (score >= 80 && score < 90) {
            return 'B';
        } else if (score >= 70 && score < 80) {
            return 'C';
        } else if (score >= 60 && score < 70) {
            return 'D';
        } else if (score >= 0 && score < 60) {
            return 'F';
        } else {
            throw new IllegalArgumentException("Score must be between 0 and 100");
        }
    }

    public static void main(String[] args) {
        StudentGradeCalculator calc = new StudentGradeCalculator();
        System.out.println("Score 88 = Grade " + calc.calculateLetterGrade(88));
    }
}
