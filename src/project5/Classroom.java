package project5;
  
public abstract class Classroom {

    private String classroomId;
    private String buildingName;
    private String roomNumber;
    private String roomType;
    private int seatingCapacity;

    public Classroom(String classroomId, String buildingName, String roomNumber, String roomType,nt seatingCapacity) {

        this.classroomId = classroomId;
        this.buildingName = buildingName;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.seatingCapacity = seatingCapacity;
    }

    // Getters
    public String getClassroomId() {
        return classroomId;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    // Update classroom details
    public void updateDetails(String roomType, int capacity) {
        this.roomType = roomType;
        this.seatingCapacity = capacity;
    }

    // Abstract method
    public abstract void displayClassroomType();

    @Override
    public String toString() {
        return "Classroom ID: " + classroomId +
               "\nBuilding: " + buildingName +
               "\nRoom Number: " + roomNumber +
               "\nRoom Type: " + roomType +
               "\nSeating Capacity: " + seatingCapacity;
    }
}

