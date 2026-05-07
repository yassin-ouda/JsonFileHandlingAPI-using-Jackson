package org.example;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Adress {
    String country ;
    String city;
    @JsonIgnore
    String street ;

    public Adress(String country, String city, String street) {
        this.country = country;
        this.city = city;
        this.street = street;
    }

    public Adress() {
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }
}
