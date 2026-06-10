package presentation;

import business.StudentManagement;
import model.Student;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManagement manager = new StudentManagement();
        Scanner sc = new Scanner(System.in);
        int choice;

        // Code mau nap san de test cho nhanh neu can, hoac nhap tu ban phim
        do {
            System.out.println("\n===== MENU QUAN LY SINH VIEN =====");
            System.out.println("1. Nhap danh sach sinh vien");
            System.out.println("2. In danh sach sinh vien");
            System.out.println("3. Tim kiem sinh vien theo ten");
            System.out.println("4. Phan loai sinh vien theo GPA");
            System.out.println("0. Thoat chuong trinh");
            System.out.print("Chon chuc nang (0-4): ");

            // Tranh loi khi nhap chu
            while (!sc.hasNextInt()) {
                System.out.print("Vui long nhap so: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // Xoa bo nho dem

            switch (choice) {
                case 1:
                    System.out.print("Nhap so luong sinh vien muon them: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < n; i++) {
                        System.out.println("\nNhap thong tin sinh vien thu " + (i + 1) + ":");
                        System.out.print("Ho va ten: ");
                        String name = sc.nextLine();
                        System.out.print("Diem GPA: ");
                        double gpa = sc.nextDouble();
                        sc.nextLine();

                        manager.addStudent(name, gpa);
                    }
                    System.out.println("-> Them thanh cong!");
                    break;

                case 2:
                    ArrayList<Student> list = manager.getAllStudents();
                    if (list.isEmpty()) {
                        System.out.println("Danh sach trong!");
                    } else {
                        System.out.println("\n--- DANH SACH SINH VIEN ---");
                        for (Student s : list) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Nhap ten sinh vien can tim: ");
                    String keyword = sc.nextLine();
                    ArrayList<Student> searchResult = manager.searchByName(keyword);

                    if (searchResult.isEmpty()) {
                        System.out.println("-> Khong tim thay sinh vien nao co ten: " + keyword);
                    } else {
                        System.out.println("\n--- KET QUA TIM KIEM ---");
                        for (Student s : searchResult) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 4:
                    ArrayList<Student> allStus = manager.getAllStudents();
                    if (allStus.isEmpty()) {
                        System.out.println("Danh sach trong, khong the phan loai!");
                    } else {
                        System.out.println("\n--- PHAN LOAI SINH VIEN THEO GPA ---");
                        for (Student s : allStus) {
                            System.out.printf("Ten: %-20s | GPA: %.2f -> Xep loai: %s\n",
                                    s.getName(), s.getGpa(), s.getRank());
                        }
                    }
                    break;

                case 0:
                    System.out.println("Tam biet!");
                    break;

                default:
                    System.out.println("Chuc nang khong hop le, vui long chon lai!");
            }
        } while (choice != 0);

        sc.close();
    }
}