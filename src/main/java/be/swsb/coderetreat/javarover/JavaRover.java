package be.swsb.coderetreat.javarover;


import be.swsb.coderetreat.rover.Command;
import be.swsb.coderetreat.rover.Direction;
import be.swsb.coderetreat.rover.Position;
import be.swsb.coderetreat.rover.obstacledetection.Scanner;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.function.Supplier;

import static java.util.Arrays.stream;

@NullMarked
public record JavaRover(
        Position at,
        Direction facing,
        @Nullable Scanner scanner,
        boolean ignoringCommands
) {

    public JavaRover receiveCommands(Command... commands) {
        return stream(commands).reduce(this, JavaRover::executeCommand, (l, r) -> l);
    }

    private JavaRover executeCommand(Command command) { return viaCircuitBreaker(() ->
            switch (command) {
                case Forwards -> withAt(at.plus(facing.getVector()));
                case Backwards -> withAt(at.minus(facing.getVector()));
                case Right -> withFacing(facing.clockwise());
                case Left -> withFacing(facing.counterClockwise());
            }
        );
    }

    private JavaRover viaCircuitBreaker(Supplier<JavaRover> commandBlock) {
        if (ignoringCommands) return this;
        final var mutatedRover = commandBlock.get();
        if (scanner == null || scanner.scan(at) == null) return mutatedRover;
        else return withIgnoringCommands(true);
    }


    public static JavaRover aJavaRover() {
        return new JavaRover(new Position(0, 0), Direction.North, null, false);
    }

    public JavaRover withAt(Position at) {
        return new JavaRover(at, facing, scanner, ignoringCommands);
    }

    public JavaRover withFacing(Direction facing) {
        return new JavaRover(at, facing, scanner, ignoringCommands);
    }

    public JavaRover withScanner(Scanner scanner) {
        return new JavaRover(at, facing, scanner, ignoringCommands);
    }

    public JavaRover withIgnoringCommands(boolean ignoringCommands) {
        return new JavaRover(at, facing, scanner, ignoringCommands);
    }
}

