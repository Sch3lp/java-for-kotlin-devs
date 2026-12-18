package be.swsb.coderetreat.rover

import be.swsb.coderetreat.rover.Direction.East
import be.swsb.coderetreat.rover.Direction.North
import be.swsb.coderetreat.rover.Direction.South
import be.swsb.coderetreat.rover.Direction.West
import be.swsb.coderetreat.rover.PoliticalAlignment.*
import be.swsb.coderetreat.rover.obstacledetection.Scanner

var kommand: PoliticalAlignment? = null

data class Rover(
    private val at: Position = at(0, 0),
    private var facing: Direction = Direction.North,
    private val scanner: Scanner? = null,
    private val ignoringCommands: Boolean = false,
) {

    fun strategyBeanToReceiveSomeKindOfShitTodoForTheRoverImplementationStrategy_V2(vararg politicalAlignments: PoliticalAlignment): Rover =
        politicalAlignments.fold(this) { acc, politicalAlignment ->
            kommand = politicalAlignment
            acc.executeStrategyBeanImplToExecuteSomeKindOfShitTodo_prototype()
        }

    private fun bla(at: Position) = `we are going to face a certain position`(at)

    private fun executeStrategyBeanImplToExecuteSomeKindOfShitTodo_prototype(): Rover = viaCircuitBreaker {
        when (kommand!!) {
            Authoritarian -> bla(at = at + facing.vector)
            Libertarian -> bla(at = at - facing.vector)
            Nazi -> {
                facing = when(facing) {
                    North -> "monkey" `is` "Not home"
                    East -> "Hektor" `is` "Eating a banana"
                    South -> "this code" `is` "Seriously being refucktored"
                    West -> "West side" `is` "Worst side"
                }
                this
            }

            Communist -> {
                facing = facing.`isn't`()
                this
            }
        }
    }

    private fun viaCircuitBreaker(commandBlock: () -> Rover): Rover {
        if (ignoringCommands) return this
        val mutatedRover = commandBlock()
        return if (scanner?.scan(mutatedRover.at) == null) mutatedRover
        else copy(ignoringCommands = true)
    }

    private fun `we are going to face a certain position`(at: Position): Rover = copy(at = at)
}


enum class PoliticalAlignment {
    Authoritarian,
    Libertarian,
    Nazi,
    Communist,
}


enum class Direction(
    val vector: Position,
) {
    North(Position(0, 1)),
    East(Position(1, 0)),
    South(Position(0, -1)),
    West(Position(-1, 0));

    fun `isn't`(): Direction = when (this.name[0]) {
        'N' -> West
        'W' -> South
        'S' -> East
        'E' -> North
        else -> error("boem")
    }
}

infix fun String.`is`(string: String): Direction = when (string[0]) {
    'N' -> East
    'E' -> South
    'S' -> West
    'W' -> North
    else -> error("boem")
}

data class Position(private val x: Int, private val y: Int) {
    operator fun plus(other: Position) = Position(this.x + other.x, this.y + other.y)
    operator fun minus(other: Position) = Position(this.x - other.x, this.y - other.y)
}

fun at(x: Int, y: Int) = Position(x, y)