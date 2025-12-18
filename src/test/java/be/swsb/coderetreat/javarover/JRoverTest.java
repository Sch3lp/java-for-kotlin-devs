package be.swsb.coderetreat.javarover;

import be.swsb.coderetreat.javarover.obstacledetection.JRandomScanner;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Random;
import java.util.stream.Stream;

import static be.swsb.coderetreat.javarover.JCommand.*;
import static be.swsb.coderetreat.javarover.JDirection.*;
import static be.swsb.coderetreat.javarover.JPosition.at;
import static be.swsb.coderetreat.javarover.JRover.aJavaRover;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class JRoverTest {

    @ParameterizedTest
    @MethodSource("forwardsCriteria")
    void aRoverCanMoveForwards(JPosition startingJPosition, JDirection facing, JPosition expectedJPosition) {
        final var initialJavaRover = aJavaRover()
                .withAt(startingJPosition)
                .withFacing(facing);

        final var actual = initialJavaRover.receiveCommands(Forwards);

        final var expectedJavaRover = aJavaRover()
                .withAt(expectedJPosition)
                .withFacing(facing);

        assertThat(actual).isEqualTo(expectedJavaRover);
    }

    @ParameterizedTest
    @MethodSource("backwardsCriteria")
    void aRoverCanMoveBackwards(JPosition startingJPosition, JDirection facing, JPosition expectedJPosition) {
        final var initialJavaRover = aJavaRover()
                .withAt(startingJPosition)
                .withFacing(facing);

        final var actual = initialJavaRover.receiveCommands(Backwards);

        final var expectedJavaRover = aJavaRover()
                .withAt(expectedJPosition)
                .withFacing(facing);

        assertThat(actual).isEqualTo(expectedJavaRover);
    }

    @Test
    void aRoverCanTurnRightAndLeft() {
        var rover = aJavaRover().withFacing(North);

        rover = rover.receiveCommands(Right);
        assertThat(rover).isEqualTo(aJavaRover().withFacing(East));

        rover = rover.receiveCommands(Right);
        assertThat(rover).isEqualTo(aJavaRover().withFacing(South));

        rover = rover.receiveCommands(Right);
        assertThat(rover).isEqualTo(aJavaRover().withFacing(West));

        rover = rover.receiveCommands(Right);
        assertThat(rover).isEqualTo(aJavaRover().withFacing(North));

        rover = rover.receiveCommands(Left);
        assertThat(rover).isEqualTo(aJavaRover().withFacing(West));

        rover = rover.receiveCommands(Left);
        assertThat(rover).isEqualTo(aJavaRover().withFacing(South));

        rover = rover.receiveCommands(Left);
        assertThat(rover).isEqualTo(aJavaRover().withFacing(East));

        rover = rover.receiveCommands(Left);
        assertThat(rover).isEqualTo(aJavaRover().withFacing(North));
    }

    @Test
    void aRoverStopsExecutingWhenItEncounteredAnObstacle() {
        final var scanner = new JRandomScanner(new Random(1)); //Will scan something on the 5th move
        final var initialRover = aJavaRover().withScanner(scanner);

        final var actual = initialRover.receiveCommands(Forwards, Forwards, Forwards, Forwards, Forwards, Forwards, Backwards);

        assertThat(actual).isEqualTo(aJavaRover().withAt(at(0, 4)).withScanner(scanner).withIgnoringCommands(true));
    }

    static Stream<Arguments> forwardsCriteria() {
        return Stream.of(
                arguments(at(10, 10), North, at(10, 11)),
                arguments(at(10, 10), East,  at(11, 10)),
                arguments(at(10, 10), South, at(10, 9)),
                arguments(at(10, 10), West,  at(9, 10))
        );
    }

    static Stream<Arguments> backwardsCriteria() {
        return Stream.of(
                arguments(at(10, 10), North, at(10, 9)),
                arguments(at(10, 10), East,  at(9, 10)),
                arguments(at(10, 10), South, at(10, 11)),
                arguments(at(10, 10), West,  at(11, 10))
        );
    }
}
