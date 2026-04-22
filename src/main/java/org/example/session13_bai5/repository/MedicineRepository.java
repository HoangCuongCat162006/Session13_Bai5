package org.example.session13_bai5.repository;

import org.example.session13_bai5.entity.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class MedicineRepository {

    private final SessionFactory sessionFactory;

    public MedicineRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Medicine> findAll() {
        Session session = sessionFactory.getCurrentSession();
        String hql = "from Medicine m order by m.name asc";
        return session.createQuery(hql, Medicine.class).getResultList();
    }

    public Medicine findById(Long id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Medicine.class, id);
    }
}