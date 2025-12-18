package be.swsb.coderetreat.javarover;

public record JPosition(int x, int y) {
    public JPosition plus(JPosition vector) {
        return new JPosition(x + vector.x, y + vector.y);
    }
    public JPosition minus(JPosition vector) {
        return new JPosition(x - vector.x, y - vector.y);
    }
    public static JPosition at(int x, int y) {
        return new JPosition(x,y);
    }
}
