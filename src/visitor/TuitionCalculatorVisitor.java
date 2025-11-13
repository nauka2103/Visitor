package visitor;

import model.*;

import java.util.HashMap;
import java.util.Map;


public class TuitionCalculatorVisitor implements SchoolVisitor {

    private final Map<String, Double> financialRecords = new HashMap<>();

    @Override
    public void visitStudent(Student student) {
        financialRecords.put(student.getId(), student.getTuitionFee());
    }

    @Override
    public void visitTeacher(Teacher teacher) {
        financialRecords.put(teacher.getId(), -teacher.getSalary());
    }

    @Override
    public void visitCourse(Course course) {
        // Placeholder for potential future logic (like course cost)
        financialRecords.put(course.getCode(), (double) course.getStudentIds().size());
    }

    public double getTotalBalance() {
        return financialRecords.values().stream().mapToDouble(Double::doubleValue).sum();
    }

    public Map<String, Double> getRecords() {
        return Map.copyOf(financialRecords);
    }
}
