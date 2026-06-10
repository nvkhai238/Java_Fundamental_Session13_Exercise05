package business;

import model.Student;
import java.util.ArrayList;

public class StudentManagement {
    private ArrayList<Student> listStudent;
    private int autoId; // Bien de tu dong tang ID

    public StudentManagement() {
        listStudent = new ArrayList<>();
        autoId = 1; // Id bat dau tu 1
    }

    // Chuc nang 1: Them sinh vien
    public void addStudent(String name, double gpa) {
        Student s = new Student(autoId++, name, gpa);
        listStudent.add(s);
    }

    // Lay toan bo danh sach sinh vien
    public ArrayList<Student> getAllStudents() {
        return listStudent;
    }

    // Chuc nang 3: Tim kiem theo ten (khong phan biet hoa thuong)
    public ArrayList<Student> searchByName(String keyword) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : listStudent) {
            if (s.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }
}