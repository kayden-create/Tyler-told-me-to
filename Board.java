import javax.swing.JButton;
import javax.swing.JFrame;
//import javax.swing.ImageIcon;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import java.awt.GridLayout;

public class Board extends JFrame {
    JPanel myboard;
    private JPanel boardArea;
    private JPanel[][] squares;
    private final Piece[][] pieces = new Piece[8][8];
    private final Moving moving = new Moving();
    private PieceColor currentTurn = PieceColor.WHITE;
    private int selectedRow = -1;
    private int selectedColumn = -1;
    private int dragFromRow = -1;
    private int dragFromColumn = -1;
    private Point dragStartPoint;
    private Point dragOffset;
    private final JPanel dragGlassPane = new JPanel(null);
    private JLabel dragImage;
    private JLabel draggedPieceLabel;
    private boolean draggingPiece;
    private boolean suppressClick;
    JButton back;

    private final MouseAdapter pieceClickListener = new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent event) {
            if (suppressClick) {
                suppressClick = false;
                return;
            }
            Point position = findPiecePosition(event.getSource());
            if (position != null) {
                handleSquareClick(position.x, position.y);
            }
        }

        @Override
        public void mousePressed(MouseEvent event) {
            suppressClick = false;
            Point position = findPiecePosition(event.getSource());
            if (position != null && isCurrentTurnPiece(position.x, position.y)) {
                dragFromRow = position.x;
                dragFromColumn = position.y;
                dragStartPoint = event.getPoint();
                draggingPiece = false;
            }
        }

        @Override
        public void mouseDragged(MouseEvent event) {
            if (dragStartPoint != null && event.getPoint().distance(dragStartPoint) >= 5) {
                if (!draggingPiece) {
                    draggingPiece = true;
                    beginPieceDrag(event);
                } else {
                    updateDragImage(event);
                }
            }
        }

        @Override
        public void mouseReleased(MouseEvent event) {
            if (draggingPiece) {
                suppressClick = true;
                finishPieceDrag(event);
            }
            endPieceDrag();
            dragFromRow = -1;
            dragFromColumn = -1;
            dragStartPoint = null;
            draggingPiece = false;
        }
    };

    public Board() {
       
        setTitle("Kayden's Chess Board");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        dragGlassPane.setOpaque(false);
        dragGlassPane.setVisible(false);
        setGlassPane(dragGlassPane);
        back = new JButton("back to menu");
        JLabel name = new JLabel("Player 1");
        JLabel name2 = new JLabel("Player 2");
        JPanel player1 = new JPanel();
        JPanel player2 = new JPanel();
        JPanel left = new JPanel();
        JPanel right = new JPanel();
        name.setForeground(new Color(0, 0, 0));
        name2.setForeground(new Color(0, 0, 0));
        name.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 16));
        name2.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 16));
        player1.add(name);
        player2.add(name2);

        left.add(back);
        left.setPreferredSize(new Dimension(100,100));
        right.setPreferredSize(new Dimension(100,100));
        player1.setBackground(new Color(0, 0, 200));
        player2.setBackground(new Color(200, 0, 0));
        left.setBackground(new Color(200, 200, 200));
        right.setBackground(new Color(200, 200, 200));
        add(player1, BorderLayout.SOUTH);
        add(player2, BorderLayout.NORTH);   
        add(left, BorderLayout.WEST);
        add(right, BorderLayout.EAST);

    }

    public void addPiece(Piece piece, int row, int column) {
        pieces[row][column] = piece;
        if (squares == null) {
            return;
        }
        squares[row][column].removeAll();
        JLabel pieceLabel = piece.drawPiece();
        addPieceListeners(pieceLabel);
        squares[row][column].add(pieceLabel, BorderLayout.CENTER);
        squares[row][column].revalidate();
        squares[row][column].repaint();
    }

    public void setupChess() {
        clearSelection();
        if (boardArea != null) {
            remove(boardArea);
        }
        createBoardChess();
        add(boardArea, BorderLayout.CENTER);
        pack();
        setResizable(true);
        setVisible(true); 
    }
    public void setupCheckers() {
        clearSelection();
        if (boardArea != null) {
            remove(boardArea);
        }
        createBoardCheckers();
        add(boardArea, BorderLayout.CENTER);
        pack();
        setResizable(true);
        setVisible(true); 
    }

    private void createBoardChess() {
        myboard = new JPanel(new GridLayout(8, 8));
        myboard.setPreferredSize(new Dimension(600, 600));
        squares = new JPanel[8][8];

        for (int row = 0; row < 8; row++) {
            for (int column = 0; column < 8; column++) {
                squares[row][column] = new JPanel(new BorderLayout());
                squares[row][column].setBorder(BorderFactory.createEmptyBorder());
                addSquareClickListener(squares[row][column], row, column);
                if ((row + column) % 2 == 0) {
                    squares[row][column].setBackground(new Color(170, 160, 150));
                } else {
                    squares[row][column].setBackground(new Color(40, 30, 30));
                }
                if (pieces[row][column] != null) {
                    JLabel pieceLabel = pieces[row][column].drawPiece();
                    addPieceListeners(pieceLabel);
                    squares[row][column].add(pieceLabel, BorderLayout.CENTER);
                }
                myboard.add(squares[row][column]);
            }
        }
// ? and : work as a if else logic operator
        String[] files = new String[] {"a", "b", "c", "d", "e", "f", "g", "h"};

        String[] ranks = new String[] {"8", "7", "6", "5", "4", "3", "2", "1"};
        JPanel fileLabels = new JPanel(new GridLayout(1, files.length));
        JPanel rankLabels = new JPanel(new GridLayout(ranks.length, 1));
        for (String file : files) {
            fileLabels.add(createCoordinateLabel(file));
        }
        for (String rank : ranks) {
            rankLabels.add(createCoordinateLabel(rank));
        }
        fileLabels.setPreferredSize(new Dimension(600, 24));
        rankLabels.setPreferredSize(new Dimension(24, 600));

        boardArea = new JPanel(new BorderLayout());
        boardArea.add(rankLabels, BorderLayout.WEST);
        boardArea.add(myboard, BorderLayout.CENTER);
        boardArea.add(fileLabels, BorderLayout.SOUTH);

    }
    private void createBoardCheckers() {
        myboard = new JPanel(new GridLayout(8, 8));
        myboard.setPreferredSize(new Dimension(600, 600));
        squares = new JPanel[8][8];

        for (int row = 0; row < 8; row++) {
            for (int column = 0; column < 8; column++) {
                squares[row][column] = new JPanel(new BorderLayout());
                squares[row][column].setBorder(BorderFactory.createEmptyBorder());
                addSquareClickListener(squares[row][column], row, column);
                if ((row + column) % 2 == 0) {
                    squares[row][column].setBackground(new Color(170, 160, 150));
                } else {
                    squares[row][column].setBackground(new Color(40, 30, 30));
                }
                if (pieces[row][column] != null) {
                    JLabel pieceLabel = pieces[row][column].drawPiece();
                    addPieceListeners(pieceLabel);
                    squares[row][column].add(pieceLabel, BorderLayout.CENTER);
                }
                myboard.add(squares[row][column]);
            }
        }

        String[] files = new String[] {"a", "b", "c", "d", "e", "f", "g", "h"};
        String[] ranks = new String[] {"8", "7", "6", "5", "4", "3", "2", "1"};
        JPanel fileLabels = new JPanel(new GridLayout(1, files.length));
        JPanel rankLabels = new JPanel(new GridLayout(ranks.length, 1));
        for (String file : files) {
            fileLabels.add(createCoordinateLabel(file));
        }
        for (String rank : ranks) {
            rankLabels.add(createCoordinateLabel(rank));
        }
        fileLabels.setPreferredSize(new Dimension(600, 24));
        rankLabels.setPreferredSize(new Dimension(24, 600));

        boardArea = new JPanel(new BorderLayout());
        boardArea.add(rankLabels, BorderLayout.WEST);
        boardArea.add(myboard, BorderLayout.CENTER);
        boardArea.add(fileLabels, BorderLayout.SOUTH);

    }
    private void addSquareClickListener(JPanel square, int row, int column) {
        square.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                handleSquareClick(row, column);
            }
        });
    }

    private void handleSquareClick(int row, int column) {
        if (selectedRow == -1) {
            if (isCurrentTurnPiece(row, column)) {
                selectSquare(row, column);
            }
            return;
        }

        if (selectedRow == row && selectedColumn == column) {
            clearSelection();
            return;
        }

        int fromRow = selectedRow;
        int fromColumn = selectedColumn;
        if (moving.movePiece(pieces, fromRow, fromColumn, row, column)) {
            completeMove();
        } else if (isCurrentTurnPiece(row, column)) {
            clearSelection();
            selectSquare(row, column);
        }
    }

    private Point findPiecePosition(Object source) {
        for (int row = 0; row < pieces.length; row++) {
            for (int column = 0; column < pieces[row].length; column++) {
                if (pieces[row][column] != null
                        && pieces[row][column].drawPiece() == source) {
                    return new Point(row, column);
                }
            }
        }
        return null;
    }

    private void finishPieceDrag(MouseEvent event) {
        Point boardPoint = SwingUtilities.convertPoint(
                (Component) event.getSource(), event.getPoint(), myboard);
        Point destination = findSquarePosition(boardPoint);
        if (destination == null) {
            return;
        }

        int fromRow = dragFromRow;
        int fromColumn = dragFromColumn;
        if (isCurrentTurnPiece(fromRow, fromColumn)
                && moving.movePiece(pieces, fromRow, fromColumn, destination.x, destination.y)) {
            completeMove();
        } else {
            clearSelection();
            if (isCurrentTurnPiece(fromRow, fromColumn)) {
                selectSquare(fromRow, fromColumn);
            }
        }
    }
//decides if the it is the turn and actually a piece being clicked
    public boolean isCurrentTurnPiece(int row, int column) {
        return row >= 0
                && row < pieces.length
                && column >= 0
                && column < pieces[row].length
                && pieces[row][column] != null
                && pieces[row][column].getColor() == currentTurn;
             
    }
public PieceColor getCurrentTurn() {
        return currentTurn;
    }
    public void switchTurn() {
        currentTurn = currentTurn == PieceColor.WHITE ? PieceColor.BLACK : PieceColor.WHITE;
    }

    private void completeMove() {
        switchTurn();
        clearSelection();
        rotateBoard();
    }

    private void rotateBoard() {
        for (int row = 0; row < pieces.length / 2; row++) {
            for (int column = 0; column < pieces[row].length; column++) {
                int oppositeRow = pieces.length - 1 - row;
                int oppositeColumn = pieces[row].length - 1 - column;
                Piece piece = pieces[row][column];
                pieces[row][column] = pieces[oppositeRow][oppositeColumn];
                pieces[oppositeRow][oppositeColumn] = piece;
            }
        }
        refreshBoard();
    }

//helps decide how the piece is being moved and if it can be moved to the target square
    private void beginPieceDrag(MouseEvent event) {
        draggedPieceLabel = pieces[dragFromRow][dragFromColumn].drawPiece();
        dragOffset = dragStartPoint;
        dragImage = new JLabel(draggedPieceLabel.getIcon());
        Dimension size = draggedPieceLabel.getSize();
        if (size.width == 0 || size.height == 0) {
            size = draggedPieceLabel.getPreferredSize();
        }
        dragImage.setSize(size);
        dragGlassPane.add(dragImage);
        draggedPieceLabel.setVisible(false);
        dragGlassPane.setVisible(true);
        updateDragImage(event);
    }

    private void updateDragImage(MouseEvent event) {
        if (dragImage == null) {
            return;
        }
        Point mousePosition = SwingUtilities.convertPoint(
                (Component) event.getSource(), event.getPoint(), dragGlassPane);
        dragImage.setLocation(mousePosition.x - dragOffset.x, mousePosition.y - dragOffset.y);
        dragGlassPane.repaint();
    }

    private void endPieceDrag() {
        if (draggedPieceLabel != null) {
            draggedPieceLabel.setVisible(true);
            draggedPieceLabel = null;
        }
        if (dragImage != null) {
            dragGlassPane.remove(dragImage);
            dragImage = null;
        }
        dragOffset = null;
        dragGlassPane.setVisible(false);
    }

    private Point findSquarePosition(Point boardPoint) {
        for (int row = 0; row < squares.length; row++) {
            for (int column = 0; column < squares[row].length; column++) {
                if (squares[row][column].getBounds().contains(boardPoint)) {
                    return new Point(row, column);
                }
            }
        }
        return null;
    }

    private void selectSquare(int row, int column) {
        selectedRow = row;
        selectedColumn = column;
        squares[row][column].setBorder(BorderFactory.createLineBorder(Color.white, 3));
    }

    private void clearSelection() {
        if (selectedRow != -1) {
            squares[selectedRow][selectedColumn].setBorder(BorderFactory.createEmptyBorder());
            selectedRow = -1;
            selectedColumn = -1;
        }
    }

    private void refreshBoard() {
        for (int row = 0; row < squares.length; row++) {
            for (int column = 0; column < squares[row].length; column++) {
                squares[row][column].removeAll();
            }
        }
        for (int row = 0; row < pieces.length; row++) {
            for (int column = 0; column < pieces[row].length; column++) {
                if (pieces[row][column] != null) {
                    JLabel pieceLabel = pieces[row][column].drawPiece();
                    addPieceListeners(pieceLabel);
                    squares[row][column].add(pieceLabel, BorderLayout.CENTER);
                }
                squares[row][column].revalidate();
                squares[row][column].repaint();
            }
        }
    }

    private void addPieceListeners(JLabel pieceLabel) {
        pieceLabel.removeMouseListener(pieceClickListener);
        pieceLabel.addMouseListener(pieceClickListener);
        pieceLabel.removeMouseMotionListener(pieceClickListener);
        pieceLabel.addMouseMotionListener(pieceClickListener);
    }

    private JLabel createCoordinateLabel(String coordinate) {
        JLabel label = new JLabel(coordinate, JLabel.CENTER);
        label.setForeground(Color.BLACK);
        return label;
    }

    void undisplay() {
        setVisible(false);
    }
}
