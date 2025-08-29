package com.example.Pieces;

public class King extends Piece {

    public King(boolean white, int posX, int posY, String name) {
        super(white, posX, posY, name, "RE", false);
    }

    @Override
    public boolean canMove(int novoX, int novoY) {
        int dx = Math.abs(novoX - getPositionX());
        int dy = Math.abs(novoY - getPositionY());
        return (dx <= 1 && dy <= 1);
    }
}
