import javax.swing.ImageIcon;
import java.awt.Image;
import javax.swing.JLabel;
//import javax.swing.JFrame;

public class Bishop implements Piece {
    Image image;
    ImageIcon icon;
    JLabel label;
    PieceColor color;

    public Bishop(PieceColor color) {
        // Initialize the Bishop image
        if(color == PieceColor.BLACK){
            if(Util.osIsWindows()) {
                icon = new ImageIcon("img\\bishop.png");
            } else {
                icon = new ImageIcon("img/bishop.png");
            }
        } else {
            if(Util.osIsWindows()) {
                icon = new ImageIcon("img\\white-bishop.png");
            } else {
                icon = new ImageIcon("img/white-bishop.png");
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
        // Implementation for checking if the Bishop can move to the target square
        System.out.println("Checking if Bishop can move to the target square.");
    }

    @Override
    public PieceType getType(){
        return PieceType.BISHOP;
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