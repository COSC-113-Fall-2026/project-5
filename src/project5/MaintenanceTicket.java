public class MaintenanceTicket {
    private String ticketId;
    private String userId;
    private String classroomId;
    private String equipmentId;
    private String category;
    private String description;
    private String priority;
    private String status;
    private String assignedStaffId;
    private String repairNotes;

    public MaintenanceTicket(String ticketId, String userId,
                             String classroomId, String equipmentId,
                             String category, String description,
                             String priority) {
        this.ticketId = ticketId;
        this.userId = userId;
        this.classroomId = classroomId;
        this.equipmentId = equipmentId;
        this.category = category;
        this.description = description;
        this.priority = priority;
        this.status = "Pending";
        this.assignedStaffId = "Not Assigned";
        this.repairNotes = "No repair notes yet";
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getUserId() {
        return userId;
    }

    public String getClassroomId() {
        return classroomId;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public String getCategory() {
        return category;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public String getAssignedStaffId() {
        return assignedStaffId;
    }

    public void assignStaff(String staffId, String status) {
        this.assignedStaffId = staffId;
        this.status = status;
    }

    public void resolve(String notes) {
        this.repairNotes = notes;
        this.status = "Resolved";
    }

    @Override
    public String toString() {
        return "\nTicket ID: " + ticketId +
               "\nSubmitted By: " + userId +
               "\nClassroom ID: " + classroomId +
               "\nEquipment ID: " + equipmentId +
               "\nCategory: " + category +
               "\nDescription: " + description +
               "\nPriority: " + priority +
               "\nStatus: " + status +
               "\nAssigned Staff: " + assignedStaffId +
               "\nRepair Notes: " + repairNotes +
               "\n------------------------------";
    }
}
