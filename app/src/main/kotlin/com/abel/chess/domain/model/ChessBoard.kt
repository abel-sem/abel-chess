package com.abel.chess.domain.model

class ChessBoard {
    private val pieces = mutableListOf<ChessPiece>()

    init {
        initializeBoard()
    }

    private fun initializeBoard() {
        pieces.clear()

        // Black pieces
        pieces.add(ChessPiece(PieceType.ROOK, PieceColor.BLACK, 0, 0))
        pieces.add(ChessPiece(PieceType.KNIGHT, PieceColor.BLACK, 0, 1))
        pieces.add(ChessPiece(PieceType.BISHOP, PieceColor.BLACK, 0, 2))
        pieces.add(ChessPiece(PieceType.QUEEN, PieceColor.BLACK, 0, 3))
        pieces.add(ChessPiece(PieceType.KING, PieceColor.BLACK, 0, 4))
        pieces.add(ChessPiece(PieceType.BISHOP, PieceColor.BLACK, 0, 5))
        pieces.add(ChessPiece(PieceType.KNIGHT, PieceColor.BLACK, 0, 6))
        pieces.add(ChessPiece(PieceType.ROOK, PieceColor.BLACK, 0, 7))

        // Black pawns
        for (col in 0..7) {
            pieces.add(ChessPiece(PieceType.PAWN, PieceColor.BLACK, 1, col))
        }

        // White pawns
        for (col in 0..7) {
            pieces.add(ChessPiece(PieceType.PAWN, PieceColor.WHITE, 6, col))
        }

        // White pieces
        pieces.add(ChessPiece(PieceType.ROOK, PieceColor.WHITE, 7, 0))
        pieces.add(ChessPiece(PieceType.KNIGHT, PieceColor.WHITE, 7, 1))
        pieces.add(ChessPiece(PieceType.BISHOP, PieceColor.WHITE, 7, 2))
        pieces.add(ChessPiece(PieceType.QUEEN, PieceColor.WHITE, 7, 3))
        pieces.add(ChessPiece(PieceType.KING, PieceColor.WHITE, 7, 4))
        pieces.add(ChessPiece(PieceType.BISHOP, PieceColor.WHITE, 7, 5))
        pieces.add(ChessPiece(PieceType.KNIGHT, PieceColor.WHITE, 7, 6))
        pieces.add(ChessPiece(PieceType.ROOK, PieceColor.WHITE, 7, 7))
    }

    fun getPieces(): List<ChessPiece> = pieces.toList()

    fun getPieceAt(row: Int, col: Int): ChessPiece? = pieces.find { it.row == row && it.col == col }

    fun movePiece(fromRow: Int, fromCol: Int, toRow: Int, toCol: Int): Boolean {
        val piece = getPieceAt(fromRow, fromCol) ?: return false
        if (!piece.canMoveTo(toRow, toCol)) return false

        // Remove captured piece if any
        pieces.removeAll { it.row == toRow && it.col == toCol }

        // Move piece
        val newPiece = piece.copy(row = toRow, col = toCol)
        pieces.remove(piece)
        pieces.add(newPiece)

        return true
    }

    fun reset() {
        initializeBoard()
    }
}
