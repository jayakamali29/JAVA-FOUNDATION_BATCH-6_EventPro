package cou;

public class Course {

    String courseName;
    int capacity;

    public Course(String courseName, int capacity) {
        this.courseName = courseName;
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return courseName + " - Capacity: " + capacity;
    }
}