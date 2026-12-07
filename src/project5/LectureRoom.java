package project5;

public class LectureRoom extends Classroom {

    public LectureRoom(String classroomId, String buildingName,
                       String roomNumber, int seatingCapacity) {
        super(classroomId, buildingName, roomNumber,
              "Lecture", seatingCapacity);
    }

    @Override
    public void displayClassroomType() {
        System.out.println("Classroom ID: " + getClassroomId());
        System.out.println("Building: " + getBuildingName());
        System.out.println("Room Number: " + getRoomNumber());
        System.out.println("Room Type: " + getRoomType());
        System.out.println("Capacity: " + getSeatingCapacity());
    }
}
