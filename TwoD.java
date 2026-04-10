package Inte;
import java.util.Scanner;

public class TwoD {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int hotel[][] = new int[7][5];
	        int choice;

	        while (true) {
	            System.out.println("\n=== HOTEL RESERVATION SYSTEM ===");
	            System.out.println("1. View Rooms");
	            System.out.println("2. Check In");
	            System.out.println("3. Check Out");
	            System.out.println("4. Exit");
	            System.out.print("Enter choice: ");
	            choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    for (int i = 6; i >= 0; i--) {
	                        System.out.print("Floor " + (i + 1) + ": ");
	                        for (int j = 0; j < 5; j++) {
	                            System.out.print("[" + hotel[i][j] + "]");
	                        }
	                        System.out.println();
	                    }
	                    break;

	                case 2:
	                    System.out.print("Enter floor (1-7): ");
	                    int inFloor = sc.nextInt();
	                    System.out.print("Enter room (1-5): ");
	                    int inRoom = sc.nextInt();

	                    if (hotel[inFloor - 1][inRoom - 1] == 0) {
	                        hotel[inFloor - 1][inRoom - 1] = 1;
	                        System.out.println("Check-in successful!");
	                    } else {
	                        System.out.println("Room already occupied!");
	                    }
	                    break;

	                case 3:
	                    System.out.print("Enter floor (1-7): ");
	                    int outFloor = sc.nextInt();
	                    System.out.print("Enter room (1-5): ");
	                    int outRoom = sc.nextInt();

	                    if (hotel[outFloor - 1][outRoom - 1] == 1) {
	                        hotel[outFloor - 1][outRoom - 1] = 0;
	                        System.out.println("Check-out successful!");
	                    } else {
	                        System.out.println("Room already empty!");
	                    }
	                    break;

	                case 4:
	                    System.out.println("Exiting...");
	                    sc.close();
	                    return;

	                default:
	                    System.out.println("Invalid choice!");
	            }
	        }
	    }
	

}
