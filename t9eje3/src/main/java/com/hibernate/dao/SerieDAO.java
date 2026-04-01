package com.hibernate.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.hibernate.model.Serie;
import com.hibernate.util.HibernateUtil;

public class SerieDAO {

	public List<Serie> selectAllSerie() {
		Transaction transaction = null;
		List<Serie> serie = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			serie = session.createQuery("FROM Serie", Serie.class).getResultList(); // nombre de clase "FROM Ciudad"
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
		}
		return serie;
	}
	public void insertSerie(Serie s) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			session.persist(s);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				System.out.println("Error al crear la serie");
				transaction.rollback();
			}
		}
	}
	
	
	public void updateSerie(Serie s) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			session.merge(s);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				System.out.println("Error al actualizar la serie");
				transaction.rollback();
			}
		}
	}
	
	public Serie selectSerieById(int id) {
		Transaction transaction = null;
		Serie s = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			s = session.get(Serie.class, id);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				transaction.rollback();
			}
		}
		return s;
	}
	public void deleteSerie(int id) {
		Transaction transaction = null;
		Serie s = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			s = session.get(Serie.class, id);
			session.remove(s);
			transaction.commit();
		} catch (Exception e) {
			if (transaction != null) {
				System.out.println("Error al borrar la serie");
				transaction.rollback();
			}
		}
	}
}
