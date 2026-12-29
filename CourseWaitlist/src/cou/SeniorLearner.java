package cou;

public class SeniorLearner extends Learner implements Comparable<SeniorLearner> {

    public SeniorLearner(int id, String name, String course,
                         int score, int seniority,
                         java.time.LocalDateTime time) {

        super(id, name, course, score, seniority, time);
    }

    @Override
    public int compareTo(SeniorLearner other) {
        return Integer.compare(other.score, this.score);
    }
}