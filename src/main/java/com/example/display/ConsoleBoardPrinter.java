package com.example.display;

import com.example.Board.Board;
import com.example.Pieces.Piece;

public class ConsoleBoardPrinter implements BoardPrinter {
    @Override
    public void print(Board board) {
        int size = board.getBoardSize();

        System.out.print("    ");
        for (int i = 0; i < size; i++) System.out.printf("%02d  ", i);
        System.out.println();

        for (int y = 0; y < size; y++) {
            System.out.printf("%02d  ", y);
            for (int x = 0; x < size; x++) {
                Piece p = board.getPiece(x, y);
                if (p == null) {
                    System.out.print(".   ");
                } else {
                    System.out.print(p.isWhite()
                        ? p.getSymbol().toUpperCase() + "  "
                        : p.getSymbol().toLowerCase() + "  ");
                }
            }
            System.out.println();
        }
    }
}
