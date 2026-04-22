package org.example.javaweb_ss13_bai4.repository;

import org.example.javaweb_ss13_bai4.modal.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class MedicineRepository {

    private final SessionFactory sessionFactory;

    public MedicineRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {
        Session session = sessionFactory.getCurrentSession();

        String hql = "from Medicine m where m.expiryDate < :currentDate";

        Query<Medicine> query = session.createQuery(hql, Medicine.class);
        query.setParameter("currentDate", currentDate);

        return query.getResultList();
    }
}
