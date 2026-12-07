
public class FacultyMember extends User {

    public FacultyMember(String id, String username,
                         String password, String name) {
        super(id, username, password, name);
    }

    @Override
    public void displayMenu() {
        System.out.println("\n========== FACULTY MEMBER MENU ==========");
        System.out.println("1. Search Classroom");
        System.out.println("2. View Classroom Facilities");
        System.out.println("3. Submit Maintenance Request");
        System.out.println("4. Track My Maintenance Requests");
        System.out.println("0. Logout");
        System.out.println("=========================================");
    }
}
