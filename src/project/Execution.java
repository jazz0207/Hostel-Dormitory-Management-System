package project;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Execution {

	public static void main(String[] args) {
		
		//pojo class: Student, Room
		
	System.out.println("===  WELCOME TO DORMITORY MANAGEMENT SYSTEM  ===")	;
	
	List <Tenants> tenants = new ArrayList<>();
	List<Room> rooms = new ArrayList<>();
	    rooms.add(new Room("101", "Single", 1, 0, 4000.0));
	    rooms.add(new Room("102", "Double", 2, 0, 6000.0));
	    rooms.add(new Room("103", "Triple", 3, 0, 15000.0));
	    rooms.add(new Room("201", "Single", 1, 0, 4000.0));
	    rooms.add(new Room("202", "Double", 2, 0, 6000.0));
	
	Scanner sc = new Scanner(System.in);
	
	
		while (true) {
        System.out.println("1. View All Rooms");
        System.out.println("2. Allocate Room (Check-In)");
        System.out.println("3. View All Tenants");
        System.out.println("4. Pay Fees");
        System.out.println("5. Vacate Room (Check-Out)");
        System.out.println("6. Occupancy & Dues Summary");
        System.out.println("7. Exit");
        System.out.print("Enter choice: ");
        String choice = sc.next();

	
        
        
	if (choice.equalsIgnoreCase("q")) {
		System.out.println("Exiting from System");
		break;
	}
	
	 switch (choice) {
     case "1":
    	 System.out.println("View Rooms");
    	 for (Room r : rooms) {
             System.out.println(r);
         }
    	 break;
    	 
     case "2":
    	 System.out.println("Allocate Room");
    	 
    	 System.out.print("Enter Tenant ID: ");
         String id = sc.next();
         System.out.print("Enter Tenantt Name: ");
         sc.nextLine(); // clear leftover newline from sc.next()
         String name = sc.nextLine();
         System.out.print("Enter Phone: ");
         String phone = sc.next();
         
         System.out.print("Enter Room Number to assign: ");
         String roomNumber = sc.next();
         
         for (Room r : rooms) {
        	    if (r.getRoomNumber().equalsIgnoreCase(roomNumber)) {
        	        if (r.getOccupied() < r.getCapacity()) {
        	            r.setOccupied(r.getOccupied() + 1);
        	            tenants.add(new Tenants(id, name, phone, roomNumber, r.getMonthlyRent()));
        	            System.out.println("Tenant added!");
        	        } else {
        	            System.out.println("Room is full!");
        	        }
        	        break; // Stops the loop after finding Room 101
        	    }
        	}
    	 break;
    	 
     case "3":
    	 System.out.println("View Tenantss");
    	 
    	 System.out.println("\n--- ALL TENANTS ---");
         if (tenants.isEmpty()) {
             System.out.println("No Tenants registered yet.");
             break;
         }
         for (Tenants s : tenants) {
             System.out.println(s);
         }
    	 
    	 break;
    	 
     case "4": 
    	 System.out.println("Pay Fees");
    	 
    	    boolean anyDues = false;
            for (Tenants t : tenants) {
                if (t.getBalanceDue() > 0) {
                    System.out.printf("ID: %-5s | Name: %-15s | Room: %-5s | Due: %.2f\n",
                            t.getTenantsId(), t.getName(), t.getRoomNumber(), t.getBalanceDue());
                    anyDues = true;
                }
            }

            if (!anyDues) {
                System.out.println("No tenants have pending dues!");
                break;
            }

            // 2. Ask which Tenant ID is paying
            System.out.print("\nEnter Tenant ID to pay fees for: ");
            String searchId = sc.next();

            Tenants existingTenant = null;
            for (Tenants t : tenants) {
                if (t.getTenantsId().equalsIgnoreCase(searchId)) { // match your getter name in Tenants.java
                    existingTenant = t;
                    break;
                }
            }

            if (existingTenant == null) {
                System.out.println("Tenant ID '" + searchId + "' not found!");
                break;
            }

            // 3. Clearly display the selected tenant's details before taking money
            System.out.println("\nSelected Tenant : " + existingTenant.getName() + " (ID: " + existingTenant.getTenantsId() + ", Room: " + existingTenant.getRoomNumber() + ")");
            System.out.printf("Pending Dues    : %.2f\n", existingTenant.getBalanceDue());

            if (existingTenant.getBalanceDue() <= 0) {
                System.out.println("This tenant has no pending dues.");
                break;
            }

            System.out.print("Enter amount to pay: ");
            double amount = sc.nextDouble();

            if (amount <= 0 || amount > existingTenant.getBalanceDue()) {
                System.out.println("Invalid amount! Must be between 1 and " + existingTenant.getBalanceDue());
            } else {
                existingTenant.setBalanceDue(existingTenant.getBalanceDue() - amount);
                System.out.printf("Payment of %.2f received for %s! Remaining Due: %.2f\n",
                        amount, existingTenant.getName(), existingTenant.getBalanceDue());
            }
    	 break;
    	 
     case "5":
    	 System.out.println("Vacate Room");
    	 System.out.print("Enter Tenant ID to vacate: ");
         String vacateId = sc.next();

         // 1. Find the tenant in the list
         Tenants tenantToRemove = null;
         for (Tenants t : tenants) {
             if (t.getTenantsId().equalsIgnoreCase(vacateId)) { // match your getter name in Tenants.java
                 tenantToRemove = t;
                 break;
             }
         }
         
         // 2. Check if found and verify dues are cleared
         if (tenantToRemove == null) {
             System.out.println("Tenant not found!");
         } else if (tenantToRemove.getBalanceDue() > 0) {
             System.out.println("Cannot vacate! Pending dues: " + tenantToRemove.getBalanceDue());
             System.out.println("Please clear all dues in Option 4 before checking out.");
         } else {
             // 3. Free up 1 occupied bed in their assigned room (if rooms are populated)
             for (Room r : rooms) {
                 if (r.getRoomNumber().equalsIgnoreCase(tenantToRemove.getRoomNumber()) && r.getOccupied() > 0) {
                     r.setOccupied(r.getOccupied() - 1);
                     break;
                 }
             }

             // 4. Remove the tenant from the active list
             tenants.remove(tenantToRemove);
             System.out.println("Check-out successful! " + tenantToRemove.getName() + " has vacated Room " + tenantToRemove.getRoomNumber() + ".");
         }
    	 break;
    	 
     case "6":
    	 System.out.println("Show Summary");
  
         double totalPendingDues = 0.0;
         int tenantsWithDues = 0;
         for (Tenants t : tenants) {
             totalPendingDues += t.getBalanceDue();
             if (t.getBalanceDue() > 0) {
                 tenantsWithDues++;
             }
         }
         System.out.println("Total Rooms          : " + rooms.size());
         System.out.println("Active Tenants       : " + tenants.size());
         System.out.println("Tenants with Dues    : " + tenantsWithDues);
         System.out.printf("Total Pending Dues   : %.2f\n", totalPendingDues);
    	 
    	 break;
    	 
     case "7":
    	 System.out.println("Have a nice day..Exit");
    	 return;
    	 
     default: 
    	 System.out.println("Invalid choice. Select Proper option from 1 to 6.");
 }
	
	}	
	}

}
