package com.example.Pieces;

public class Rook extends Piece {

    public Rook(boolean white, int posX, int posY, String name) {
        super(white, posX, posY, name, "TO", false);
    }

    @Override
    public boolean canMove(int novoX, int novoY) {
        int dx = Math.abs(novoX - getPositionX());
        int dy = Math.abs(novoY - getPositionY());

        return (dx == 0 || dy == 0);
    }
    
}
