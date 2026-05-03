package com.tns.placementmanagement;

import java.time.LocalDate;

public class PlacementManagementDemo {

	public static void main(String[] args) {
		System.out.println("--- Placement Management System Initialization ---");
		
		// 1. Create a User (Admin User)
		System.out.println("\n>> Testing User Creation:");
		// Valid user
		User validUser = new User(101, "Alice", "Admin", "securepass");
		System.out.println(validUser);
		// Invalid user (empty password) to trigger try-catch
		User invalidUser = new User(102, "Bob", "Student", ""); 
		System.out.println(invalidUser);

		// 2. Create an Admin
		System.out.println("\n>> Testing Admin Creation:");
		// Invalid admin (short password) to trigger try-catch
		Admin newAdmin = new Admin(1, "SuperAdmin", "123"); 
		System.out.println(newAdmin);

		// 3. Create a College
		System.out.println("\n>> Testing College Creation:");
		// Invalid college (negative ID) to trigger try-catch
		College myCollege = new College(-5, validUser, "TNS College of Engineering", "Bangalore");
		System.out.println(myCollege);

		// 4. Create a Certificate
		System.out.println("\n>> Testing Certificate Creation:");
		// Invalid certificate (year out of bounds) to trigger try-catch
		Certificate myCert = new Certificate(5001, 1990, myCollege);
		System.out.println(myCert);

		// 5. Create a Student
		System.out.println("\n>> Testing Student Creation:");
		// Invalid student (negative roll number and hall ticket)
		Student myStudent = new Student(2001, "John Doe", myCollege, -15, "B.Tech", "Computer Science", 2024, myCert, -8899);
		System.out.println(myStudent);

		// 6. Create a Placement
		System.out.println("\n>> Testing Placement Creation:");
		// Invalid placement (null date)
		Placement myPlacement = new Placement(3001, "TechCorp Interview", myCollege, null, "B.Tech required", 2024);
		System.out.println(myPlacement);

		System.out.println("\n--- All entities have been created and validated using try-catch blocks! ---");
	}

}
