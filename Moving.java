public class Moving {
    public boolean movePiece(Piece[][] positions, int fromRow, int fromColumn, int toRow, int toColumn) {
        if (positions == null
                || !isInBounds(positions, fromRow, fromColumn)
                || !isInBounds(positions, toRow, toColumn)
                || (fromRow == toRow && fromColumn == toColumn)) {
            return false;
        }

        Piece piece = positions[fromRow][fromColumn];
        Piece destinationPiece = positions[toRow][toColumn];
        if (piece == null
                || (destinationPiece != null && destinationPiece.getColor() == piece.getColor())
                || !isValidMove(positions, piece, fromRow, fromColumn, toRow, toColumn)) {
            return false;
        }

        if ((piece.getType() == PieceType.CHECKER || piece.getType() == PieceType.CHECKER_KING)
                && Math.abs(fromRow - toRow) == 2) {
            positions[(fromRow + toRow) / 2][(fromColumn + toColumn) / 2] = null;
        }
        positions[toRow][toColumn] = piece;
        positions[fromRow][fromColumn] = null;
        if (piece.getType() == PieceType.CHECKER) {
            KingMe(positions, toRow, toColumn);
        }
        return true;
    }

    private boolean isInBounds(Piece[][] positions, int row, int column) {
        return row >= 0
                && row < positions.length
                && positions[row] != null
                && column >= 0
                && column < positions[row].length;
    }

    public Piece getCapturedPiece(Piece[][] positions, int fromRow, int fromColumn, int toRow, int toColumn) {
        if (positions == null
                || !isInBounds(positions, fromRow, fromColumn)
                || !isInBounds(positions, toRow, toColumn)) {
            return null;
        }

        Piece piece = positions[fromRow][fromColumn];
        if (piece == null) {
            return null;
        }

        if (piece.getType() == PieceType.CHECKER || piece.getType() == PieceType.CHECKER_KING) {
            if (Math.abs(fromRow - toRow) != 2 || Math.abs(fromColumn - toColumn) != 2) {
                return null;
            }

            Piece jumpedPiece = positions[(fromRow + toRow) / 2][(fromColumn + toColumn) / 2];
            return jumpedPiece != null && jumpedPiece.getColor() != piece.getColor()
                    ? jumpedPiece
                    : null;
        }

        Piece destinationPiece = positions[toRow][toColumn];
        return destinationPiece != null && destinationPiece.getColor() != piece.getColor()
                ? destinationPiece
                : null;
    }

    private boolean isValidMove(Piece[][] positions, Piece piece, int fromRow, int fromColumn, int toRow, int toColumn) {
        
        if (piece == null) {
            return false;
        }

        if (PieceType.CHECKER == piece.getType() || PieceType.CHECKER_KING == piece.getType()) {
            int rowDifference = toRow - fromRow;
            int rowDistance = Math.abs(rowDifference);
            int columnDifference = Math.abs(toColumn - fromColumn);
            if (positions[toRow][toColumn] != null) {
                return false;
            }

            boolean king = piece.getType() == PieceType.CHECKER_KING;
            if ((king ? rowDistance == 1 : rowDifference == -1) && columnDifference == 1) {
                return true;
            }

            if ((king ? rowDistance == 2 : rowDifference == -2) && columnDifference == 2) {
                Piece jumpedPiece = positions[(fromRow + toRow) / 2][(fromColumn + toColumn) / 2];
                return jumpedPiece != null && jumpedPiece.getColor() != piece.getColor();
            }

            return false;
        }

        if (PieceType.PAWN == piece.getType()) {
            // Straight forward (1 or 2 squares)
            if (toColumn == fromColumn) {
                if ((toRow == fromRow - 2 && fromRow == 6) || (toRow == fromRow - 1)) {

                    return true;
                }
            }
            // Diagonal capture geometry (1 column left/right, 1 row forward)

            return false;
        }

        return true; // Placeholder for actual validation logic
    }

    public boolean hasLegalMove(Piece[][] positions, PieceColor color) {
        if (positions == null || color == null) {
            return false;
        }

        for (int fromRow = 0; fromRow < positions.length; fromRow++) {
            if (positions[fromRow] == null) {
                continue;
            }
            for (int fromColumn = 0; fromColumn < positions[fromRow].length; fromColumn++) {
                Piece piece = positions[fromRow][fromColumn];
                if (piece == null || piece.getColor() != color) {
                    continue;
                }

                for (int toRow = 0; toRow < positions.length; toRow++) {
                    if (positions[toRow] == null) {
                        continue;
                    }
                    for (int toColumn = 0; toColumn < positions[toRow].length; toColumn++) {
                        if ((fromRow != toRow || fromColumn != toColumn)
                                && (positions[toRow][toColumn] == null
                                    || positions[toRow][toColumn].getColor() != color)
                                && isValidMove(
                                    positions, piece, fromRow, fromColumn, toRow, toColumn)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

//checks for double jumps
    public boolean isCaptureMove(Piece[][] positions, int fromRow, int fromColumn, int toRow, int toColumn) {
        if (positions == null
                || !isInBounds(positions, fromRow, fromColumn)
                || !isInBounds(positions, toRow, toColumn)) {
            return false;
        }

        Piece piece = positions[fromRow][fromColumn];
        if (piece == null
                || (piece.getType() != PieceType.CHECKER
                    && piece.getType() != PieceType.CHECKER_KING)) {
            return false;
        }

        return Math.abs(fromRow - toRow) == 2
                && Math.abs(fromColumn - toColumn) == 2;
    }

    public boolean hasCaptureMove(Piece[][] positions, int row, int column) {
        if (positions == null || !isInBounds(positions, row, column)) {
            return false;
        }

        Piece piece = positions[row][column];
        if (piece == null
                || (piece.getType() != PieceType.CHECKER
                    && piece.getType() != PieceType.CHECKER_KING)) {
            return false;
        }

        int[][] directions = piece.getType() == PieceType.CHECKER_KING
                ? new int[][] {{-2, -2}, {-2, 2}, {2, -2}, {2, 2}}
                : new int[][] {{-2, -2}, {-2, 2}};

        for (int[] direction : directions) {
            int toRow = row + direction[0];
            int toColumn = column + direction[1];
            int jumpedRow = row + direction[0] / 2;
            int jumpedColumn = column + direction[1] / 2;

            if (!isInBounds(positions, toRow, toColumn)
                    || !isInBounds(positions, jumpedRow, jumpedColumn)
                    || positions[toRow][toColumn] != null) {
                continue;
            }

            Piece jumpedPiece = positions[jumpedRow][jumpedColumn];
            if (jumpedPiece != null && jumpedPiece.getColor() != piece.getColor()) {
                return true;
            }
        }

        return false;
    }
//checks if a chess piece has captured a piece
    public boolean capturePiece(Piece[][] positions, int fromRow, int fromColumn, int toRow, int toColumn) {
        if (positions == null
                || !isInBounds(positions, fromRow, fromColumn)
                || !isInBounds(positions, toRow, toColumn)
                || (fromRow == toRow && fromColumn == toColumn))
                {
            return false;
        }

        Piece piece = positions[fromRow][fromColumn];
        Piece destinationPiece = positions[toRow][toColumn];
        if (piece == null
                || destinationPiece == null
                || destinationPiece.getColor() == piece.getColor()) {
            return false;
        }

        positions[toRow][toColumn] = piece;
        positions[fromRow][fromColumn] = null;
        return true;
    }
    public boolean KingMe(Piece[][] positions, int toRow, int toColumn) {
        if (positions == null || !isInBounds(positions, toRow, toColumn)) {
            return false;
        }

        Piece piece = positions[toRow][toColumn];
        if (piece == null || piece.getType() != PieceType.CHECKER || toRow != 0) {
            return false;
        }

        positions[toRow][toColumn] = new Checker_King(piece.getColor());
        return true;
    }
}
