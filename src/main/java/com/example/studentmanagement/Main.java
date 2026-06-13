package com.example.studentmanagement;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Chọn chức năng: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> listStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> removeStudent();
                case 0 -> {
                    System.out.println("Thoát chương trình.");
                    running = false;
                }
                default -> System.out.println("Vui lòng chọn số từ 0 đến 5.");
            }
            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println("========= QUẢN LÝ SINH VIÊN =========");
        System.out.println("1. Thêm sinh viên");
        System.out.println("2. Hiển thị danh sách sinh viên");
        System.out.println("3. Tìm kiếm sinh viên theo MSSV");
        System.out.println("4. Cập nhật sinh viên");
        System.out.println("5. Xóa sinh viên");
        System.out.println("0. Thoát");
    }

    private static void addStudent() {
        System.out.println("--- Thêm sinh viên ---");
        String id = readString("MSSV: ");
        String name = readString("Họ tên: ");
        int age = readInt("Tuổi: ");
        String major = readString("Ngành: ");

        Student student = new Student(id, name, age, major);
        if (manager.addStudent(student)) {
            System.out.println("Đã thêm thành công.");
        } else {
            System.out.println("MSSV đã tồn tại. Không thể thêm.");
        }
    }

    private static void listStudents() {
        System.out.println("--- Danh sách sinh viên ---");
        if (manager.getAllStudents().isEmpty()) {
            System.out.println("Chưa có sinh viên nào.");
            return;
        }
        manager.getAllStudents().forEach(System.out::println);
    }

    private static void searchStudent() {
        System.out.println("--- Tìm sinh viên ---");
        String id = readString("Nhập MSSV: ");
        manager.findStudentById(id).ifPresentOrElse(
                student -> System.out.println("Tìm thấy: " + student),
                () -> System.out.println("Không tìm thấy sinh viên."));
    }

    private static void updateStudent() {
        System.out.println("--- Cập nhật sinh viên ---");
        String id = readString("Nhập MSSV cần sửa: ");
        if (manager.findStudentById(id).isEmpty()) {
            System.out.println("Không tìm thấy MSSV.");
            return;
        }
        String name = readString("Họ tên mới: ");
        int age = readInt("Tuổi mới: ");
        String major = readString("Ngành mới: ");
        if (manager.updateStudent(id, name, age, major)) {
            System.out.println("Cập nhật thành công.");
        } else {
            System.out.println("Cập nhật thất bại.");
        }
    }

    private static void removeStudent() {
        System.out.println("--- Xóa sinh viên ---");
        String id = readString("Nhập MSSV cần xóa: ");
        if (manager.removeStudent(id)) {
            System.out.println("Xóa thành công.");
        } else {
            System.out.println("Không tìm thấy MSSV.");
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Giá trị không hợp lệ. Vui lòng nhập số nguyên.");
            }
        }
    }
}
