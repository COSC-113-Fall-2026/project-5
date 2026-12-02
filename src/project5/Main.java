import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SystemManager manager = new SystemManager();
        Scanner sc = new Scanner(System.in);

        System.out.println("============================================================");
        System.out.println("  CLASSROOM INVENTORY & FACILITIES MAINTENANCE SYSTEM");
        System.out.println("============================================================");

        while (true) {
            System.out.print("\nUsername (or type 'exit' to quit): ");
            String username = sc.nextLine().trim();
            if (username.equalsIgnoreCase("exit")) {
                System.out.println("Exiting system. Goodbye!");
                break;
            }

            System.out.print("Password: ");
            String password = sc.nextLine().trim();

            // Polymorphism: Parent class User reference holds Admin, CampusMember, or FacilitiesStaff
            User currentUser = manager.login(username, password);
            if (currentUser == null) {
                System.out.println("Invalid credentials. Please try again.");
                continue;
            }

            System.out.println("\nWelcome, " + currentUser);
            boolean loggedIn = true;

            while (loggedIn) {
                currentUser.displayMenu(); // Dynamic method dispatch
                System.out.print("Select option: ");
                String choice = sc.nextLine().trim();

                if (currentUser instanceof Admin) {
                    loggedIn = handleAdminChoice(choice, manager, sc);
                } else if (currentUser instanceof FacilitiesStaff) {
                    loggedIn = handleStaffChoice(choice, (FacilitiesStaff) currentUser, manager, sc);
                } else {
                    loggedIn = handleMemberChoice(choice, currentUser, manager, sc);
                }
            }
        }
        sc.close();
    }

    private static boolean handleAdminChoice(String choice, SystemManager manager, Scanner sc) {
        try {
            switch (choice) {
                case "1":
                    System.out.print("Classroom ID (e.g., BIO-102): ");
                    String id = sc.nextLine().trim();
                    System.out.print("Building Name: ");
                    String bldg = sc.nextLine().trim();
                    System.out.print("Room Number: ");
                    String room = sc.nextLine().trim();
                    System.out.print("Room Type (Lecture/Lab/Seminar): ");
                    String type = sc.nextLine().trim();
                    System.out.print("Seating Capacity: ");
                    int cap = Integer.parseInt(sc.nextLine().trim());
                    manager.addClassroom(id, bldg, room, type, cap);
                    break;
                case "2":
                    manager.viewAllClassrooms();
                    break;
                case "3":
                    System.out.print("Classroom ID to update: ");
                    String uId = sc.nextLine().trim();
                    System.out.print("New Room Type: ");
                    String nType = sc.nextLine().trim();
                    System.out.print("New Seating Capacity: ");
                    int nCap = Integer.parseInt(sc.nextLine().trim());
                    manager.updateClassroom(uId, nType, nCap);
                    break;
                case "4":
                    System.out.print("Equipment ID (e.g., EQ-505): ");
                    String eqId = sc.nextLine().trim();
                    System.out.print("Equipment Name: ");
                    String eqName = sc.nextLine().trim();
                    System.out.print("Category (Projector/Smart Board/Lab Computer/Monitor/Chairs): ");
                    String cat = sc.nextLine().trim();
                    System.out.print("Quantity: ");
                    int qty = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Assigned Classroom ID: ");
                    String cId = sc.nextLine().trim();
                    manager.registerEquipment(eqId, eqName, cat, qty, cId);
                    break;
                case "5":
                    manager.viewAllEquipment();
                    break;
                case "6":
                    manager.generateReports();
                    break;
                case "0":
                    return false;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input. Operation cancelled.");
        }
        return true;
    }

    private static boolean handleMemberChoice(String choice, User user, SystemManager manager, Scanner sc) {
        switch (choice) {
            case "1":
                System.out.print("Search by (1) Classroom ID or (2) Building & Capacity? ");
                String mode = sc.nextLine().trim();
                if (mode.equals("1")) {
                    System.out.print("Enter Classroom ID: ");
                    manager.searchClassroom(sc.nextLine().trim());
                } else {
                    System.out.print("Enter Building Name: ");
                    String b = sc.nextLine().trim();
                    System.out.print("Minimum Capacity: ");
                    try {
                        int cap = Integer.parseInt(sc.nextLine().trim());
                        manager.searchClassroom(b, cap);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid capacity number.");
                    }
                }
                break;
            case "2":
                System.out.print("Enter Classroom ID: ");
                manager.viewClassroomDetails(sc.nextLine().trim());
                break;
            case "3":
                System.out.print("Classroom ID: ");
                String cId = sc.nextLine().trim();
                System.out.print("Equipment ID (or 'NONE' if general room issue): ");
                String eId = sc.nextLine().trim();
                System.out.print("Problem Category (Hardware/Furniture/Electrical/Network): ");
                String cat = sc.nextLine().trim();
                System.out.print("Problem Description: ");
                String desc = sc.nextLine().trim();
                System.out.print("Priority (Low/Medium/High): ");
                String prio = sc.nextLine().trim();
                manager.submitTicket(user.getUserId(), cId, eId, cat, desc, prio);
                break;
            case "4":
                manager.viewUserTickets(user.getUserId());
                break;
            case "0":
                return false;
            default:
                System.out.println("Invalid option.");
        }
        return true;
    }

    private static boolean handleStaffChoice(String choice, FacilitiesStaff staff, SystemManager manager, Scanner sc) {
        switch (choice) {
            case "1":
                manager.viewAllTickets();
                break;
            case "2":
                System.out.print("Ticket ID: ");
                String tId = sc.nextLine().trim();
                System.out.print("Assign Staff ID (e.g., " + staff.getUserId() + "): ");
                String sId = sc.nextLine().trim();
                System.out.print("New Status (Pending / In Progress / Resolved): ");
                String status = sc.nextLine().trim();
                manager.assignAndUpdateTicket(tId, sId, status);
                break;
            case "3":
                System.out.print("Ticket ID to resolve: ");
                String rId = sc.nextLine().trim();
                System.out.print("Completed Repair / Replacement Notes: ");
                String notes = sc.nextLine().trim();
                System.out.print("Mark associated equipment as Working/Available? (yes/no): ");
                boolean fixed = sc.nextLine().trim().equalsIgnoreCase("yes");
                manager.resolveTicket(rId, notes, fixed);
                break;
            case "4":
                System.out.print("Enter Classroom ID: ");
                manager.viewClassroomHistory(sc.nextLine().trim());
                break;
            case "5":
                manager.generateReports();
                break;
            case "0":
                return false;
            default:
                System.out.println("Invalid option.");
        }
        return true;
    }
}
