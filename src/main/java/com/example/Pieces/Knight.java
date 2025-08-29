package com.example.Pieces;

public class Knight extends Piece {

    public Knight(boolean white, int posX, int posY, String name) {
        super(white, posX, posY, name, "CA", true);
    }

    @Override
    public boolean canMove(int novoX, int novoY) {
        int dx = Math.abs(novoX - getPositionX());
        int dy = Math.abs(novoY - getPositionY());

        return (dx == 2 && dy == 1) || (dx == 1 && dy == 2);
    }    
}
