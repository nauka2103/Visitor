package visitor;

import model.Student;
import model.Teacher;
import model.Course;

public interface SchoolVisitor {
    void visitStudent(Student student);
    void visitTeacher(Teacher teacher);
    void visitCourse(Course course);
}
