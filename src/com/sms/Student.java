package com.sms;
public class Student {
private int id;
private String name;
private int age;
private String gender;
private String branch;
private int year;
private String phone;
private String email;
private double cgpa;
public Student(int id, String name, int age, String gender,
                              String branch, int year, String phone,
                              String email, double cgpa) {
this.id = id;
this.name = name;
this.age = age;
this.gender = gender;
this.branch = branch;
this.year = year;
this.phone = phone;
this.email = email;
this.cgpa = cgpa;
}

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

public int getAge() {
    return age;                      
}

public void setAge(int age) {
    this.age = age;
}
public String getGender() {
    return gender;
}
public void setGender(String gender) {
      this.gender = gender;
}
public String getBranch() {
    return branch;
}

public void setBranch(String branch) {
    this.branch = branch;
}

public int getYear() {
    return year;
}

public void setYear(int year) {
    this.year = year;
}

public String getPhone() {
    return phone;
}

public void setPhone(String phone) {
    this.phone = phone;
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public double getCgpa() {
    return cgpa;
}

public void setCgpa(double cgpa) {
    this.cgpa = cgpa;
}

@Override
public String toString() {
    return "Student{" +
            "id=" + id +
            ", name='" + name + '\'' +
            ", age=" + age +
            ", gender='" + gender + '\'' +
            ", branch='" + branch + '\'' +
            ", year=" + year +
            ", phone='" + phone + '\'' +
            ", email='" + email + '\'' +
            ", cgpa=" + cgpa +
            '}';
}
}