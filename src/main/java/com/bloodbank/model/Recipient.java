package com.bloodbank.model;

import javax.persistence.*;

@Entity
@Table(name = "recipients")
public class Recipient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "hospital_name", nullable = false)
    private String hospitalName;

    private String location;
    private String contact;

    public Recipient() {}

    public Recipient(String hospitalName, String location, String contact) {
        this.hospitalName = hospitalName;
        this.location = location;
        this.contact = contact;
    }

    // --- Getters ---
    public int getId() { return id; }
    public String getHospitalName() { return hospitalName; }
    public String getLocation() { return location; }
    public String getContact() { return contact; }

    // --- Setters ---
    public void setId(int id) { this.id = id; }
    public void setHospitalName(String hospitalName) { this.hospitalName = hospitalName; }
    public void setLocation(String location) { this.location = location; }
    public void setContact(String contact) { this.contact = contact; }

    @Override
    public String toString() {
        return id + " | " + hospitalName + " | " + location;
    }
}
