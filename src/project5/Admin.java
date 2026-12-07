
public class Admin extends User {

    public Admin(String id, String username,
                 String password, String name) {
        super(id, username, password, name);
    }

    @Override
    public void displayMenu() {
        System.out.println("\n===== ADMIN MENU =====");
        System.out.println("1. Add Classroom");
        System.out.println("2. View All Classrooms");
        System.out.println("3. Update Classroom");
        System.out.println("4. Register Equipment");
        System.out.println("5. View All Equipment");
        System.out.println("6. Generate Reports");
        System.out.println("0. Logout");
    }
}
