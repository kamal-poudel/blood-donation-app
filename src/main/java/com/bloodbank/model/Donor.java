package com.bloodbank.model;

import javax.persistence.*;

@Entity
@Table(name = "donors")
public class Donor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    @Column(name = "blood_group", nullable = false, length = 3)
    private String bloodGroup;

    private int age;

    @Column(length = 20)
    private String contact;

    @Column(length = 100)
    private String city;

    public Donor() {}

    public Donor(String name, String bloodGroup, int age, String contact, String city) {
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.age = age;
        this.contact = contact;
        this.city = city;
    }

    // --- Getters ---
    public int getId() { return id; }
    public String getName() { return name; }
    public String getBloodGroup() { return bloodGroup; }
    public int getAge() { return age; }
    public String getContact() { return contact; }
    public String getCity() { return city; }

    // --- Setters ---
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }         // <-- needed
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    public void setAge(int age) { this.age = age; }
    public void setContact(String contact) { this.contact = contact; }
    public void setCity(String city) { this.city = city; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + bloodGroup + " | " + age + " | " + city;
    }
}
