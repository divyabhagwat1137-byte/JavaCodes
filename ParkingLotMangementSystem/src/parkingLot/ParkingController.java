package parkingLot;

public class ParkingController {
	
	public static void main(String[] args) throws Exception {

		InputHelper inputHelper = new InputHelper();
		
		VehicleService vehicleService = new VehicleServiceImple();
		
		FileOperation fileOperation = new FileOperation();
		
		
		 boolean flag = true;

	        while (flag) {

	            int choice = inputHelper.menu();

	            switch (choice) {

	            case 1:
	                vehicleService.addVehicle();
	                break;

	            case 2:
	                vehicleService.displayVehicle();
	                break;

	            case 3:
	                vehicleService.searchVehicle();
	                break;

	            case 4:
	                vehicleService.countVehicleByType();
	                break;

	            case 5:
	                fileOperation.createFile();
	                break;

	            case 6:
	                fileOperation.writeFile();
	                break;

	            case 7:
	                fileOperation.readFile();
	                break;
	                
	            case 8:
	                fileOperation.backupFile();
	                break;

	            case 9:
	                fileOperation.deleteFile();
	                break;
	             
	            case 10:
	                System.out.println("Thank You!");
	                flag = false;
	                break;

	            default:
	                System.out.println("Invalid Choice");
	            }
	        }
	    }
	}
		
		
		