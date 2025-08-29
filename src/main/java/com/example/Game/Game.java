package com.example.Game;

import com.example.Board.Board;
import com.example.Pieces.*;
import com.example.Player.Player;

import java.util.Scanner;

public class Game {
    private final Board board;
    private final Player whitePlayer;
    private final Player blackPlayer;
    private Player currentPlayer;

    public Game(String whiteName, String blackName) {
        board = new Board();
        whitePlayer = new Player(whiteName, true);
        blackPlayer = new Player(blackName, false);
        currentPlayer = whitePlayer;

        initializePieces();
    }

    private void initializePieces() {
        PieceType[] firstRow ={
            PieceType.ROOK, PieceType.KNIGHT, PieceType.BISHOP, 
            PieceType.QUEEN, PieceType.KING, PieceType.BISHOP, 
            PieceType.KNIGHT, PieceType.ROOK
        };

        for (int x = 0; x < board.getBoardSize(); x++) {
            board.placePiece(PieceFactory.createPiece(firstRow[x], false, x, 0), x, 0);
            board.placePiece(PieceFactory.createPiece(PieceType.PAWN, false, x, 1), x, 1);
        }

        for (int x = 0; x < board.getBoardSize(); x++) {
            board.placePiece(PieceFactory.createPiece(firstRow[x], true, x, 7), x, 7);
            board.placePiece(PieceFactory.createPiece(PieceType.PAWN, true, x, 6), x, 6);
        }
    }

    public void play() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            board.display();
            System.out.println("\nVez de: " + currentPlayer.getName());

            if (board.isCheckmate(currentPlayer)) {
                currentPlayer.setCheckmated(true);
                System.out.println("\nXeque-mate! " 
                        + (currentPlayer == whitePlayer ? blackPlayer.getName() : whitePlayer.getName()) 
                        + " venceu!");
                scanner.close();
                break;
            }

            if (board.isInCheck(currentPlayer)) {
                currentPlayer.setInCheck(true);
                System.out.println(currentPlayer.getName() + " está em xeque!");
            } else {
                currentPlayer.setInCheck(false);
            }

            System.out.print("Digite a posição da peça (x y): \n");
            int x = scanner.nextInt();
            int y = scanner.nextInt();

            Piece piece = board.getPiece(x, y);
            if (piece == null) {
                System.out.println("Nenhuma peça nessa posição!");
                continue;
            }
            if (piece.isWhite() != currentPlayer.isWhiteSide()) {
                System.out.println("Essa peça não é sua!");
                continue;
            }

            System.out.print("Digite o destino (x y): ");
            int newX = scanner.nextInt();
            int newY = scanner.nextInt();

            if (board.movePiece(piece, newX, newY, currentPlayer)) {
                currentPlayer = (currentPlayer == whitePlayer) ? blackPlayer : whitePlayer;
            } else {
                System.out.println("Movimento inválido!");
            }
        }
    }
}