import java.util.HashMap;
import java.util.Map;

// 1. Custom checked exceptions for domain errors
class InvalidRoomException extends Exception {
    public InvalidRoomException(String message) {
        super(message);
    }
}

class RoomUnavailableException extends Exception {
    public RoomUnavailableException(String message) {
        super(message);
    }
}

class HotelBookingService {
    private final Map<Integer, Boolean> rooms = new HashMap<>();

    public HotelBookingService() {
        rooms.put(101, true);  // true = available
        rooms.put(102, false); // false = already booked
        rooms.put(103, true);
    }

    public void bookRoom(int roomNumber, String guestName)
            throws InvalidRoomException, RoomUnavailableException {

        if (guestName == null || guestName.isBlank()) {
            throw new IllegalArgumentException("Guest name cannot be null or blank.");
        }

        if (!rooms.containsKey(roomNumber)) {
            throw new InvalidRoomException("Room " + roomNumber + " does not exist.");
        }

        if (!rooms.get(roomNumber)) {
            throw new RoomUnavailableException("Room " + roomNumber + " is already booked.");
        }

        rooms.put(roomNumber, false);
        System.out.println("Booked room " + roomNumber + " for " + guestName + ".");
    }
}

class ExceptionDemo {

    public static void main(String[] args) {
        HotelBookingService service = new HotelBookingService();

        // Case 1: Valid booking
        tryBook(service, 101, "Nimal");

        // Case 2: Already booked (RoomUnavailableException)
        tryBook(service, 102, "Kasun");

        // Case 3: Non-existent room (InvalidRoomException)
        tryBook(service, 999, "Amaya");

        // Case 4: Invalid guest input (unchecked IllegalArgumentException)
        tryBook(service, 103, null);
    }

    private static void tryBook(HotelBookingService service, int roomNumber, String guestName) {
        try {
            service.bookRoom(roomNumber, guestName);
        } catch (InvalidRoomException | RoomUnavailableException e) {
            System.out.println("Booking failed: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Input error: " + e.getMessage());
        } finally {
            System.out.println("Audit log recorded for room " + roomNumber + ".\n");
        }
    }
}