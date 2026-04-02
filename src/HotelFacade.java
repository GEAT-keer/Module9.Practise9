public class HotelFacade {
    private RoomBookingSystem roomSystem;
    private RestaurantSystem restaurant;
    private EventManagementSystem eventSystem;
    private CleaningService cleaning;
    private TaxiService taxi;

    public HotelFacade(RoomBookingSystem roomSystem, RestaurantSystem restaurant, EventManagementSystem eventSystem, CleaningService cleaning, TaxiService taxi) {
        this.roomSystem = roomSystem;
        this.restaurant = restaurant;
        this.eventSystem = eventSystem;
        this.cleaning = cleaning;
        this.taxi = taxi;
    }

    public void bookRoomWithServices() {
        roomSystem.checkAvailability();
        roomSystem.bookRoom();
        restaurant.orderFood();
        cleaning.scheduleCleaning();
    }

    public void organizeEvent() {
        eventSystem.bookHall();
        eventSystem.orderEquipment();
        roomSystem.bookRoom();
    }

    public void bookRestaurantWithTaxi() {
        restaurant.bookTable();
        taxi.callTaxi();
    }

    public void cancelRoom() {
        roomSystem.cancelBooking();
    }

    public void requestCleaning() {
        cleaning.performCleaning();
    }
}
