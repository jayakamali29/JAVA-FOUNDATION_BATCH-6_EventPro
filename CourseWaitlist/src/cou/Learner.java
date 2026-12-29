package cou;

import java.time.LocalDateTime;

public class Learner {

    int id;
    String name;
    String course;
    int score;
    int seniority;
    LocalDateTime registrationTime;

    public Learner(int id, String name, String course,
                   int score, int seniority,
                   LocalDateTime registrationTime) {

        this.id = id;
        this.name = name;
        this.course = course;
        this.score = score;
        this.seniority = seniority;
        this.registrationTime = registrationTime;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + course
                + " | Score: " + score
                + " | Seniority: " + seniority;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Learner)) return false;

        Learner l = (Learner) obj;
        return id == l.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}