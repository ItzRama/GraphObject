package ramadevs.graphObject.Data_Structure;

import java.util.Objects;

public class Pair {

    public int first;
    public int second;

    public Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pair p)) return false;
        return first == p.first && second == p.second;
    }

    @Override
    public int hashCode() {
        return Objects.hash(first, second);
    }
}