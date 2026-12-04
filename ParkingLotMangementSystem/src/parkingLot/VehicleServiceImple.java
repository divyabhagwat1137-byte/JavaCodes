package parkingLot;
import java.util.Scanner;

public class VehicleServiceImple implements VehicleService {

	Scanner sc = new Scanner(System.in);
	
	ParkingLot parkingLot = new ParkingLot();//यामध्ये actual vehicles store करण्यासाठी array आहे
	
	@Override
	public void addVehicle()  {
		
		Vehicle[] vehicles = parkingLot.getVehicles();     //ParkingLot object मधून vehicles array घेतला.
                                                           //आता vehicles मध्ये parking मधली vehicles आहेत.

		for (int i = 0; i < vehicles.length; i++) {

			if (vehicles[i] == null) {

				System.out.println("Enter Vehicle Number:");
				String vehicleNumber = sc.next();

				System.out.println("Enter Owner Name:");
				String ownerName = sc.next();

				System.out.println("Enter Vehicle Type:");   //User ला vehicle type select करण्यासाठी options दाखवतो.
				System.out.println("1. Car");
				System.out.println("2. Bike");
				System.out.println("3. Cycle");
				
				int choice = sc.nextInt();

				String vehicleType = "";        //Vehicle type store करण्यासाठी initially empty String.

				switch (choice) {

				case 1:
					vehicleType = "Car";
					break;

				case 2:
					vehicleType = "Bike";
					break;

				case 3:
					vehicleType = "Cycle";
					break;

				default:
					System.out.println("Invalid Vehicle Type");
					return;
				}
				Vehicle vehicle = new Vehicle();   //Vehicle class चा object तयार केला.

                                                       //आता vehicle ची information त्यामध्ये store करणार.

				vehicle.setVehicleNumber(vehicleNumber);
				vehicle.setOwnerName(ownerName);
				vehicle.setVehicleType(vehicleType);
                
				vehicles[i] = vehicle;
				
				

				System.out.println("Vehicle Added Successfully");
				return;
			}
		}
				
		System.out.println("Parking is Full");
	}

		
	@Override
	public void displayVehicle() {
		
		Vehicle[] vehicles = parkingLot.getVehicles();

		System.out.println();
	    System.out.println("========================================================");
	    System.out.println("              PARKED VEHICLES");
	    System.out.println("========================================================");
	    System.out.println("Vehicle Number\tOwner Name\tVehicle Type");
   
	    System.out.println("--------------------------------------------------------");
		System.out.println();
			
		for (int i = 0; i < vehicles.length; i++) {

			if (vehicles[i] != null) {

				System.out.println(vehicles[i].getVehicleNumber() + "\t\t"
						+ vehicles[i].getOwnerName() + "\t\t"
						+ vehicles[i].getVehicleType());
			}
		}

	    System.out.println("========================================================");

	}

	

		
		@Override
		public void searchVehicle() {           //Specific vehicle शोधण्यासाठी.
			
			                               //"ParkingLot मधील Vehicle array return करतो."

			Vehicle[] vehicles = parkingLot.getVehicles();         //Parking मधील vehicles array घेतो.

			System.out.println("Enter Vehicle Number:");            //User कडून search करायचा vehicle number घेतो.
			String vehicleNumber = sc.next();

			for (int i = 0; i < vehicles.length; i++) {             //प्रत्येक vehicle check करतो.
                                                                                  
				if (vehicles[i] != null &&                                    //त्या position वर vehicle असणे आवश्यक.
						vehicles[i].getVehicleNumber().equals(vehicleNumber)) {     //Stored vehicle number आणि user ने दिलेला number same आहे का check करतो.

					System.out.println("Vehicle Found");                                           //आणि vehicle ची complete information display करतो.
					System.out.println("Vehicle Number: " + vehicles[i].getVehicleNumber());
					System.out.println("Owner Name: " + vehicles[i].getOwnerName());
					System.out.println("Vehicle Type: " + vehicles[i].getVehicleType());

					return;                         //Vehicle मिळाल्यावर method stop.
				}
			}

	}
	//हा method Car/Bike/Cycle किती आहेत ते count करण्यासाठी आहे.
		@Override
		public void countVehicleByType() {

			Vehicle[] vehicles = parkingLot.getVehicles();  //"Multiple vehicles store करण्यासाठी Vehicle objects चा array वापरला आहे."

			System.out.println("Select Vehicle Type:");
			System.out.println("1. Car");
			System.out.println("2. Bike");
			System.out.println("3. Cycle");

			int choice = sc.nextInt();

			String vehicleType = "";

			switch (choice) {

			case 1:
				vehicleType = "Car";
				break;

			case 2:
				vehicleType = "Bike";
				break;

			case 3:
				vehicleType = "Cycle";
				break;

			default:
				System.out.println("Invalid Choice");
				return;
			}

			int count = 0;               //Count सुरुवातीला zero.

			for (int i = 0; i < vehicles.length; i++) {       //सर्व vehicles check करतो.

				if (vehicles[i] != null &&                //Vehicle exist आहे का?
						vehicles[i].getVehicleType().equals(vehicleType)) {            //त्याचा type selected type सारखा आहे का?

					count++;                                  //Match झाल्यावर count 1 ने वाढतो.
				}
			}

			System.out.println(vehicleType + " Count: " + count);
		}

	}
//null=="Parking slot empty आहे की नाही हे check करण्यासाठी."
//return =="Required operation complete झाल्यावर method ची execution stop करण्यासाठी."
//== का नाही? == String चा reference compare करतो, तर equals() String चा content compare करतो."

/*
 
 Index:       0          1       2       3       4
           ┌────────┬─────┬─────┬─────┬─────┐
Vehicle:   │  Car   │null │null │null │null │
           └────────┴─────┴─────┴─────┴─────┘
            
 Index:       0          1        2        3      4
           ┌────────┬────────┬────────┬────────┬────────┐
Vehicle:   │  Car   │  Bike  │ Cycle  │  Car   │  Bike  │
           └────────┴────────┴────────┴────────┴────────┘
*/