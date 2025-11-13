package visitor;

import model.*;
import java.util.function.Consumer;


public class ReportVisitor implements SchoolVisitor {

    private final Consumer<String> output;

    public ReportVisitor(Consumer<String> output) {
        this.output = output;
    }

    @Override
    public void visitStudent(Student student) {
        output.accept("Student: " + student.getFullName()
                + ", ID: " + student.getId()
                + ", Grade: " + student.getGradeLevel()
                + ", Tuition: " + student.getTuitionFee());
    }

    @Override
    public void visitTeacher(Teacher teacher) {
        output.accept("Teacher: " + teacher.getFullName()
                + ", Subject: " + teacher.getSubject()
                + ", Salary: " + teacher.getSalary());
    }

    @Override
    public void visitCourse(Course course) {
        output.accept("Course: " + course.getTitle()
                + ", Code: " + course.getCode()
                + ", TeacherID: " + course.getTeacherId()
                + ", Students: " + course.getStudentIds().size());
    }
}
