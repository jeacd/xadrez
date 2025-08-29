package com.example.Pieces;

public class Bishop extends Piece {

    public Bishop(boolean white, int posX, int posY, String name) {
        super(white, posX, posY, name, "BI", false);
    }

    @Override
    public boolean canMove(int novoX, int novoY) {
        int dx = Math.abs(novoX - getPositionX());
        int dy = Math.abs(novoY - getPositionY());

        return (dx == dy);
    }    
}
