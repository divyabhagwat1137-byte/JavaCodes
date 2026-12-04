package parkingLot;
import java.util.Scanner;
public class InputHelper {
	
	Scanner sc = new Scanner(System.in);

	public int menu() {
        System.out.println();
		System.out.println("********************************************************");
	    System.out.println("               PARKING LOT MANAGEMENT");
	    System.out.println("********************************************************");
		
		
		System.out.println("1. Add Vehicle");
		System.out.println("2. Display All Parked Vehicles");
		System.out.println("3. Search Vehicle");
		System.out.println("4. Count Vehicle By Type");
		System.out.println("5. Create File");
		System.out.println("6. Write File");
        System.out.println("7. Read File");
        System.out.println("8. Backup File");
        System.out.println("9. Delete File");

		System.out.println("10. Exit");

		System.out.println();
		System.out.println("Enter Your Choice:");
		
		int choice = sc.nextInt();

		return choice;
	}
}


