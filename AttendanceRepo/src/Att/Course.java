package Att;

class Course {
    int courseId;
    String courseName;

    Course(int courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Course))
            return false;

        Course c = (Course) obj;

        return courseId == c.courseId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(courseId);
    }
}