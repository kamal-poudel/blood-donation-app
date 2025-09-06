package com.bloodbank.model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "donation_records")
public class DonationRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "donor_id", nullable = false)
    private Donor donor;

    @ManyToOne
    @JoinColumn(name = "recipient_id", nullable = false)
    private Recipient recipient;

    @Column(name = "date_of_donation")
    private LocalDate date;

    private int units;

    public DonationRecord() {}

    public DonationRecord(Donor donor, Recipient recipient, LocalDate date, int units) {
        this.donor = donor;
        this.recipient = recipient;
        this.date = date;
        this.units = units;
    }

    public int getId() { return id; }
    public Donor getDonor() { return donor; }
    public Recipient getRecipient() { return recipient; }
    public LocalDate getDate() { return date; }
    public int getUnits() { return units; }

    public void setId(int id) { this.id = id; }
    public void setDonor(Donor donor) { this.donor = donor; }       // <-- needed
    public void setRecipient(Recipient recipient) { this.recipient = recipient; }
    public void setDate(LocalDate date) { this.date = date; }
    public void setUnits(int units) { this.units = units; }

    @Override
    public String toString() {
        return id + " | Donor: " + (donor != null ? donor.getName() : "null")
                + " | Recipient: " + (recipient != null ? recipient.getHospitalName() : "null")
                + " | Units: " + units + " | Date: " + date;
    }
}
