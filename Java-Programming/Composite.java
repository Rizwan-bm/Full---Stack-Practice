public class Composite {

	public static void main(String[] args) {
		Hotel obj = new Hotel("FIVESTAR ");
		obj.dis();
	}

}

class Room {
	public void display() {
		System.out.println("room Is available");
	}
}

class Hotel {
	String hotelName;
	Room room;

	public Hotel(String hotelName) {
		this.hotelName = hotelName;
		this.room = new Room();
	}

	public void dis() {
		System.out.println(hotelName + "available");
		room.display();
	}
}