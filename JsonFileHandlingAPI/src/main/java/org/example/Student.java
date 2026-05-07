package org.example;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Student {
    @JsonProperty("full-name")
    String name;
    @JsonProperty("full-age")
    int age;
    @JsonProperty("Student-address")
    Adress adress;
     private String Password;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @JsonIgnore
    public String getPassword() {
        return Password;
    }
    public void setPassword(String password) {
        Password = password;
    }

    public Student() {
    }

    public Adress getAdress() {
        return adress;
    }

    public void setAdress(Adress adress) {
        this.adress = adress;
    }

    public Student(String name, int age, String Password, Adress adress) {
        this.Password=Password;
        this.name = name;
        this.age = age;
        this.adress=adress;

    }

    public Student(String name) {
        this.name = name;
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
}
