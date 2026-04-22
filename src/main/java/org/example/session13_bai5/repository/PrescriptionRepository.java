package org.example.session13_bai5.repository;

import org.example.session13_bai5.entity.Prescription;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class PrescriptionRepository {

    private final SessionFactory sessionFactory;

    public PrescriptionRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Prescription> findAll() {
        Session session = sessionFactory.getCurrentSession();
        String hql = "select distinct p from Prescription p " +
                "left join fetch p.details d " +
                "left join fetch d.medicine " +
                "order by p.id desc";
        return session.createQuery(hql, Prescription.class).getResultList();
    }

    public List<Prescription> findByPatientCode(String patientCode) {
        Session session = sessionFactory.getCurrentSession();
        String hql = "select distinct p from Prescription p " +
                "left join fetch p.details d " +
                "left join fetch d.medicine " +
                "where p.patientCode like :patientCode " +
                "order by p.id desc";

        return session.createQuery(hql, Prescription.class)
                .setParameter("patientCode", "%" + patientCode + "%")
                .getResultList();
    }

    public void save(Prescription prescription) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(prescription);
    }
}