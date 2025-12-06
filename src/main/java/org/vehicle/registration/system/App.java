package org.vehicle.registration.system;

import java.util.Scanner;

import org.vehicle.registration.system.entity.Vehicle;
import org.vehicle.registration.system.repository.Repository;

/**
 * Hello world!
 */
public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		boolean b = false;
		while (!b) {
			menu();
			int choice = sc.nextInt();
			switch (choice) {
			case 1: {
				System.out.println("Enter the id : ");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.println("Enter the ownername : ");
				String ownerName = sc.nextLine();

				System.out.println("Enter the vehicle number : ");
				String vehicleNumber = sc.nextLine();

				System.out.println("Enter the model : ");
				String model = sc.nextLine();

				System.out.println("Enter the registration year : ");
				int year = sc.nextInt();

				Vehicle v = new Vehicle();
				v.setId(id);
				v.setOwnerName(ownerName);
				v.setVehicleNumber(vehicleNumber);
				v.setModel(model);
				v.setRegistrationYear(year);
				Repository.addNewVehicle(v);
				System.out.println("New Vehicle Successfully Added");
				break;
			}
			case 2: {
				sc.nextLine();
				System.out.println("Enter the model : ");
				String model = sc.nextLine();

				System.out.println("Enter the year : ");
				int year = sc.nextInt();

				System.out.println(Repository.searchByModelOrYear(model, year).toString());
				break;
			}
			case 3: {
				sc.nextLine();
				System.out.println("Enter the owner name : ");
				String ownerName = sc.nextLine();
				System.out.println("Enter the vehicle Number : ");
				String vehicleNumber = sc.nextLine();

				Repository.updateVehicleNumber(ownerName, vehicleNumber);
				System.out.println("Vehicle Number successfully updated");
				break;
			}
			case 4: {
				System.out.println("Enter id for remove vehile : ");
				int id = sc.nextInt();
				Repository.deleteById(id);
				System.out.println("Data removed");
				break;
			}
			case 5: {
				sc.nextLine();
				System.out.println("Are you sure to exit (yes/no)");
				String yes = sc.nextLine();

				if (yes.equalsIgnoreCase("yes")) {
					System.err.println("Application close");
					b = true;
				}
				break;
			}
			default:
				System.out.println("Wrong Input");
			}

		}
		sc.close();
	}

	public static void menu() {
		System.out.println("================================================");
		System.out.println("Welcome on the vehicle registration system..!");
		System.out.println("================================================");
		System.out.println("Select option");
		System.out.println("1. add new Vehicle");
		System.out.println("2. search by model or year");
		System.out.println("3. update vehicle number");
		System.out.println("4. delete by id");
		System.out.println("5. close application");

	}
}
