package project;

public class Room {
	
	 private String roomNumber;
	    private String type;
	    private int capacity;
	    private int occupied;
	    private double monthlyRent;
	    
	    
	    
		public String getRoomNumber() {
			return roomNumber;
		}
		public void setRoomNumber(String roomNumber) {
			this.roomNumber = roomNumber;
		}
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		public int getCapacity() {
			return capacity;
		}
		public void setCapacity(int capacity) {
			this.capacity = capacity;
		}
		public int getOccupied() {
			return occupied;
		}
		public void setOccupied(int occupied) {
			this.occupied = occupied;
		}
		public double getMonthlyRent() {
			return monthlyRent;
		}
		public void setMonthlyRent(double monthlyRent) {
			this.monthlyRent = monthlyRent;
		}
		
		public Room(String roomNumber, String type, int capacity, int occupied, double monthlyRent) {
			super();
			this.roomNumber = roomNumber;
			this.type = type;
			this.capacity = capacity;
			this.occupied = occupied;
			this.monthlyRent = monthlyRent;
		}
		
		@Override
		public String toString() {
			return "Room [roomNumber=" + roomNumber + ", type=" + type + ", capacity=" + capacity + ", occupied="
					+ occupied + ", monthlyRent=" + monthlyRent + "]";
		}

}
