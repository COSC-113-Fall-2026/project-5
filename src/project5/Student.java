
public class Student extends User {

    public Student(String id, String username,
                   String password, String name) {
        super(id, username, password, name);
    }

    @Override
    public void displayMenu() {
        System.out.println("\n============== STUDENT MENU =============");
        System.out.println("1. Search Classroom");
        System.out.println("2. View Classroom Facilities");
        System.out.println("3. Report Damaged Equipment");
        System.out.println("4. Track My Maintenance Requests");
        System.out.println("0. Logout");
        System.out.println("=========================================");
    }
}
