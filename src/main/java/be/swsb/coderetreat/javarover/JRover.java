package be.swsb.coderetreat.javarover;


import be.swsb.coderetreat.javarover.obstacledetection.JScanner;
import org.jspecify.annotations.Nullable;

import java.util.function.Supplier;

import static java.util.Arrays.stream;

public record JRover(
        JPosition at,
        JDirection facing,
        @Nullable JScanner scanner,
        boolean ignoringCommands
) {

    public JRover receiveCommands(JCommand ...commands) {
        return stream(commands).reduce(this, JRover::executeCommand, (l, r) -> l);
    }

    private JRover executeCommand(JCommand command) {
        return viaCircuitBreaker(() -> switch (command) {
            case Forwards -> withAt(at.plus(facing.getVector()));
            case Backwards -> withAt(at.minus(facing.getVector()));
            case Right -> withFacing(facing.clockwise());
            case Left -> withFacing(facing.counterClockwise());
        });
    }

    private JRover viaCircuitBreaker(Supplier<JRover> block) {
        if (ignoringCommands) return this;
        JRover mutatedRover = block.get();
        if (scanner == null || scanner.scan(mutatedRover.at) == null) return mutatedRover;
        else return withIgnoringCommands(true);
    }





    public static JRover aJavaRover() {
        return new JRover(new JPosition(0, 0), JDirection.North, null, false);
    }
    public JRover withAt(JPosition at) {
        return new JRover(at, facing, scanner, ignoringCommands);
    }
    public JRover withFacing(JDirection facing) {
        return new JRover(at, facing, scanner, ignoringCommands);
    }
    public JRover withScanner(JScanner scanner) {
        return new JRover(at, facing, scanner, ignoringCommands);
    }
    public JRover withIgnoringCommands(boolean ignoringCommands) {
        return new JRover(at, facing, scanner, ignoringCommands);
    }
}

