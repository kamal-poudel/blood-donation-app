package com.bloodbank.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.bloodbank.model.Recipient;
import com.bloodbank.HibernateUtil;

public class RecipientDAO {

    public void addRecipient(Recipient recipient) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(recipient);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public List<Recipient> getAllRecipients() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Recipient", Recipient.class).list();
        }
    }

    public Recipient getRecipientById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Recipient.class, id);
        }
    }
    // Update Recipient
    public void updateRecipient(Recipient recipient) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(recipient);
            tx.commit();
            System.out.println("Recipient updated!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // Delete Recipient by ID
    public void deleteRecipient(int recipientId) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Recipient rec = session.get(Recipient.class, recipientId);
            if (rec != null) {
                session.delete(rec);
                tx.commit();
                System.out.println("Recipient deleted!");
            } else {
                System.out.println("Recipient ID not found!");
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

}
