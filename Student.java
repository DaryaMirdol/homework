package homework;

import java.util.List;
import java.util.Objects;

public class Student {
    private String fullName;
    private String phone;
    private String group;
    private int course;
    private List<Integer> grades;

    public Student(String fullName, String phone, String group, int course, List<Integer> grades) {
        this.fullName = fullName;
        this.phone = phone;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getGroup() {
        return group;
    }

    public int getCourse() {
        return course;
    }

    public List<Integer> getGrades() {
        return grades;
    }

    public double getAverageGrade() {
        if (grades == null || grades.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }

    public void nextCourse() {
        if (getAverageGrade() >= 3) {
            course++;
        }
    }

    @Override
    public String toString() {
        return "ФИО: " + fullName +
                ", телефон: " + phone +
                ", группа: " + group +
                ", курс: " + course +
                ", средний балл: " + String.format("%.2f", getAverageGrade());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return course == student.course &&
                Objects.equals(fullName, student.fullName) &&
                Objects.equals(phone, student.phone) &&
                Objects.equals(group, student.group) &&
                Objects.equals(grades, student.grades);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, phone, group, course, grades);
    }
}