public class Moving {
    private boolean kingHasMovedWhite;
    private boolean kingHasMovedBlack;
    private boolean whiteKingSideRookHasMoved;
    private boolean whiteQueenSideRookHasMoved;
    private boolean blackKingSideRookHasMoved;
    private boolean blackQueenSideRookHasMoved;
    private Piece enPassantPawn;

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
                || (isChessPiece(piece)
                    && destinationPiece != null
                    && destinationPiece.getType() == PieceType.KING)
                || !isValidMove(positions, piece, fromRow, fromColumn, toRow, toColumn)
                || (isChessPiece(piece)
                    && !isLegalChessMove(positions, piece, fromRow, fromColumn, toRow, toColumn))) {
            return false;
        }

        Piece castlingRook = null;
        int castlingRookColumn = -1;
        if (piece.getType() == PieceType.KING && Math.abs(toColumn - fromColumn) == 2) {
            boolean normalOrientation = fromColumn == 4;
            boolean kingSide = normalOrientation
                    ? toColumn > fromColumn
                    : toColumn < fromColumn;
            castlingRookColumn = normalOrientation
                    ? (kingSide ? 7 : 0)
                    : (kingSide ? 0 : 7);
            castlingRook = positions[fromRow][castlingRookColumn];
        }
        boolean enPassant = isEnPassantMove(
                positions, piece, fromRow, fromColumn, toRow, toColumn);
        Piece capturedEnPassantPawn = enPassant ? enPassantPawn : null;
        enPassantPawn = null;
        if ((piece.getType() == PieceType.CHECKER || piece.getType() == PieceType.CHECKER_KING)
                && Math.abs(fromRow - toRow) == 2) {
            positions[(fromRow + toRow) / 2][(fromColumn + toColumn) / 2] = null;
        }
        if (enPassant) {
            int[] capturedPawn = findPiece(positions, capturedEnPassantPawn);
            positions[capturedPawn[0]][capturedPawn[1]] = null;
        }
        positions[toRow][toColumn] = piece;
        positions[fromRow][fromColumn] = null;
        if (castlingRook != null) {
            int rookToColumn = toColumn - Integer.compare(toColumn, fromColumn);
            positions[fromRow][rookToColumn] = castlingRook;
            positions[fromRow][castlingRookColumn] = null;
            recordMovedPiece(castlingRook, fromRow, castlingRookColumn);
        }
        if (piece.getType() == PieceType.PAWN && toRow == 0) {
            positions[toRow][toColumn] = new Queen(piece.getColor());
        } else if (piece.getType() == PieceType.PAWN && Math.abs(toRow - fromRow) == 2) {
            enPassantPawn = piece;
        }
        if (piece.getType() == PieceType.CHECKER) {
            KingMe(positions, toRow, toColumn);
        }
        recordMovedPiece(piece, fromRow, fromColumn);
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

        if (isEnPassantMove(positions, piece, fromRow, fromColumn, toRow, toColumn)) {
            return enPassantPawn;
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

    private boolean isValidMove(
            Piece[][] positions, Piece piece, int fromRow, int fromColumn, int toRow, int toColumn) {
        int rowDifference = toRow - fromRow;
        int rowDistance = Math.abs(rowDifference);
        int columnDifference = Math.abs(toColumn - fromColumn);
        if (piece == null) {
            return false;
        }

        if (PieceType.CHECKER == piece.getType() || PieceType.CHECKER_KING == piece.getType()) {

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
            if (toColumn == fromColumn) {
                return (rowDifference == -1 || (rowDifference == -2 && fromRow == 6))
                        && !Obstacle(positions, fromRow, fromColumn, toRow, toColumn);
            }
            if (rowDifference == -1 && columnDifference == 1) {
                Piece target = positions[toRow][toColumn];
                return (target != null && target.getColor() != piece.getColor())
                        || isEnPassantMove(
                            positions, piece, fromRow, fromColumn, toRow, toColumn);
            }
            return false;
        }
        if (PieceType.KING == piece.getType()) {
            if (rowDistance <= 1 && columnDifference <= 1) {
                return true;
            }
            return rowDifference == 0
                    && columnDifference == 2
                    && canCastle(positions, piece, fromRow, fromColumn, toColumn);
        }
        if (PieceType.QUEEN == piece.getType()) {
            return (rowDistance == columnDifference || rowDistance == 0 || columnDifference == 0)
                    && !Obstacle(positions, fromRow, fromColumn, toRow, toColumn);
        }
        if (PieceType.ROOK == piece.getType()) {
            return (rowDifference == 0 || columnDifference == 0)
                    && !Obstacle(positions, fromRow, fromColumn, toRow, toColumn);
        }
        if (PieceType.BISHOP == piece.getType()) {
            return rowDistance == columnDifference
                    && !Obstacle(positions, fromRow, fromColumn, toRow, toColumn);
        }
        if (PieceType.KNIGHT == piece.getType()) {
            return rowDistance == 2 && columnDifference == 1
                    || rowDistance == 1 && columnDifference == 2;
        }
        return false;
    }

    private boolean canCastle(
            Piece[][] positions, Piece king, int row, int fromColumn, int toColumn) {
        boolean normalOrientation = fromColumn == 4;
        boolean rotatedOrientation = fromColumn == 3;
        if (!normalOrientation && !rotatedOrientation) {
            return false;
        }

        int homeRow = normalOrientation
                ? (king.getColor() == PieceColor.WHITE ? 7 : 0)
                : (king.getColor() == PieceColor.WHITE ? 0 : 7);
        if (row != homeRow || kingHasMoved(king.getColor())) {
            return false;
        }

        boolean kingSide = normalOrientation ? toColumn == 6 : toColumn == 1;
        boolean queenSide = normalOrientation ? toColumn == 2 : toColumn == 5;
        if (!kingSide && !queenSide) {
            return false;
        }

        if (rookHasMoved(king.getColor(), kingSide)) {
            return false;
        }

        int rookColumn = normalOrientation
                ? (kingSide ? 7 : 0)
                : (kingSide ? 0 : 7);
        Piece rook = positions[row][rookColumn];
        if (rook == null
                || rook.getType() != PieceType.ROOK
                || rook.getColor() != king.getColor()) {
            return false;
        }

        int step = Integer.compare(toColumn, fromColumn);
        for (int column = fromColumn + step; column != rookColumn; column += step) {
            if (positions[row][column] != null) {
                return false;
            }
        }

        for (int column = fromColumn; ; column += step) {
            Piece[][] testPosition = copyPosition(positions);
            testPosition[row][fromColumn] = null;
            testPosition[row][column] = king;
            if (isSquareAttacked(
                    testPosition, row, column,
                    oppositeColor(king.getColor()), king.getColor())) {
                return false;
            }
            if (column == toColumn) {
                break;
            }
        }
        return true;
    }

    private void recordMovedPiece(Piece piece, int fromRow, int fromColumn) {
        if (piece.getType() == PieceType.KING) {
            if (piece.getColor() == PieceColor.WHITE) {
                kingHasMovedWhite = true;
            } else {
                kingHasMovedBlack = true;
            }
            return;
        }

        if (piece.getType() != PieceType.ROOK) {
            return;
        }

        boolean normalOrientation = (piece.getColor() == PieceColor.WHITE && fromRow == 7)
                || (piece.getColor() == PieceColor.BLACK && fromRow == 0);
        int homeRow = normalOrientation
                ? (piece.getColor() == PieceColor.WHITE ? 7 : 0)
                : (piece.getColor() == PieceColor.WHITE ? 0 : 7);
        if (fromRow != homeRow) {
            return;
        }

        int kingSideColumn = normalOrientation ? 7 : 0;
        int queenSideColumn = normalOrientation ? 0 : 7;
        if (fromColumn == kingSideColumn) {
            setRookMoved(piece.getColor(), true);
        } else if (fromColumn == queenSideColumn) {
            setRookMoved(piece.getColor(), false);
        }
    }

    private boolean kingHasMoved(PieceColor color) {
        return color == PieceColor.WHITE ? kingHasMovedWhite : kingHasMovedBlack;
    }

    private boolean rookHasMoved(PieceColor color, boolean kingSide) {
        if (color == PieceColor.WHITE) {
            return kingSide ? whiteKingSideRookHasMoved : whiteQueenSideRookHasMoved;
        }
        return kingSide ? blackKingSideRookHasMoved : blackQueenSideRookHasMoved;
    }

    private void setRookMoved(PieceColor color, boolean kingSide) {
        if (color == PieceColor.WHITE) {
            if (kingSide) {
                whiteKingSideRookHasMoved = true;
            } else {
                whiteQueenSideRookHasMoved = true;
            }
        } else if (kingSide) {
            blackKingSideRookHasMoved = true;
        } else {
            blackQueenSideRookHasMoved = true;
        }
    }

    public void resetCastlingRights() {
        kingHasMovedWhite = false;
        kingHasMovedBlack = false;
        whiteKingSideRookHasMoved = false;
        whiteQueenSideRookHasMoved = false;
        blackKingSideRookHasMoved = false;
        blackQueenSideRookHasMoved = false;
        enPassantPawn = null;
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
                                && !(isChessPiece(piece)
                                    && positions[toRow][toColumn] != null
                                    && positions[toRow][toColumn].getType() == PieceType.KING)
                                && isValidMove(
                                    positions, piece, fromRow, fromColumn, toRow, toColumn)
                                && (!isChessPiece(piece)
                                    || isLegalChessMove(
                                        positions, piece, fromRow, fromColumn, toRow, toColumn))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean isInCheck(Piece[][] positions, PieceColor color) {
        if (positions == null || color == null) {
            return false;
        }

        for (int row = 0; row < positions.length; row++) {
            if (positions[row] == null) {
                continue;
            }
            for (int column = 0; column < positions[row].length; column++) {
                Piece piece = positions[row][column];
                if (piece != null
                        && piece.getType() == PieceType.KING
                        && piece.getColor() == color) {
                    return isSquareAttacked(
                            positions, row, column, oppositeColor(color), color);
                }
            }
        }
        return false;
    }

    public boolean isCheckmate(Piece[][] positions, PieceColor color) {
        return isInCheck(positions, color) && !hasLegalMove(positions, color);
    }

    public boolean isStalemate(Piece[][] positions, PieceColor color) {
        return !isInCheck(positions, color) && !hasLegalMove(positions, color);
    }

    private boolean isLegalChessMove(
            Piece[][] positions, Piece piece, int fromRow, int fromColumn, int toRow, int toColumn) {
        Piece[][] nextPosition = copyPosition(positions);
        boolean enPassant = isEnPassantMove(
                positions, piece, fromRow, fromColumn, toRow, toColumn);
        if (enPassant) {
            int[] capturedPawn = findPiece(nextPosition, enPassantPawn);
            nextPosition[capturedPawn[0]][capturedPawn[1]] = null;
        }

        if (piece.getType() == PieceType.KING && Math.abs(toColumn - fromColumn) == 2) {
            boolean normalOrientation = fromColumn == 4;
            boolean kingSide = normalOrientation
                    ? toColumn > fromColumn
                    : toColumn < fromColumn;
            int rookFromColumn = normalOrientation
                    ? (kingSide ? 7 : 0)
                    : (kingSide ? 0 : 7);
            int rookToColumn = toColumn - Integer.compare(toColumn, fromColumn);
            nextPosition[fromRow][rookToColumn] = nextPosition[fromRow][rookFromColumn];
            nextPosition[fromRow][rookFromColumn] = null;
        }

        nextPosition[toRow][toColumn] = piece;
        nextPosition[fromRow][fromColumn] = null;
        if (piece.getType() == PieceType.PAWN && toRow == 0) {
            nextPosition[toRow][toColumn] = new Queen(piece.getColor());
        }
        return !isInCheck(nextPosition, piece.getColor());
    }

    private boolean isEnPassantMove(
            Piece[][] positions, Piece piece, int fromRow, int fromColumn, int toRow, int toColumn) {
        if (piece == null
                || piece.getType() != PieceType.PAWN
                || enPassantPawn == null
                || fromRow != 3
                || toRow != 2
                || Math.abs(toColumn - fromColumn) != 1
                || positions[toRow][toColumn] != null) {
            return false;
        }

        int[] vulnerablePawn = findPiece(positions, enPassantPawn);
        return vulnerablePawn != null
                && vulnerablePawn[0] == fromRow
                && vulnerablePawn[1] == toColumn
                && enPassantPawn.getColor() != piece.getColor();
    }

    private boolean isChessPiece(Piece piece) {
        return piece != null
                && piece.getType() != PieceType.CHECKER
                && piece.getType() != PieceType.CHECKER_KING;
    }

    private PieceColor oppositeColor(PieceColor color) {
        return color == PieceColor.WHITE ? PieceColor.BLACK : PieceColor.WHITE;
    }

    private boolean isSquareAttacked(
            Piece[][] positions, int row, int column,
            PieceColor attackerColor, PieceColor kingColor) {
        int pawnDirection = attackerColor == kingColor ? -1 : 1;
        int pawnRow = row - pawnDirection;
        for (int pawnColumn : new int[] {column - 1, column + 1}) {
            if (isInBounds(positions, pawnRow, pawnColumn)) {
                Piece piece = positions[pawnRow][pawnColumn];
                if (piece != null
                        && piece.getColor() == attackerColor
                        && piece.getType() == PieceType.PAWN) {
                    return true;
                }
            }
        }

        int[][] knightOffsets = {
            {-2, -1}, {-2, 1}, {-1, -2}, {-1, 2},
            {1, -2}, {1, 2}, {2, -1}, {2, 1}
        };
        for (int[] offset : knightOffsets) {
            int attackRow = row + offset[0];
            int attackColumn = column + offset[1];
            if (isInBounds(positions, attackRow, attackColumn)) {
                Piece piece = positions[attackRow][attackColumn];
                if (piece != null
                        && piece.getColor() == attackerColor
                        && piece.getType() == PieceType.KNIGHT) {
                    return true;
                }
            }
        }

        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1}, {0, -1},
            {0, 1}, {1, -1}, {1, 0}, {1, 1}
        };
        for (int[] direction : directions) {
            int attackRow = row + direction[0];
            int attackColumn = column + direction[1];
            int distance = 1;
            while (isInBounds(positions, attackRow, attackColumn)) {
                Piece piece = positions[attackRow][attackColumn];
                if (piece != null) {
                    if (piece.getColor() == attackerColor) {
                        boolean diagonal = direction[0] != 0 && direction[1] != 0;
                        if (piece.getType() == PieceType.QUEEN
                                || (diagonal && piece.getType() == PieceType.BISHOP)
                                || (!diagonal && piece.getType() == PieceType.ROOK)
                                || (distance == 1 && piece.getType() == PieceType.KING)) {
                            return true;
                        }
                    }
                    break;
                }
                attackRow += direction[0];
                attackColumn += direction[1];
                distance++;
            }
        }
        return false;
    }

    private Piece[][] copyPosition(Piece[][] positions) {
        Piece[][] copy = new Piece[positions.length][];
        for (int row = 0; row < positions.length; row++) {
            copy[row] = positions[row] == null ? null : positions[row].clone();
        }
        return copy;
    }

    private int[] findPiece(Piece[][] positions, Piece target) {
        if (target == null) {
            return null;
        }
        for (int row = 0; row < positions.length; row++) {
            if (positions[row] == null) {
                continue;
            }
            for (int column = 0; column < positions[row].length; column++) {
                if (positions[row][column] == target) {
                    return new int[] {row, column};
                }
            }
        }
        return null;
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
                || (fromRow == toRow && fromColumn == toColumn)) {
            return false;
        }

        return getCapturedPiece(positions, fromRow, fromColumn, toRow, toColumn) != null
                && movePiece(positions, fromRow, fromColumn, toRow, toColumn);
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
    public boolean Obstacle(Piece[][] positions, int fromRow, int fromColumn, int toRow, int toColumn) {
        if (positions == null
                || !isInBounds(positions, fromRow, fromColumn)
                || !isInBounds(positions, toRow, toColumn)) {
            return false;
        }

        int rowDifference = toRow - fromRow;
        int columnDifference = toColumn - fromColumn;
        if ((rowDifference == 0 && columnDifference == 0)
                || (rowDifference != 0
                    && columnDifference != 0
                    && Math.abs(rowDifference) != Math.abs(columnDifference))) {
            return false;
        }

        int rowStep = Integer.compare(rowDifference, 0);
        int columnStep = Integer.compare(columnDifference, 0);
        int row = fromRow + rowStep;
        int column = fromColumn + columnStep;
        while (row != toRow || column != toColumn) {
            if (!isInBounds(positions, row, column) || positions[row][column] != null) {
                return true;
            }
            row += rowStep;
            column += columnStep;
        }
        return false;
    }
}
