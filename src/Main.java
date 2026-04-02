public class Main {
    public static void main(String[] args) {

// -- Facade --

        RoomBookingSystem room = new RoomBookingSystem();
        RestaurantSystem restaurant = new RestaurantSystem();
        EventManagementSystem event = new EventManagementSystem();
        CleaningService cleaning = new CleaningService();
        TaxiService taxi = new TaxiService();

        HotelFacade facade = new HotelFacade(room, restaurant, event, cleaning, taxi);

        facade.bookRoomWithServices();
        facade.organizeEvent();
        facade.bookRestaurantWithTaxi();

        facade.cancelRoom();
        facade.requestCleaning();

// -- Composite --

        Department company = new Department("Company");

        Department it = new Department("IT");
        Department hr = new Department("HR");

        Employee e1 = new Employee("Alice", "Developer", 1000);
        Employee e2 = new Employee("Bob", "Tester", 800);
        Contractor c1 = new Contractor("Tom", "Contractor", 500);

        Employee e3 = new Employee("Kate", "HR", 700);

        it.add(e1);
        it.add(e2);
        it.add(c1);

        hr.add(e3);

        company.add(it);
        company.add(hr);

        company.display("");

        System.out.println("Budget: " + company.getBudget());
        System.out.println("Employees: " + company.getEmployeeCount());

        e1.setSalary(1200);
        System.out.println("New Budget: " + company.getBudget());

        OrganizationComponent found = company.find("Alice");
        if (found != null) {
            found.display("");
        }

        System.out.println("All employees:");
        company.listEmployees();
    }
}
