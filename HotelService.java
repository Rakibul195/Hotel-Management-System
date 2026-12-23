
package service;

import java.util.ArrayList;
import model.Guest;

public class HotelService {

    private ArrayList<Guest> guests = new ArrayList<>();

    public boolean addGuest(Guest guest) {

        if (searchGuest(guest.getBookingId()) != null) {
            return false;
        }

        guests.add(guest);
        return true;
    }

    public ArrayList<Guest> getAllGuests() {
        return guests;
    }

    public Guest searchGuest(String id) {

        for (Guest g : guests) {

            if (g.getBookingId().equalsIgnoreCase(id)) {
                return g;
            }
        }

        return null;
    }

    public boolean updateGuest(String id, String name,
                               String email, String roomType,
                               int numberOfDays) {

        Guest g = searchGuest(id);

        if (g != null) {

            g.setName(name);
            g.setEmail(email);
            g.setRoomType(roomType);
            g.setNumberOfDays(numberOfDays);

            return true;
        }

        return false;
    }

    public boolean deleteGuest(String id) {

        Guest g = searchGuest(id);

        if (g != null) {

            guests.remove(g);
            return true;
        }

        return false;
    }
}
