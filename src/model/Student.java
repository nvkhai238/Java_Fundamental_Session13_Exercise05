package model;

public class Student {
    // Thuoc tinh
    private int id;
    private String name;
    private double gpa;

    // Constructor ko tham so
    public Student() {
    }

    // Constructor co tham so
    public Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    // Getter va Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // Phuong thuc phan loai GPA
    public String getRank() {
        if (gpa >= 8.5) {
            return "Xuat sac";
        } else if (gpa >= 7.0) {
            return "Gioi";
        } else if (gpa >= 5.5) {
            return "Kha";
        } else {
            return "Trung binh / Yeu";
        }
    }

    // Ghi de toString de in thong tin
    @Override
    public String toString() {
        return String.format("ID: %d | Ten: %-20s | GPA: %.2f | Xep loai: %s", id, name, gpa, getRank());
    }
}