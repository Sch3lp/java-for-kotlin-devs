package be.swsb.coderetreat.javarover;

public enum JDirection {
    North(new JPosition(0, 1)),
    East(new JPosition(1, 0)),
    South(new JPosition(0, -1)),
    West(new JPosition(-1, 0));

    private final JPosition vector;

    JDirection(JPosition vector) {
        this.vector = vector;
    }

    public JPosition getVector() {
        return vector;
    }

    JDirection clockwise() {
        return switch (this) {
            case North -> East;
            case East -> South;
            case South -> West;
            case West -> North;
        };
    }

    JDirection counterClockwise() {
        return switch (this) {
            case North -> West;
            case West -> South;
            case South -> East;
            case East -> North;
        };
    }
}
