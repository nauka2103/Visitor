package model;

import visitor.SchoolVisitor;

public class Student implements SchoolElement {
    private String id;
    private String fullName;
    private int gradeLevel;
    private double tuitionFee;

    public Student() {}

    public Student(String id, String fullName, int gradeLevel, double tuitionFee) {
        this.id = id;
        this.fullName = fullName;
        this.gradeLevel = gradeLevel;
        this.tuitionFee = tuitionFee;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public int getGradeLevel() { return gradeLevel; }
    public void setGradeLevel(int gradeLevel) { this.gradeLevel = gradeLevel; }

    public double getTuitionFee() { return tuitionFee; }
    public void setTuitionFee(double tuitionFee) { this.tuitionFee = tuitionFee; }

    @Override
    public void accept(SchoolVisitor visitor) {
        visitor.visitStudent(this);
    }
}
