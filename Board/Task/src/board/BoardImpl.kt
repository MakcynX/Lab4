package board

import board.Direction.*

open class SquareBoardImpl(override val width: Int) : SquareBoard {
    val cells: List<Cell> = (1..width).flatMap { i ->
        (1..width).map { j -> Cell(i, j) }
    }

    override fun getCellOrNull(i: Int, j: Int): Cell? =
        cells.find { it.i == i && it.j == j }

    override fun getCell(i: Int, j: Int): Cell =
        getCellOrNull(i, j) ?: throw IllegalArgumentException("No cell at ($i, $j)")

    override fun getAllCells(): Collection<Cell> = cells

    override fun getRow(i: Int, jRange: IntProgression): List<Cell> =
        jRange.mapNotNull { j -> getCellOrNull(i, j) }

    override fun getColumn(iRange: IntProgression, j: Int): List<Cell> =
        iRange.mapNotNull { i -> getCellOrNull(i, j) }

    override fun Cell.getNeighbour(direction: Direction): Cell? = when (direction) {
        UP -> getCellOrNull(i - 1, j)
        DOWN -> getCellOrNull(i + 1, j)
        LEFT -> getCellOrNull(i, j - 1)
        RIGHT -> getCellOrNull(i, j + 1)
    }
}

class GameBoardImpl<T>(width: Int) : SquareBoardImpl(width), GameBoard<T> {
    private val cellValues = mutableMapOf<Cell, T?>()

    override fun get(cell: Cell): T? = cellValues[cell]

    override fun set(cell: Cell, value: T?) {
        cellValues[cell] = value
    }

    override fun filter(predicate: (T?) -> Boolean): Collection<Cell> =
        cells.filter { predicate(get(it)) }

    override fun find(predicate: (T?) -> Boolean): Cell? =
        cells.find { predicate(get(it)) }

    override fun any(predicate: (T?) -> Boolean): Boolean =
        cells.any { predicate(get(it)) }

    override fun all(predicate: (T?) -> Boolean): Boolean =
        cells.all { predicate(get(it)) }
}

fun createSquareBoard(width: Int): SquareBoard = SquareBoardImpl(width)

fun <T> createGameBoard(width: Int): GameBoard<T> = GameBoardImpl(width)
