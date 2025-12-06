package org.vehicle.registration.system.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.vehicle.registration.system.entity.Vehicle;
import org.vehicle.registration.system.utility.DesignPattern;

public class Repository {
	private static SessionFactory factory = DesignPattern.getSessionFactory();

	public static void addNewVehicle(Vehicle v) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			session.persist(v);
			transaction.commit();
		}
	}

	public static Vehicle searchByModelOrYear(String model, int registrationYear) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			List<Vehicle> list = session
					.createQuery("from Vehicle where model = :model and registrationYear = :registrationYear",
							Vehicle.class)
					.setParameter("model", model).setParameter("registrationYear", registrationYear).getResultList();
			Vehicle v = list.isEmpty() ? null : list.get(0);
			transaction.commit();
			return v;
		}
	}

	public static void updateVehicleNumber(String ownerName, String vehicleNumber) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			Vehicle v = session.createQuery("from Vehicle where ownerName = :ownerName", Vehicle.class)
					.setParameter("ownerName", ownerName).getSingleResult();
			v.setVehicleNumber(vehicleNumber);

			transaction.commit();
		}
	}

	public static void deleteById(int id) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			Vehicle v = session.find(Vehicle.class, id);
			session.remove(v);
			transaction.commit();
		}
	}

}
