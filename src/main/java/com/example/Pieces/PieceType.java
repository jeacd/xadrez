package com.example.Pieces;

public enum PieceType {
    KING {
        @Override
        public Piece create(boolean isWhite, int x, int y) {
            return new King(isWhite, x, y, "King");
        }
    },
    QUEEN {
        @Override
        public Piece create(boolean isWhite, int x, int y) {
            return new Queen(isWhite, x, y, "Queen");
        }
    },
    ROOK {
        @Override
        public Piece create(boolean isWhite, int x, int y) {
            return new Rook(isWhite, x, y, "Rook");
        }
    },
    BISHOP {
        @Override
        public Piece create(boolean isWhite, int x, int y) {
            return new Bishop(isWhite, x, y, "Bishop");
        }
    },
    KNIGHT {
        @Override
        public Piece create(boolean isWhite, int x, int y) {
            return new Knight(isWhite, x, y, "Knight");
        }
    },
    PAWN {
        @Override
        public Piece create(boolean isWhite, int x, int y) {
            return new Pawn(isWhite, x, y, "Pawn");
        }
    };

    public abstract Piece create(boolean isWhite, int x, int y);
}
