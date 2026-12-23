package attendance;

import java.util.Objects;

public class Learner {

    private String learnerId;
    private String name;

    public Learner(String learnerId, String name) {
        this.learnerId = learnerId;
        this.name = name;
    }

    public String getLearnerId() {
        return learnerId;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Learner))
            return false;

        Learner other = (Learner) obj;

        return Objects.equals(learnerId, other.learnerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(learnerId);
    }
}