package com.example.Pieces;

public abstract class Piece {

    private boolean isWhite;
    private int positionX;
    private int positionY;
    private String name;
    private String symbol;
    private boolean jumper;

    public Piece(boolean white, int posX, int posY, String name, String symbol, boolean jumper){
        this.isWhite = white;
        this.positionX = posX;
        this.positionY = posY;
        this.name = name;
        this.symbol = symbol;
        this.jumper = jumper;
    }

    public boolean isWhite() {
        return this.isWhite;
    }

    public int getPositionX() {
        return positionX;
    }

    public int getPositionY() {
        return positionY;
    }

    public void setPosition(int x, int y) {
        this.positionX = x;
        this.positionY = y;
    }

    public String getName() {
        return name;
    }

    public String getSymbol() {
        return symbol;
    }

    public boolean isJumper() {
        return jumper;
    }

    public abstract boolean canMove(int novoX, int novoY);
}
