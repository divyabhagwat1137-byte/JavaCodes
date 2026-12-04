package parkingLot;

	public class Vehicle {

		private String vehicleNumber;
		private String ownerName;
		private String vehicleType;
		
		@Override
		public String toString() {
		    return "Vehicle [vehicleNumber=" + vehicleNumber
		            + ", ownerName=" + ownerName
		            + ", vehicleType=" + vehicleType + "]";
		}
		public String getVehicleNumber() {
			return vehicleNumber;
		}
		public void setVehicleNumber(String vehicleNumber) {
			this.vehicleNumber = vehicleNumber;
		}
		public String getOwnerName() {
			return ownerName;
		}
		public void setOwnerName(String ownerName) {
			this.ownerName = ownerName;
		}
		public String getVehicleType() {
			return vehicleType;
		}
		public void setVehicleType(String vehicleType) {
			this.vehicleType = vehicleType;
		}
		
}
/*  
  
  vehicleNumber → Vehicle number
ownerName     → Owner name
vehicleType   → Car/Bike/etc.

private       → Data hiding
getter        → Get data
setter        → Set/update data
this          → Current object
toString()    → Object information display
	
 */