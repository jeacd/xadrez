package com.example.Board;

import com.example.Pieces.*;
import com.example.Player.Player;
import com.example.Rule.BoardRules;
import com.example.display.BoardPrinter;
import com.example.display.ConsoleBoardPrinter;

public class Board {
    private final int SIZE = 8;
    private Piece[][] grid;
    private BoardPrinter printer = new ConsoleBoardPrinter();
    private BoardRules rules;

    public Board() {
        grid = new Piece[SIZE][SIZE];
        rules = new BoardRules(this);
    }

    public int getBoardSize() {
        return SIZE;
    }

    public Piece[][] getGrid() {
        return grid;
    }

    public boolean inLimit(int x, int y) {
        return rules.inLimit(x, y);
    }

    public Piece getPiece(int x, int y) {
        if (!inLimit(x, y)) return null;
        return grid[y][x];
    }

    public void placePiece(Piece piece, int x, int y) {
        if (!inLimit(x, y)) return;
        grid[y][x] = piece;
        if (piece != null) piece.setPosition(x, y);
    }

    public boolean movePiece(Piece piece, int newX, int newY, Player player) {
        if (!rules.canMoveWithoutCheck(piece, newX, newY, player)) return false;

        grid[piece.getPositionY()][piece.getPositionX()] = null;
        grid[newY][newX] = piece;
        piece.setPosition(newX, newY);

        return true;
    }

    public boolean isInCheck(Player player) {
        return rules.isInCheck(player);
    }

    public boolean isCheckmate(Player player) {
        return rules.isCheckmate(player);
    }

    public void display() {
        printer.print(this);
    }
}

