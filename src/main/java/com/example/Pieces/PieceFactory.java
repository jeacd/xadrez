package com.example.Pieces;

public class PieceFactory {
    public static Piece createPiece(PieceType type, boolean isWhite, int x, int y) {
        return type.create(isWhite, x, y);
    }
}