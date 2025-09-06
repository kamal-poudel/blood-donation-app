package com.bloodbank.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.bloodbank.model.DonationRecord;
import com.bloodbank.HibernateUtil;
import com.bloodbank.model.Donor;
import com.bloodbank.model.Recipient;
import java.time.LocalDate;


public class DonationRecordDAO {

    public void addDonationRecord(int donorId, int recipientId, int units) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            // Fetch Donor & Recipient in the same session
            Donor donor = session.get(Donor.class, donorId);
            Recipient recipient = session.get(Recipient.class, recipientId);


            if (donor == null || recipient == null) {
                System.out.println("Invalid Donor or Recipient ID");
                return;
            }

            DonationRecord dr = new DonationRecord();
            dr.setDonor(donor);
            dr.setRecipient(recipient);
            dr.setUnits(units);
            dr.setDate(LocalDate.now());

            session.save(dr);
            tx.commit();
            System.out.println("Donation record added!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }


    public List<DonationRecord> getAllDonationRecords() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from DonationRecord", DonationRecord.class).list();
        }
    }
}
