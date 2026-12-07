
public class FacilitiesStaff extends User {

    public FacilitiesStaff(String id, String username,
                           String password, String name) {
        super(id, username, password, name);
    }

    @Override
    public void displayMenu() {
        System.out.println("\n===== FACILITIES STAFF MENU =====");
        System.out.println("1. View All Maintenance Tickets");
        System.out.println("2. Assign Staff / Update Status");
        System.out.println("3. Resolve Maintenance Ticket");
        System.out.println("4. View Classroom Maintenance History");
        System.out.println("5. Generate Reports");
        System.out.println("0. Logout");
    }
}
