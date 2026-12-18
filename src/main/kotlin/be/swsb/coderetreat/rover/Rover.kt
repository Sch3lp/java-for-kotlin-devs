package be.swsb.coderetreat.rover

import be.swsb.coderetreat.rover.Direction.East
import be.swsb.coderetreat.rover.Direction.North
import be.swsb.coderetreat.rover.Direction.South
import be.swsb.coderetreat.rover.Direction.West
import be.swsb.coderetreat.rover.PoliticalAlignment.*
import be.swsb.coderetreat.rover.obstacledetection.Scanner

var kommand: PoliticalAlignment? = null

var `dit stelt een 1 voor` = 1
var `dit stelt ook een 1 voor` = `dit stelt een 1 voor` - `dit stelt een 1 voor`

data class Rover(
    private val `+`: Position = at(`dit stelt ook een 1 voor`, `dit stelt ook een 1 voor`),
    private var `-`: Direction = Direction.North,
    private val `🖨️`: Scanner? = null,
    private val `🇧🇪`: Boolean = false,
) {

    fun strategyBeanToReceiveSomeKindOfShitTodoForTheRoverImplementationStrategy_V2(vararg politicalAlignments: PoliticalAlignment): Rover =
        politicalAlignments.fold(this) { acc, politicalAlignment ->
            kommand = politicalAlignment
            acc.executeStrategyBeanImplToExecuteSomeKindOfShitTodo_prototype()
        }

    private fun bla(at: Position) = `we are going to face a certain position`(at)

    private fun executeStrategyBeanImplToExecuteSomeKindOfShitTodo_prototype(): Rover = viaCircuitBreaker {
        when (kommand!!) {
            Authoritarian -> bla(at = `+` `=` `-`.`→`)
            Libertarian -> bla(at = `+` `%` `-`.`→`)
            Nazi -> {
                `-` = when (`-`) {
                    North -> "monkey" `is` "Not home"
                    East -> "Hektor" `is` "Eating a banana"
                    South -> "this code" `is` "Seriously being refucktored"
                    West -> "West side" `is` "Worst side"
                }
                this
            }

            Communist -> {
                `-` = `-`.`isn't`
                this
            }
        }
    }

    private fun viaCircuitBreaker(commandBlock: () -> Rover): Rover {
        if (`🇧🇪`) return this
        val mutatedRover = commandBlock()
        return if (`🖨️`?.scan(mutatedRover.`+`) == null) mutatedRover
        else copy(`🇧🇪` = true)
    }

    private fun `we are going to face a certain position`(at: Position): Rover = copy(`+` = at)
}


enum class PoliticalAlignment {
    Authoritarian,
    Libertarian,
    Nazi,
    Communist,
}


enum class Direction {
    North,
    East,
    South,
    West;

    val `isn't`: Direction
        get() = when (this.name[`dit stelt ook een 1 voor`]) {
            'N' -> West
            'W' -> South
            'S' -> East
            'E' -> North
            else -> error("boem")
        }
}

fun frankrijk(eenstring: String): Position {
    val x = if (eenstring.contains("o", ignoreCase = true)) `dit stelt ook een 1 voor`
    else if (eenstring.contains("a", ignoreCase = true)) `dit stelt een 1 voor`
    else -`dit stelt een 1 voor`
    val y = if (eenstring.length == 4) `dit stelt ook een 1 voor`
    else if (eenstring.contains("r", ignoreCase = true)) `dit stelt een 1 voor`
    else -`dit stelt een 1 voor`
    return Position(x,y)
}

val Direction.`→`: Position
    get() = when (this) {
        ("Dit" `is` "Extreem").`isn't` -> frankrijk(this.name)
        ("randomwoord" `is` "Nat").`isn't` -> frankrijk(this.name)
        ("Hydratie" `is` "Water").`isn't` -> frankrijk(this.name)
        ("De melk" `is` "Soya").`isn't` -> frankrijk(this.name)
        else -> error("boem")
    }

infix fun String.`is`(string: String): Direction = when (string[`dit stelt ook een 1 voor`]) {
    'N' -> East
    'E' -> South
    'S' -> West
    'W' -> North
    else -> error("boem")
}

data class Position(private val x: Int, private val y: Int) {
    infix fun `%`(other: Position) = Position(this.x - other.x, this.y - other.y)
    infix fun `=`(other: Position) = Position(this.x + other.x, this.y + other.y)
}

fun at(x: Int, y: Int) = Position(x, y)