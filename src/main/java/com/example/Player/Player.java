package com.example.Player;

import com.example.Pieces.King;

public class Player {
    private final String name;
    private final boolean whiteSide;
    private King king;
    private boolean inCheck;
    private boolean checkmated;

    public Player(String name, boolean whiteSide) {
        this.name = name;
        this.whiteSide = whiteSide;
    }

    public String getName() {
        return name;
    }

    public boolean isWhiteSide() {
        return whiteSide;
    }

    public King getKing() {
        return king;
    }

    public void setKing(King king) {
        this.king = king;
    }

    public boolean isInCheck() {
        return inCheck;
    }

    public void setInCheck(boolean inCheck) {
        this.inCheck = inCheck;
    }

    public boolean isCheckmated() {
        return checkmated;
    }

    public void setCheckmated(boolean checkmated) {
        this.checkmated = checkmated;
    }
}
