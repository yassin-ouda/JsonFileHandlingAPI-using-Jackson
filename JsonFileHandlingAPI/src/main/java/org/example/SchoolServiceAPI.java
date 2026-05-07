package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SchoolServiceAPI  {
     static ObjectMapper mapper=new ObjectMapper();
     static String fileString="F:\\download 2\\JsonFileHandlingAPI\\src\\main\\java\\org\\example\\student.json";


    public static School loadSchool() throws IOException {
        File file=new File(fileString);
        if (file.exists()){
              return mapper.readValue(file ,School.class);


        }
        return new School("sadat school",new ArrayList<>());

    }
    public static void saveSchool( School school) throws IOException {
        mapper.writerWithDefaultPrettyPrinter().writeValue(new File(fileString),school);

    }
    public static  void addStudent(Student student) throws IOException {
        School school=loadSchool();
        school.addStudent(student);
        saveSchool(school );
        System.out.println("added");
    }
    public static void updateStudent(String name , Student student) throws IOException {
        School school=loadSchool();
        List<Student>studentList=school.getStudentLists();
        for (Student s: studentList){
            if (s.getName().equals(name)){
                s.setName(student.getName());
                s.setAge(student.age);
                saveSchool(school);
                System.out.println("updated");
            }


        }



    }
    public static void deleteStudent(String name ) throws IOException {
        School school=loadSchool();
        for (Student s:school.getStudentLists()){
            if (s.getName().equals(name)){
                school.getStudentLists().remove(s);
                saveSchool(school);
                System.out.println("removed");
            }
            System.out.println("not found ");
        }
    }
    public static void displayAll() throws Exception {
        School school = loadSchool();
        System.out.println(" All Students in " + school.getSchoolName() + ":");
        school.getStudentLists().forEach(s ->
                System.out.println("  - " + s.getName() ));
    }


}
