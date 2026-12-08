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
