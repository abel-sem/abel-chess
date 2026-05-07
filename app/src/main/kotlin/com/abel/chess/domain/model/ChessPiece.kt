package com.abel.chess.domain.model

enum class PieceType {
    PAWN, KNIGHT, BISHOP, ROOK, QUEEN, KING
}

enum class PieceColor {
    WHITE, BLACK
}

data class ChessPiece(
    val type: PieceType,
    val color: PieceColor,
    val row: Int,
    val col: Int
) {
    fun canMoveTo(newRow: Int, newCol: Int): Boolean {
        return when (type) {
            PieceType.PAWN -> canPawnMove(newRow, newCol)
            PieceType.KNIGHT -> canKnightMove(newRow, newCol)
            PieceType.BISHOP -> canBishopMove(newRow, newCol)
            PieceType.ROOK -> canRookMove(newRow, newCol)
            PieceType.QUEEN -> canQueenMove(newRow, newCol)
            PieceType.KING -> canKingMove(newRow, newCol)
        }
    }

    private fun canPawnMove(newRow: Int, newCol: Int): Boolean {
        val direction = if (color == PieceColor.WHITE) -1 else 1
        return (newRow == row + direction && newCol == col) ||
               (row == 1 && color == PieceColor.BLACK && newRow == row + 2 * direction && newCol == col) ||
               (row == 6 && color == PieceColor.WHITE && newRow == row + 2 * direction && newCol == col)
    }

    private fun canKnightMove(newRow: Int, newCol: Int): Boolean {
        val rowDiff = Math.abs(newRow - row)
        val colDiff = Math.abs(newCol - col)
        return (rowDiff == 2 && colDiff == 1) || (rowDiff == 1 && colDiff == 2)
    }

    private fun canBishopMove(newRow: Int, newCol: Int): Boolean {
        return Math.abs(newRow - row) == Math.abs(newCol - col)
    }

    private fun canRookMove(newRow: Int, newCol: Int): Boolean {
        return newRow == row || newCol == col
    }

    private fun canQueenMove(newRow: Int, newCol: Int): Boolean {
        return canRookMove(newRow, newCol) || canBishopMove(newRow, newCol)
    }

    private fun canKingMove(newRow: Int, newCol: Int): Boolean {
        return Math.abs(newRow - row) <= 1 && Math.abs(newCol - col) <= 1
    }
}
