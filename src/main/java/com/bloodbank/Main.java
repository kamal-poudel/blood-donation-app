package com.bloodbank;

import java.util.Scanner;
import com.bloodbank.dao.*;
import com.bloodbank.model.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        DonorDAO donorDAO = new DonorDAO();
        RecipientDAO recipientDAO = new RecipientDAO();
        DonationRecordDAO donationDAO = new DonationRecordDAO();

        while (true) {
            System.out.println("\n=== Blood Donation Management ===");
            System.out.println("1) Add Donor");
            System.out.println("2) List Donors");
            System.out.println("3) Search Donor by Blood Group");
            System.out.println("4) Add Recipient");
            System.out.println("5) List Recipients");
            System.out.println("6) Add Donation Record");
            System.out.println("7) List Donation Records");
            System.out.println("8) Update Donor");
            System.out.println("9) Delete Donor");
            System.out.println("10) Update Recipient");
            System.out.println("11) Delete Recipient");
            System.out.println("0) Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    Donor d = new Donor();
                    System.out.print("Enter Name: ");
                    d.setName(sc.nextLine());
                    System.out.print("Enter Blood Group: ");
                    d.setBloodGroup(sc.nextLine());
                    System.out.print("Enter Age: ");
                    d.setAge(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Enter Contact: ");
                    d.setContact(sc.nextLine());
                    System.out.print("Enter City: ");
                    d.setCity(sc.nextLine());
                    donorDAO.save(d);
                    System.out.println("Donor added!");
                    break;

                case 2:
                    donorDAO.findAll()
                            .forEach(don -> System.out.println(
                                    don.getId() + " | " + don.getName() + " | " + don.getBloodGroup()
                            ));
                    break;

                case 3:
                    System.out.print("Enter Blood Group: ");
                    String bg = sc.nextLine();
                    donorDAO.findByBloodGroup(bg)
                            .forEach(don -> System.out.println(
                                    don.getId() + " | " + don.getName() + " | " + don.getBloodGroup()
                            ));
                    break;

                case 4:
                    Recipient r = new Recipient();
                    System.out.print("Enter Hospital Name: ");
                    r.setHospitalName(sc.nextLine());
                    System.out.print("Enter Location: ");
                    r.setLocation(sc.nextLine());
                    System.out.print("Enter Contact: ");
                    r.setContact(sc.nextLine());
                    recipientDAO.addRecipient(r);
                    System.out.println("Recipient added!");
                    break;

                case 5:
                    recipientDAO.getAllRecipients()
                            .forEach(rec -> System.out.println(
                                    rec.getId() + " | " + rec.getHospitalName() + " | " + rec.getLocation()
                            ));
                    break;

                case 6:
                    System.out.print("Enter Donor ID: ");
                    int donorId = sc.nextInt();
                    System.out.print("Enter Recipient ID: ");
                    int recipientId = sc.nextInt();
                    System.out.print("Enter Units: ");
                    int units = sc.nextInt();
                    sc.nextLine();

                    // Direct call DAO method with IDs + units
                    donationDAO.addDonationRecord(donorId, recipientId, units);
                    break;

                case 7:
                    donationDAO.getAllDonationRecords()
                            .forEach(rec -> System.out.println(
                                    "Donation ID: " + rec.getId() +
                                            " | Donor: " + rec.getDonor().getName() +
                                            " | Recipient: " + rec.getRecipient().getHospitalName()
                            ));
                    break;
                case 8:
                    System.out.print("Enter Donor ID to update: ");
                    int updDonorId = sc.nextInt();
                    sc.nextLine();
                    Donor d1 = donorDAO.getById(updDonorId);
                    if (d1 != null) {
                        System.out.print("Enter new Name: ");
                        d1.setName(sc.nextLine());
                        System.out.print("Enter new Blood Group: ");
                        d1.setBloodGroup(sc.nextLine());
                        System.out.print("Enter new Age: ");
                        d1.setAge(sc.nextInt());
                        sc.nextLine();
                        System.out.print("Enter new Contact: ");
                        d1.setContact(sc.nextLine());
                        System.out.print("Enter new City: ");
                        d1.setCity(sc.nextLine());
                        donorDAO.updateDonor(d1);
                    } else System.out.println("Donor not found!");
                    break;
                case 9:
                    System.out.print("Enter Donor ID to delete: ");
                    int delDonorId = sc.nextInt();
                    sc.nextLine();
                    donorDAO.deleteDonor(delDonorId);
                    break;
                case 10:
                    System.out.print("Enter Recipient ID to update: ");
                    int updRecId = sc.nextInt();
                    sc.nextLine(); // buffer clear
                    Recipient r1 = recipientDAO.getRecipientById(updRecId);
                    if (r1 != null) {
                        System.out.print("Enter new Hospital Name: ");
                        r1.setHospitalName(sc.nextLine());
                        System.out.print("Enter new Location: ");
                        r1.setLocation(sc.nextLine());
                        System.out.print("Enter new Contact: ");
                        r1.setContact(sc.nextLine());
                        recipientDAO.updateRecipient(r1);
                    } else {
                        System.out.println("Recipient not found!");
                    }
                    break;
                case 11:
                    System.out.print("Enter Recipient ID to delete: ");
                    int delRecId = sc.nextInt();
                    sc.nextLine(); // buffer clear
                    recipientDAO.deleteRecipient(delRecId);
                    break;

                case 0:
                    sc.close();
                    System.exit(0);
            }
        }
    }
}
