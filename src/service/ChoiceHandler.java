package service;

import java.util.HashMap;
import java.util.Map;

public class ChoiceHandler {


    private final Map<Integer, Runnable> actions = new HashMap<>();

    public void initActions(HotelService hotelService) {
        actions.put(1, hotelService::bookRooms);
        actions.put(2, hotelService::displayAllRooms);
        actions.put(3, hotelService::displayAvailableRooms);
        actions.put(4, hotelService::displayAllBookings);
        actions.put(5, hotelService::displayWaitListGuests);
        actions.put(6, hotelService::cancelBooking);
        actions.put(7, hotelService::checkOut);
        actions.put(8, () -> {
            System.out.println("Thanks for using our hotelService, Have a great day!");
            System.exit(0);
        });
    }

    public void applyChoice(Integer choice,HotelService hotelService){
        initActions(hotelService);
        Runnable action = actions.get(choice);

        if (action != null) {
            action.run();
        } else {
            System.out.println("Invalid input! Please enter a number between 1 and 8");
        }
    }
}
