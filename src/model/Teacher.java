package model;

import visitor.SchoolVisitor;

public class Teacher implements SchoolElement {
    private String id;
    private String fullName;
    private String subject;
    private double salary;

    public Teacher() {}

    public Teacher(String id, String fullName, String subject, double salary) {
        this.id = id;
        this.fullName = fullName;
        this.subject = subject;
        this.salary = salary;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public void accept(SchoolVisitor visitor) {
        visitor.visitTeacher(this);
    }
}
