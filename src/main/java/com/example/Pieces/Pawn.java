package com.example.Pieces;

public class Pawn extends Piece {
    private boolean firstMove = true;

    public Pawn(boolean white, int posX, int posY, String name) {
        super(white, posX, posY, name, "PE", false);
    }

    @Override
    public boolean canMove(int novoX, int novoY) {
        int dx = Math.abs(novoX - getPositionX());
        int dy = Math.abs(novoY - getPositionY());

        if (firstMove){
            this.firstMove = false;
            return ((dy == 1 || dy == 2) && dx == 0);
        }

        return (dy == 1 && dx == 0);
    }    
}
