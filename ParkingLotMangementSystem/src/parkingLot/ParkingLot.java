package parkingLot;

public class ParkingLot {       //parking lot मधील vehicles manage करण्यासाठी होतो.

	public static final int MAX_PARKING_SPACES = 5;

	private Vehicle[] vehicles = new Vehicle[MAX_PARKING_SPACES];

	public Vehicle[] getVehicles() {
		
		return vehicles;
	}

	public void setVehicles(Vehicle[] vehicles) {
		this.vehicles = vehicles;
	}
}


/*
 MAX_PARKING_SPACES → Capacity = 5
Vehicle[]           → Vehicles store
private             → Data hiding
getVehicles()       → Array मिळवतो
setVehicles()       → Array set/update करतो
  
 parking lot ची maximum capacity define करण्यासाठी MAX_PARKING_SPACES constant घेतला आहे."
 final=Capacity fixed
 Vehicle[]=="Multiple Vehicle objects store करण्यासाठी Vehicle array वापरला आहे."
*/