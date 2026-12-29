

package Att;

import java.util.HashMap;

public class main {
    public static void main(String[] args) {

        HashMap<Learner, String> learners = new HashMap<>();

        Learner l1 = new Learner(101, "Asha");
        Learner l2 = new Learner(101, "Asha");

        learners.put(l1, "Present");

        System.out.println(learners.get(l2));

        HashMap<Course, String> courses = new HashMap<>();

        Course c1 = new Course(1, "Java");
        Course c2 = new Course(1, "Java");

        courses.put(c1, "Completed");

        System.out.println(courses.get(c2));
    }
}