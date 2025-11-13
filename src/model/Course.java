package model;

import visitor.SchoolVisitor;

import java.util.ArrayList;
import java.util.List;

public class Course implements SchoolElement {
    private String code;
    private String title;
    private String teacherId;
    private List<String> studentIds = new ArrayList<>();

    public Course() {}

    public Course(String code, String title, String teacherId) {
        this.code = code;
        this.title = title;
        this.teacherId = teacherId;
    }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getTeacherId() { return teacherId; }
    public void setTeacherId(String teacherId) { this.teacherId = teacherId; }

    public List<String> getStudentIds() { return studentIds; }
    public void setStudentIds(List<String> studentIds) { this.studentIds = studentIds; }

    @Override
    public void accept(SchoolVisitor visitor) {
        visitor.visitCourse(this);
    }
}
