
package project5;

public class Equipment extends EquipmentItem {

    private String equipmentId;
    private String equipmentName;
    private String category;
    private int quantity;
    private String classroomId;
    private String availability;
    private String condition;

    public Equipment(String equipmentId, String equipmentName, String category, int quantity, String classroomId) {

        this.equipmentId = equipmentId;
        this.equipmentName = equipmentName;
        this.category = category;
        this.quantity = quantity;
        this.classroomId = classroomId;

        this.availability = "Available";
        this.condition = "Working";
    }

    @Override
    public boolean isAvailable() {
        return availability.equalsIgnoreCase("Available")
                && condition.equalsIgnoreCase("Working")
                && quantity > 0;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getClassroomId() {
        return classroomId;
    }

    public String getAvailability() {
        return availability;
    }

    public String getCondition() {
        return condition;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    @Override
    public String toString() {
        return "\nEquipment ID: " + equipmentId
                + "\nEquipment Name: " + equipmentName
                + "\nCategory: " + category
                + "\nQuantity: " + quantity
                + "\nClassroom: " + classroomId
                + "\nAvailability: " + availability
                + "\nCondition: " + condition
                + "\nCurrently Available: " + isAvailable()
                + "\n-----------------------------";
    }
}
