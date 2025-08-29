package com.example.Rule;

import com.example.Pieces.Piece;
import com.example.Board.Board;
import com.example.Pieces.King;
import com.example.Player.Player;

public class BoardRules {

    private final Board board;
    private final int size;

    public BoardRules(Board board) {
        this.board = board;
        this.size = board.getBoardSize();
    }

    public boolean inLimit(int x, int y) {
        return x >= 0 && x < size && y >= 0 && y < size;
    }

    public boolean isPathBlocked(Piece piece, int newX, int newY) {
        if (piece.isJumper()) return false;

        int x = piece.getPositionX();
        int y = piece.getPositionY();
        int dx = Integer.compare(newX, x);
        int dy = Integer.compare(newY, y);

        int currentX = x + dx;
        int currentY = y + dy;

        while (currentX != newX || currentY != newY) {
            if (board.getPiece(currentX, currentY) != null) return true;
            currentX += dx;
            currentY += dy;
        }

        return false;
    }

    public boolean canMoveWithoutCheck(Piece piece, int newX, int newY, Player player) {
        if (!inLimit(newX, newY)) return false;
        if (!piece.canMove(newX, newY)) return false;
        if (isPathBlocked(piece, newX, newY)) return false;

        Piece targetPiece = board.getPiece(newX, newY);
        if (targetPiece != null && targetPiece.isWhite() == piece.isWhite()) return false;

        int oldX = piece.getPositionX();
        int oldY = piece.getPositionY();
        movePieceTemporarily(piece, newX, newY);

        boolean stillInCheck = isInCheck(player);

        undoTemporaryMove(piece, oldX, oldY, targetPiece, newX, newY);

        return !stillInCheck;
    }

    private void movePieceTemporarily(Piece piece, int newX, int newY) {
        int oldX = piece.getPositionX();
        int oldY = piece.getPositionY();

        board.getGrid()[oldY][oldX] = null;
        board.getGrid()[newY][newX] = piece;
        piece.setPosition(newX, newY);
    }

    private void undoTemporaryMove(Piece piece, int oldX, int oldY, Piece captured, int newX, int newY) {
        board.getGrid()[newY][newX] = captured;
        board.getGrid()[oldY][oldX] = piece;
        piece.setPosition(oldX, oldY);
    }

    public boolean isPositionUnderAttack(int x, int y, boolean byWhite) {
        for (int yFrom = 0; yFrom < size; yFrom++) {
            for (int xFrom = 0; xFrom < size; xFrom++) {
                Piece attacker = board.getPiece(xFrom, yFrom);
                if (attacker != null && attacker.isWhite() == byWhite) {
                    if (attacker.canMove(x, y) && !isPathBlocked(attacker, x, y)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean isInCheck(Player player) {
        King king = player.getKing();
        if (king == null) return false;
        return isPositionUnderAttack(king.getPositionX(), king.getPositionY(), !player.isWhiteSide());
    }

    public boolean hasAnyValidMove(Player player) {
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                Piece piece = board.getPiece(x, y);
                if (piece != null && piece.isWhite() == player.isWhiteSide()) {
                    for (int targetY = 0; targetY < size; targetY++) {
                        for (int targetX = 0; targetX < size; targetX++) {
                            if (canMoveWithoutCheck(piece, targetX, targetY, player)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean isCheckmate(Player player) {
        return isInCheck(player) && !hasAnyValidMove(player);
    }
}
