package org.example;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class School {
    @JsonProperty("School-Name")
    String schoolName;
    @JsonProperty("Students")
    List<Student>studentLists;

    public School() {
    }

    public School(String schoolName, List<Student> studentLists) {
        this.schoolName = schoolName;
        this.studentLists = studentLists;
    }
    public void addStudent(Student student){
        studentLists.add(student);
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public List<Student> getStudentLists() {
        return studentLists;
    }

    public void setStudentLists(List<Student> studentLists) {
        this.studentLists = studentLists;
    }
}
