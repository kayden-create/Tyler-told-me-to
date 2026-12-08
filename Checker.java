import javax.swing.ImageIcon;
import java.awt.Image;
import javax.swing.JLabel;
//import javax.swing.JFrame;

public class Checker implements Piece {
    Image image;
    ImageIcon icon;
    JLabel label;
    PieceColor color;

    public Checker(PieceColor color) {
        // Initialize the pawn image
        if(color == PieceColor.BLACK){
            if(Util.osIsWindows()) {
                icon = new ImageIcon("img\\checker.png");
            } else {
                icon = new ImageIcon("img/checker.png");
            }
        } else {
            if(Util.osIsWindows()) {
                icon = new ImageIcon("img\\white-checker.png");
            } else {
                icon = new ImageIcon("img/white-checker.png");
            }
        }

        image = icon.getImage();
        icon = new ImageIcon(image.getScaledInstance(50, 50, java.awt.Image.SCALE_SMOOTH));
        label = new JLabel(icon);
        this.color = color;
    }

    @Override
    public JLabel drawPiece() {
        return label;
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        label.setBounds(x, y, width, height);
    }

    @Override
    public void canMove(/*Put in target square to move to */) {
        // Implementation for checking if the knight can move to the target square
        System.out.println("Checking if knight can move to the target square.");
    }

    @Override
    public PieceType getType(){
        return PieceType.CHECKER;
    }

    @Override
    public PieceColor getColor(){
        return color;
    }
    public PieceType setType(PieceType type) {
        PieceType oldType = getType();
        return oldType;
    }
}