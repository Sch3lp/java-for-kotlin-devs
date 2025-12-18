package be.swsb.coderetreat.javarover.obstacledetection;

import be.swsb.coderetreat.javarover.JPosition;
import org.jspecify.annotations.Nullable;

import java.util.Random;

public class JRandomScanner implements JScanner {
    private final Random random;

    public JRandomScanner(Random random) {
        this.random = random;
    }

    public JRandomScanner() {
        this(new Random());
    }

    public @Nullable JObstacle scan(JPosition position) {
        return switch(random.nextInt(1, 20)) {
            case 1 -> JObstacle.Crater;
            case 2 -> JObstacle.Martian;
            default -> null;
        };
    }
}
