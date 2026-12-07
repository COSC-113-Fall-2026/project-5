package project5;

public abstract class EquipmentItem {

    protected String equipmentId;
    protected String equipmentName;
    protected String category;
    protected int quantity;
    protected String classroomId;

    public EquipmentItem(String equipmentId, String equipmentName,
                         String category, int quantity,
                         String classroomId) {
        this.equipmentId = equipmentId;
        this.equipmentName = equipmentName;
        this.category = category;
        this.quantity = quantity;
        this.classroomId = classroomId;
    }

    public abstract boolean isAvailable();

    public abstract void displayDetails();

    public String getEquipmentId() {
        return equipmentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public String getClassroomId() {
        return classroomId;
    }
}
