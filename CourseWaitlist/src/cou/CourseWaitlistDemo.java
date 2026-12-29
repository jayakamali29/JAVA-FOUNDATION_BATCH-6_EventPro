package cou;
import java.util.*;
import java.time.LocalDateTime;

public class CourseWaitlistDemo {

    public static void main(String[] args) {

        // Sample learners
        Learner l1 = new Learner(101, "Asha", "Java", 90, 3,
                LocalDateTime.of(2026, 12, 1, 9, 0));

        Learner l2 = new Learner(102, "Ravi", "Python", 85, 1,
                LocalDateTime.of(2026, 12, 1, 8, 0));

        Learner l3 = new Learner(103, "Priya", "Java", 95, 2,
                LocalDateTime.of(2026, 12, 1, 10, 0));

        Learner l4 = new Learner(104, "John", "Python", 80, 4,
                LocalDateTime.of(2026, 12, 1, 7, 0));

        Learner l5 = new Learner(105, "Asha", "Java", 90, 3,
                LocalDateTime.of(2026, 12, 1, 9, 0));

        List<Learner> learners = new ArrayList<>(
                Arrays.asList(l1, l2, l3, l4, l5));

        // Q1: PriorityQueue
        System.out.println("===== Q1: PRIORITY QUEUE =====");

        PriorityQueue<Learner> waitlist = new PriorityQueue<>(
                Comparator.comparingInt((Learner l) -> l.seniority)
                        .reversed()
                        .thenComparing(l -> l.registrationTime));

        waitlist.addAll(learners);

        while (!waitlist.isEmpty()) {
            System.out.println("Promoted: " + waitlist.poll());
        }

        // Q2: HashSet
        System.out.println("\n===== Q2: HASHSET =====");

        HashSet<Learner> unique = new HashSet<>(learners);

        int removed = learners.size() - unique.size();

        System.out.println("Original registrations: " + learners.size());
        System.out.println("Unique registrations: " + unique.size());
        System.out.println("Duplicates removed: " + removed);

        // Q3: Comparable and Comparator
        System.out.println("\n===== Q3: SORTING =====");

        List<Learner> roster = new ArrayList<>(unique);

        roster.sort(
                Comparator.comparing((Learner l) -> l.course)
                        .thenComparing(Comparator.comparingInt(
                                (Learner l) -> l.score).reversed())
                        .thenComparing(l -> l.name)
        );

        roster.forEach(System.out::println);

        System.out.println("\nComparable: Defines natural ordering inside a class.");
        System.out.println("Comparator: Defines custom ordering outside a class.");

        // Q4: TreeSet
        System.out.println("\n===== Q4: TREESET =====");

        TreeSet<Learner> scoreSet = new TreeSet<>(
                Comparator.comparingInt((Learner l) -> l.score)
                        .reversed()
                        .thenComparingInt(l -> l.id));

        scoreSet.addAll(unique);

        scoreSet.forEach(System.out::println);

        // Wildcard method
        List<Course> courses = Arrays.asList(
                new Course("Java", 30),
                new Course("Python", 25),
                new Course("SQL", 20)
        );

        System.out.println("Total Course Capacity: "
                + calculateCapacity(courses));

        // Q5: Arrays and Collections
        System.out.println("\n===== Q5: UTILITY METHODS =====");

        int[] scores = {90, 85, 95, 80, 75};

        Arrays.sort(scores);
        System.out.println("Sorted: " + Arrays.toString(scores));

        int position = Arrays.binarySearch(scores, 90);
        System.out.println("Position of 90: " + position);

        Collections.reverse(roster);
        System.out.println("\nReversed roster:");
        roster.forEach(System.out::println);

        List<String> names = new ArrayList<>(
                Arrays.asList("Asha", "Ravi", "Priya"));

        List<String> readOnly = Collections.unmodifiableList(names);

        System.out.println("\nUnmodifiable List: " + readOnly);
    }

    // Wildcard method
    public static int calculateCapacity(List<? extends Course> courses) {

        int total = 0;

        for (Course c : courses) {
            total += c.getCapacity();
        }

        return total;
    }
}