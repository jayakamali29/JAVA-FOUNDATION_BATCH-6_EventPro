package Att;

class Learner {
    int learnerId;
    String learnerName;

    Learner(int learnerId, String learnerName) {
        this.learnerId = learnerId;
        this.learnerName = learnerName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Learner))
            return false;

        Learner l = (Learner) obj;

        return learnerId == l.learnerId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(learnerId);
    }
}
