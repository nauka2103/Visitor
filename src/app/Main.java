package app;

import model.*;
import visitor.*;

import java.util.List;
import java.util.function.Consumer;


public class Main {

    public static void main(String[] args) {
        School school = initializeSchool();

        Consumer<String> console = System.out::println;

        ReportVisitor reportVisitor = new ReportVisitor(console);
        TuitionCalculatorVisitor calculatorVisitor = new TuitionCalculatorVisitor();

        System.out.println("=== SCHOOL REPORT ===");
        school.acceptAll(reportVisitor);

        System.out.println("\n=== FINANCIAL SUMMARY ===");
        school.acceptAll(calculatorVisitor);
        console.accept("Total Balance: " + calculatorVisitor.getTotalBalance());
    }

    /**
     * Initializes sample school data without hardcoding in logic.
     */
    private static School initializeSchool() {
        Student s1 = new Student();
        s1.setId("S001");
        s1.setFullName("Nauka Naukauly");
        s1.setGradeLevel(10);
        s1.setTuitionFee(1200.0);

        Student s2 = new Student();
        s2.setId("S002");
        s2.setFullName("Yerkin Asylzhan");
        s2.setGradeLevel(11);
        s2.setTuitionFee(1300.0);

        Teacher t1 = new Teacher();
        t1.setId("T01");
        t1.setFullName("Dr. Zhandos Boranbay ");
        t1.setSubject("Mathematics");
        t1.setSalary(3500.0);

        Teacher t2 = new Teacher();
        t2.setId("T02");
        t2.setFullName("Mr. John Sina");
        t2.setSubject("History");
        t2.setSalary(3000.0);

        Course c1 = new Course("MATH-10", "Algebra II", t1.getId());
        c1.setStudentIds(List.of(s1.getId(), s2.getId()));

        Course c2 = new Course("HIST-11", "World History", t2.getId());
        c2.setStudentIds(List.of(s2.getId()));

        School school = new School();
        school.addStudent(s1);
        school.addStudent(s2);
        school.addTeacher(t1);
        school.addTeacher(t2);
        school.addCourse(c1);
        school.addCourse(c2);

        return school;
    }
}
