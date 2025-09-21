package com.in28minutues.database.demo;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@NamedQuery(name="find_all_persons", query="select p from Person p")
public class Person {

    @Id
    @GeneratedValue
    private int id;
    private String name;
    private String location;
    private Date brithDate;

    public Person(){};
    public Person(int id, String name, String location, Date brithDate) {
        super();
        this.id = id;
        this.name = name;
        this.location = location;
        this.brithDate = brithDate;
    }

    public Person( String name, String location, Date brithDate) {
        super();
        this.name = name;
        this.location = location;
        this.brithDate = brithDate;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public Date getBrithDate() {
        return brithDate;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setBrithDate(Date brithDate) {
        this.brithDate = brithDate;
    }

    @Override
    public String toString() {
        return "\nPerson{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", brithDate=" + brithDate +
                '}';
    }
}
