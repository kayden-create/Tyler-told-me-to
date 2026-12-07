public class Moving {
    public boolean movePiece(Piece[][] positions, int fromRow, int fromColumn, int toRow, int toColumn) {
        if (positions == null
                || !isInBounds(positions, fromRow, fromColumn)
                || !isInBounds(positions, toRow, toColumn)
                || (fromRow == toRow && fromColumn == toColumn
                || !isValidMove(positions[fromRow][fromColumn], fromRow, fromColumn, toRow, toColumn)
                )) {
            return false;
        }

        Piece piece = positions[fromRow][fromColumn];
        Piece destinationPiece = positions[toRow][toColumn];
        if (piece == null
                || (destinationPiece != null && destinationPiece.getColor() == piece.getColor())) {
            return false;
        }

        positions[toRow][toColumn] = piece;
        positions[fromRow][fromColumn] = null;
        return true;
    }

    private boolean isInBounds(Piece[][] positions, int row, int column) {
        return row >= 0
                && row < positions.length
                && positions[row] != null
                && column >= 0
                && column < positions[row].length;
    }
    private boolean isValidMove(Piece piece, int fromRow, int fromColumn, int toRow, int toColumn) {
        if (PieceType.CHECKER == piece.getType()) {
               if((toRow + toColumn) % 2 == 1) {
                   return true; // Placeholder for actual validation logic
                }
                else {
                    return false; // Placeholder for actual validation logic
                }
            }
        
         if (PieceType.PAWN == piece.getType()) {

            return true; // Placeholder for actual validation logic
        }
  
        return true; // Placeholder for actual validation logic
    }
    public boolean capturePiece(Piece[][] positions, int fromRow, int fromColumn, int toRow, int toColumn) {
        if (positions == null
                || !isInBounds(positions, fromRow, fromColumn)
                || !isInBounds(positions, toRow, toColumn)
                || (fromRow == toRow && fromColumn == toColumn
                || !isValidMove(positions[fromRow][fromColumn], fromRow, fromColumn, toRow, toColumn)
                )) {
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
}
