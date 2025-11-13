package model;

import visitor.SchoolVisitor;

import java.util.ArrayList;
import java.util.List;

public class School {
    private final List<Student> students = new ArrayList<>();
    private final List<Teacher> teachers = new ArrayList<>();
    private final List<Course> courses = new ArrayList<>();

    public void addStudent(Student student) {
        if (student != null) students.add(student);
    }

    public void addTeacher(Teacher teacher) {
        if (teacher != null) teachers.add(teacher);
    }

    public void addCourse(Course course) {
        if (course != null) courses.add(course);
    }

    public List<Student> getStudents() { return students; }
    public List<Teacher> getTeachers() { return teachers; }
    public List<Course> getCourses() { return courses; }

    public void acceptAll(SchoolVisitor visitor) {
        teachers.forEach(t -> t.accept(visitor));
        students.forEach(s -> s.accept(visitor));
        courses.forEach(c -> c.accept(visitor));
    }
}
