package com.sms;


public class StudentService {
    private StudentDAO dao = new StudentDAO();
    public void addStudent(Student student) {
        if (dao.isIdExists(student.getId())) {
            System.out.println("Student ID already exists!");
            return;
        }
        dao.addStudent(student);
    }
    public void viewStudents() {
        dao.viewStudents();
    }
    public void searchStudent(int id) {
        dao.searchStudentById(id);
    }
    public void searchStudentByName(String name) {
        dao.searchStudentByName(name);
    }
    public void updateStudent(int id, String name, int age,
                              String gender, String branch,
                              int year, String phone,
                              String email, double cgpa) {

        dao.updateStudent(id, name, age, gender,
                branch, year, phone,
                email, cgpa);
    }
    public void deleteStudent(int id) {
        dao.deleteStudent(id);
    }
    public boolean isIdExists(int id) {
        return dao.isIdExists(id);
    }
    public void sortByName() {
        dao.sortByName();
    }
    public void sortByCgpa() {
        dao.sortByCgpa();
    }
    public void totalStudents() {
        dao.totalStudents();
    }
    public void displayTopper() {
        dao.displayTopper();
    }
}
