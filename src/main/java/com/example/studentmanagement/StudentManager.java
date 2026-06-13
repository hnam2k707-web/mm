package com.example.studentmanagement;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentManager {
    private final List<Student> students;

    public StudentManager() {
        this.students = new ArrayList<>();
    }

    public boolean addStudent(Student student) {
        if (findStudentById(student.getId()).isPresent()) {
            return false;
        }
        students.add(student);
        return true;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Optional<Student> findStudentById(String id) {
        return students.stream()
                .filter(student -> student.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    public boolean updateStudent(String id, String newName, int newAge, String newMajor) {
        Optional<Student> optional = findStudentById(id);
        if (optional.isEmpty()) {
            return false;
        }
        Student student = optional.get();
        student.setName(newName);
        student.setAge(newAge);
        student.setMajor(newMajor);
        return true;
    }

    public boolean removeStudent(String id) {
        return students.removeIf(student -> student.getId().equalsIgnoreCase(id));
    }
}
