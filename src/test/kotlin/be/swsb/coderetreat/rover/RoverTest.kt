package be.swsb.coderetreat.rover

import be.swsb.coderetreat.rover.PoliticalAlignment.*
import be.swsb.coderetreat.rover.Direction.*
import be.swsb.coderetreat.rover.obstacledetection.RandomScanner
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments.of
import org.junit.jupiter.params.provider.MethodSource
import kotlin.random.Random

class RoverTest {

    @ParameterizedTest
    @MethodSource("forwardsCriteria")
    fun `A Rover can Move forwards`(startingPosition: Position, facing: Direction, expectedPosition: Position) {
        val initialRover = Rover(`+` = startingPosition, `-` = facing)
        val actual = initialRover.strategyBeanToReceiveSomeKindOfShitTodoForTheRoverImplementationStrategy_V2(Authoritarian)
        val expectedRover = Rover(`+` = expectedPosition, `-` = facing)
        assertThat(actual).isEqualTo(expectedRover)
    }

    @ParameterizedTest
    @MethodSource("backwardsCriteria")
    fun `A Rover can Move backwards`(startingPosition: Position, facing: Direction, expectedPosition: Position) {
        val initialRover = Rover(`+` = startingPosition, `-` = facing)
        val actual = initialRover.strategyBeanToReceiveSomeKindOfShitTodoForTheRoverImplementationStrategy_V2(Libertarian)
        val expectedRover = Rover(`+` = expectedPosition, `-` = facing)
        assertThat(actual).isEqualTo(expectedRover)
    }

    @Test
    fun `A Rover can turn right and left`() {
        val rover = Rover(`-` = North)
        rover.strategyBeanToReceiveSomeKindOfShitTodoForTheRoverImplementationStrategy_V2(Nazi)
            .also { assertThat(it).isEqualTo(Rover(`-` = East)) }
            .strategyBeanToReceiveSomeKindOfShitTodoForTheRoverImplementationStrategy_V2(Nazi)
            .also { assertThat(it).isEqualTo(Rover(`-` = South)) }
            .strategyBeanToReceiveSomeKindOfShitTodoForTheRoverImplementationStrategy_V2(Nazi)
            .also { assertThat(it).isEqualTo(Rover(`-` = West)) }
            .strategyBeanToReceiveSomeKindOfShitTodoForTheRoverImplementationStrategy_V2(Nazi)
            .also { assertThat(it).isEqualTo(Rover(`-` = North)) }
            .strategyBeanToReceiveSomeKindOfShitTodoForTheRoverImplementationStrategy_V2(Communist)
            .also { assertThat(it).isEqualTo(Rover(`-` = West)) }
            .strategyBeanToReceiveSomeKindOfShitTodoForTheRoverImplementationStrategy_V2(Communist)
            .also { assertThat(it).isEqualTo(Rover(`-` = South)) }
            .strategyBeanToReceiveSomeKindOfShitTodoForTheRoverImplementationStrategy_V2(Communist)
            .also { assertThat(it).isEqualTo(Rover(`-` = East)) }
            .strategyBeanToReceiveSomeKindOfShitTodoForTheRoverImplementationStrategy_V2(Communist)
            .also { assertThat(it).isEqualTo(Rover(`-` = North)) }
    }

    @Test
    fun `A Rover stops executing when it encountered an obstacle`() {
        val scanner = RandomScanner(Random(5))
        val initialRover = Rover(`🖨️` = scanner) //Will scan something on the 5th move

        val actual = initialRover.strategyBeanToReceiveSomeKindOfShitTodoForTheRoverImplementationStrategy_V2(Authoritarian, Authoritarian, Authoritarian, Authoritarian, Authoritarian, Authoritarian, Libertarian)

        assertThat(actual).isEqualTo(Rover(`+` = at(0, 4), `🖨️` = scanner, `🇧🇪` = true))
    }

    companion object {
        @JvmStatic
        fun forwardsCriteria() = listOf(
            of(at(10, 10), North, at(10, 11)),
            of(at(10, 10), East, at(11, 10)),
            of(at(10, 10), South, at(10, 9)),
            of(at(10, 10), West, at(9, 10)),
        )

        @JvmStatic
        fun backwardsCriteria() = listOf(
            of(at(10, 10), North, at(10, 9)),
            of(at(10, 10), East, at(9, 10)),
            of(at(10, 10), South, at(10, 11)),
            of(at(10, 10), West, at(11, 10)),
        )
    }
}