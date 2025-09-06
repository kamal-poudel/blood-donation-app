package com.bloodbank.dao;

import com.bloodbank.HibernateUtil;
import com.bloodbank.model.Donor;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class DonorDAO {
    public void save(Donor donor) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(donor);
        tx.commit();
        session.close();
    }

    public List<Donor> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Donor> list = session.createQuery("from Donor", Donor.class).list();
        session.close();
        return list;
    }

    public List<Donor> findByBloodGroup(String bg) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Donor> list = session.createQuery("from Donor where bloodGroup = :bg", Donor.class)
                .setParameter("bg", bg).list();
        session.close();
        return list;
    }

    public Donor getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Donor donor = session.get(Donor.class, id);
        session.close();
        return donor;
    }
    // Update Donor
    public void updateDonor(Donor donor) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(donor);
            tx.commit();
            System.out.println("Donor updated!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // Delete Donor by ID
    public void deleteDonor(int donorId) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Donor donor = session.get(Donor.class, donorId);
            if (donor != null) {
                session.delete(donor);
                tx.commit();
                System.out.println("Donor deleted!");
            } else {
                System.out.println("Donor ID not found!");
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

}
