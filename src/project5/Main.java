

import java.io.*;
import java.util.Scanner;

abstract class User {
    private String id;
    private String username;
    private String password;
    private String name;

    public User() {
        this.id = "";
        this.username = "";
        this.password = "";
        this.name = "";
    }

    public User(String id, String username, String password, String name) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
    }

    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getName() { return name; }

    public abstract void showMenu();
}

class Admin extends User {
    public Admin() { super(); }
    public Admin(String id, String u, String p, String n) { super(id, u, p, n); }

    @Override
    public void showMenu() {
        System.out.println("\n--- ADMIN MENU ---");
        System.out.println("1. View Classrooms");
        System.out.println("2. Add Classroom");
        System.out.println("3. View Equipment");
        System.out.println("4. Add Equipment");
        System.out.println("5. Summary Report");
        System.out.println("0. Logout");
    }
}

class CampusMember extends User {
    public CampusMember() { super(); }
    public CampusMember(String id, String u, String p, String n) { super(id, u, p, n); }

    @Override
    public void showMenu() {
        System.out.println("\n--- STUDENT / FACULTY MENU ---");
        System.out.println("1. Search Classroom");
        System.out.println("2. Submit Maintenance Request");
        System.out.println("3. View All Requests");
        System.out.println("0. Logout");
    }
}

class FacilitiesStaff extends User {
    public FacilitiesStaff() { super(); }
    public FacilitiesStaff(String id, String u, String p, String n) { super(id, u, p, n); }

    @Override
    public void showMenu() {
        System.out.println("\n--- FACILITIES STAFF MENU ---");
        System.out.println("1. View All Requests");
        System.out.println("2. Update Request Status");
        System.out.println("3. Summary Report");
        System.out.println("0. Logout");
    }
}

class Classroom {
    private String id;
    private String building;
    private String room;
    private String type;
    private int capacity;

    public Classroom() {
        this.id = "";
        this.building = "";
        this.room = "";
        this.type = "";
        this.capacity = 0;
    }

    public Classroom(String id, String building, String room, String type, int capacity) {
        this.id = id;
        this.building = building;
        this.room = room;
        this.type = type;
        this.capacity = capacity;
    }

    public String getId() { return id; }
    public String getBuilding() { return building; }

    public String toFile() {
        return id + "|" + building + "|" + room + "|" + type + "|" + capacity;
    }

    @Override
    public String toString() {
        return id + " - " + building + " Rm " + room + " (" + type + ", Cap: " + capacity + ")";
    }
}

class EquipmentItem {
    private String id;
    private String name;
    private String condition;
    private String roomId;
    private int qty;

    public EquipmentItem() {
        this.id = "";
        this.name = "";
        this.qty = 0;
        this.condition = "";
        this.roomId = "";
    }

    public EquipmentItem(String id, String name, int qty, String condition, String roomId) {
        this.id = id;
        this.name = name;
        this.qty = qty;
        this.condition = condition;
        this.roomId = roomId;
    }

    public String getId() { return id; }

    public String toFile() {
        return id + "|" + name + "|" + qty + "|" + condition + "|" + roomId;
    }

    @Override
    public String toString() {
        return id + " - " + name + " (Qty: " + qty + ", Condition: " + condition + ", Room: " + roomId + ")";
    }
}

class MaintenanceRequest {
    private String ticketId;
    private String roomId;
    private String eqId;
    private String issue;
    private String status;
    private String assignedTo;

    public MaintenanceRequest() {
        this.ticketId = "";
        this.roomId = "";
        this.eqId = "";
        this.issue = "";
        this.status = "Pending";
        this.assignedTo = "Unassigned";
    }

    public MaintenanceRequest(String ticketId, String roomId, String eqId, String issue, String status, String assignedTo) {
        this.ticketId = ticketId;
        this.roomId = roomId;
        this.eqId = eqId;
        this.issue = issue;
        this.status = status;
        this.assignedTo = assignedTo;
    }

    public String getTicketId() { return ticketId; }
    public void setStatus(String status) { this.status = status; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }

    public String toFile() {
        return ticketId + "|" + roomId + "|" + eqId + "|" + issue + "|" + status + "|" + assignedTo;
    }

    @Override
    public String toString() {
        return "[" + ticketId + "] Room: " + roomId + " | Equip: " + eqId + " | Issue: " + issue + " | Status: " + status + " | Tech: " + assignedTo;
    }
}

class SystemManager {
    private User[] users = new User[50];
    private Classroom[] rooms = new Classroom[50];
    private EquipmentItem[] equip = new EquipmentItem[50];
    private MaintenanceRequest[] tickets = new MaintenanceRequest[50];
    private int uCount = 0, rCount = 0, eCount = 0, tCount = 0;

    public SystemManager() {
        initSampleFilesIfMissing();
        loadFiles();
    }

    private void initSampleFilesIfMissing() {
        try {
            if (!new File("users.txt").exists()) {
                PrintWriter pw = new PrintWriter(new FileWriter("users.txt"));
                pw.println("ADMIN|U1|admin|123|Admin User");
                pw.println("STAFF|U2|staff|123|Mike Tech");
                pw.println("MEMBER|U3|student|123|Jordan Student");
                pw.close();
            }
            if (!new File("classrooms.txt").exists()) {
                PrintWriter pw = new PrintWriter(new FileWriter("classrooms.txt"));
                pw.println("CR101|Science Hall|101|Lecture|100");
                pw.println("CR202|Tech Building|202|Lab|30");
                pw.close();
            }
            if (!new File("equipment.txt").exists()) {
                PrintWriter pw = new PrintWriter(new FileWriter("equipment.txt"));
                pw.println("EQ1|Projector|1|Good|CR101");
                pw.println("EQ2|Lab Computers|30|Needs Repair|CR202");
                pw.close();
            }
            if (!new File("maintenance-requests.txt").exists()) {
                PrintWriter pw = new PrintWriter(new FileWriter("maintenance-requests.txt"));
                pw.println("TKT1|CR202|EQ2|Computers won't turn on|Pending|Unassigned");
                pw.close();
            }
        } catch (IOException e) {
            System.out.println("Error initializing files: " + e.getMessage());
        }
    }

    private void loadFiles() {
        try (BufferedReader br = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length < 5) continue;
                if (p[0].equals("ADMIN")) users[uCount++] = new Admin(p[1], p[2], p[3], p[4]);
                else if (p[0].equals("STAFF")) users[uCount++] = new FacilitiesStaff(p[1], p[2], p[3], p[4]);
                else users[uCount++] = new CampusMember(p[1], p[2], p[3], p[4]);
            }
        } catch (Exception e) {
            System.out.println("Error loading users.txt");
        }

        try (BufferedReader br = new BufferedReader(new FileReader("classrooms.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length >= 5) rooms[rCount++] = new Classroom(p[0], p[1], p[2], p[3], Integer.parseInt(p[4]));
            }
        } catch (Exception e) {
            System.out.println("Error loading classrooms.txt");
        }

        try (BufferedReader br = new BufferedReader(new FileReader("equipment.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length >= 5) equip[eCount++] = new EquipmentItem(p[0], p[1], Integer.parseInt(p[2]), p[3], p[4]);
            }
        } catch (Exception e) {
            System.out.println("Error loading equipment.txt");
        }

        try (BufferedReader br = new BufferedReader(new FileReader("maintenance-requests.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length >= 6) tickets[tCount++] = new MaintenanceRequest(p[0], p[1], p[2], p[3], p[4], p[5]);
            }
        } catch (Exception e) {
            System.out.println("Error loading maintenance-requests.txt");
        }
    }

    public User login(String u, String p) {
        for (int i = 0; i < uCount; i++) {
            if (users[i].getUsername().equalsIgnoreCase(u) && users[i].getPassword().equals(p)) return users[i];
        }
        return null;
    }

    public void searchRoom(String id) {
        for (int i = 0; i < rCount; i++) {
            if (rooms[i].getId().equalsIgnoreCase(id)) {
                System.out.println(rooms[i]);
                return;
            }
        }
        System.out.println("Room not found.");
    }

    public void searchRoom(String building, boolean byBuilding) {
        for (int i = 0; i < rCount; i++) {
            if (rooms[i].getBuilding().toLowerCase().contains(building.toLowerCase())) {
                System.out.println(rooms[i]);
            }
        }
    }

    public void viewRooms() {
        for (int i = 0; i < rCount; i++) System.out.println(rooms[i]);
    }

    public void viewEquip() {
        for (int i = 0; i < eCount; i++) System.out.println(equip[i]);
    }

    public void viewTickets() {
        for (int i = 0; i < tCount; i++) System.out.println(tickets[i]);
    }

    public void addRoom(String id, String b, String r, String t, int cap) {
        for (int i = 0; i < rCount; i++) {
            if (rooms[i].getId().equalsIgnoreCase(id)) {
                System.out.println("Duplicate Room ID!");
                return;
            }
        }
        rooms[rCount++] = new Classroom(id, b, r, t, cap);
        save("classrooms.txt");
        System.out.println("Classroom saved!");
    }

    public void addEquip(String id, String name, int qty, String cond, String rId) {
        for (int i = 0; i < eCount; i++) {
            if (equip[i].getId().equalsIgnoreCase(id)) {
                System.out.println("Duplicate Equipment ID!");
                return;
            }
        }
        equip[eCount++] = new EquipmentItem(id, name, qty, cond, rId);
        save("equipment.txt");
        System.out.println("Equipment saved!");
    }

    public void addTicket(String rId, String eId, String issue) {
        String tId = "TKT" + (tCount + 1);
        tickets[tCount++] = new MaintenanceRequest(tId, rId, eId, issue, "Pending", "Unassigned");
        save("maintenance-requests.txt");
        System.out.println("Created Ticket: " + tId);
    }

    public void updateTicket(String tId, String tech, String status) {
        for (int i = 0; i < tCount; i++) {
            if (tickets[i].getTicketId().equalsIgnoreCase(tId)) {
                tickets[i].setAssignedTo(tech);
                tickets[i].setStatus(status);
                save("maintenance-requests.txt");
                System.out.println("Ticket updated!");
                return;
            }
        }
        System.out.println("Ticket not found.");
    }

    public void printReport() {
        System.out.println("\n=== SUMMARY REPORT ===");
        System.out.println("Total Classrooms: " + rCount + " | Total Equipment: " + eCount + " | Total Tickets: " + tCount);
    }

    private void save(String file) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            if (file.equals("classrooms.txt")) for (int i = 0; i < rCount; i++) pw.println(rooms[i].toFile());
            if (file.equals("equipment.txt")) for (int i = 0; i < eCount; i++) pw.println(equip[i].toFile());
            if (file.equals("maintenance-requests.txt")) for (int i = 0; i < tCount; i++) pw.println(tickets[i].toFile());
        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        SystemManager sys = new SystemManager();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CLASSROOM INVENTORY & FACILITIES SYSTEM ===");
        System.out.println("Logins -> admin/123 | student/123 | staff/123");

        while (true) {
            System.out.print("\nUsername (or 'exit'): ");
            String u = sc.nextLine().trim();
            if (u.equalsIgnoreCase("exit")) break;
            System.out.print("Password: ");
            String p = sc.nextLine().trim();

            User user = sys.login(u, p);
            if (user == null) {
                System.out.println("Invalid login.");
                continue;
            }

            while (true) {
                user.showMenu();
                System.out.print("Choice: ");
                String c = sc.nextLine().trim();
                if (c.equals("0")) break;

                try {
                    if (user instanceof Admin) {
                        if (c.equals("1")) sys.viewRooms();
                        else if (c.equals("2")) {
                            System.out.print("Room ID: "); String id = sc.nextLine().trim();
                            System.out.print("Building: "); String b = sc.nextLine().trim();
                            System.out.print("Room Number: "); String r = sc.nextLine().trim();
                            System.out.print("Type: "); String t = sc.nextLine().trim();
                            System.out.print("Capacity: "); int cap = Integer.parseInt(sc.nextLine().trim());
                            sys.addRoom(id, b, r, t, cap);
                        } else if (c.equals("3")) sys.viewEquip();
                        else if (c.equals("4")) {
                            System.out.print("Equip ID: "); String id = sc.nextLine().trim();
                            System.out.print("Name: "); String name = sc.nextLine().trim();
                            System.out.print("Quantity: "); int qty = Integer.parseInt(sc.nextLine().trim());
                            System.out.print("Condition: "); String cond = sc.nextLine().trim();
                            System.out.print("Room ID: "); String rId = sc.nextLine().trim();
                            sys.addEquip(id, name, qty, cond, rId);
                        } else if (c.equals("5")) sys.printReport();
                    } else if (user instanceof FacilitiesStaff) {
                        if (c.equals("1")) sys.viewTickets();
                        else if (c.equals("2")) {
                            System.out.print("Ticket ID: "); String tid = sc.nextLine().trim();
                            System.out.print("New Status (In Progress / Resolved): "); String st = sc.nextLine().trim();
                            sys.updateTicket(tid, user.getName(), st);
                        } else if (c.equals("3")) sys.printReport();
                    } else {
                        if (c.equals("1")) {
                            System.out.print("Enter Room ID (e.g., CR101): ");
                            sys.searchRoom(sc.nextLine().trim());
                        } else if (c.equals("2")) {
                            System.out.print("Room ID: "); String r = sc.nextLine().trim();
                            System.out.print("Equip ID: "); String eq = sc.nextLine().trim();
                            System.out.print("Issue Description: "); String iss = sc.nextLine().trim();
                            sys.addTicket(r, eq, iss);
                        } else if (c.equals("3")) sys.viewTickets();
                    }
                } catch (Exception e) {
                    System.out.println("Invalid input. Please try again.");
                }
            }
        }
        sc.close();
        System.out.println("Goodbye!");
    }
}
