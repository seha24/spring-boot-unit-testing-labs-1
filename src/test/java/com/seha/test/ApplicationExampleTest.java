package com.seha.test;


import com.seha.component.MvcTestingExampleApplication;
import com.seha.component.models.CollegeStudent;
import com.seha.component.models.StudentGrades;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = MvcTestingExampleApplication.class)
public class ApplicationExampleTest {

    private static int count = 0;

    @Value("${info.app.name}")
    private String appInfo;

    @Value("${info.app.description}")
    private String appDescription;

    @Value("${info.app.version}")
    private String appVersion;

    @Value("${info.school.name}")
    private String schoolName;

    @Autowired
    CollegeStudent student;

    @Autowired
    StudentGrades studentGrades;


    @BeforeEach()
    public void beforeEach(){
        count++;

        System.out.println("testing: " + appInfo + " which is " + appDescription +
                ", version: " + appVersion + ". execution of test method " +count
        );

        student.setFirstname("Edward");
        student.setLastname("Teach");
        student.setEmailAddress("teach@seha.com");
        studentGrades.setMathGradeResults(Arrays.asList(17.5, 14.0, 12.75));
        student.setStudentGrades(studentGrades);

    }

    @DisplayName("Add grade results for student grades")
    @Test
    void addGradeResultForStudentGrades(){

        assertEquals(44.25, studentGrades.addGradeResultsForSingleClass(
           student.getStudentGrades().getMathGradeResults())
        );
    }

    @DisplayName("Add grade results for student grades not equal")
    @Test
    void addGradeResultForStudentGradeNotEqual(){
        /* assertNotEquals(44.25, studentGrades.addGradeResultsForSingleClass( student.getStudentGrades().getMathGradeResults()));*/

        assertNotEquals(0, studentGrades.addGradeResultsForSingleClass(
                student.getStudentGrades().getMathGradeResults())
        );
    }

    @DisplayName("Is grade greater")
    @Test
    void isGrateGreaterStudentGrades(){
        //assertTrue(studentGrades.isGradeGreater(15,18), "should be true");
        assertTrue(studentGrades.isGradeGreater(18,15), "should be true");
    }

    @DisplayName("Is grade greater false")
    @Test
    void isGrateGreaterStudentGradesAssertFalse(){
        //assertFalse(studentGrades.isGradeGreater(18,15), "should be false");
        assertFalse(studentGrades.isGradeGreater(15,18), "should be false");
    }

    @DisplayName("Check Null for student grade")
    @Test
    public void checkNullForStudentGrades(){

        assertNotNull(
                studentGrades.checkNull(student.getStudentGrades().getMathGradeResults()),
                "should not be null"
        );
    }




}
