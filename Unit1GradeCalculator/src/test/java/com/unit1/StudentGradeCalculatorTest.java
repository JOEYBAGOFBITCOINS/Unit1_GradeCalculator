package com.unit1;

import static org.junit.Assert.*;
import org.junit.Test;

public class StudentGradeCalculatorTest {

    @Test
    public void testGradeA() {
        StudentGradeCalculator calc = new StudentGradeCalculator();
        assertEquals('A', calc.calculateLetterGrade(95));
    }

    @Test
    public void testGradeB() {
        StudentGradeCalculator calc = new StudentGradeCalculator();
        assertEquals('B', calc.calculateLetterGrade(85));
    }

    @Test
    public void testGradeF() {
        StudentGradeCalculator calc = new StudentGradeCalculator();
        assertEquals('F', calc.calculateLetterGrade(50));
    }
}
