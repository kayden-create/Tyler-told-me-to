//import java.util.Scanner;
//import java.util.Random;
//import javax.swing.JFrame;
//import java.awt.Color;

public class Game {

    public static void main(String [] args){
        Piece pieces[][] = new Piece[2][16];
        
        //Scanner scan = new Scanner(System.in);
        //Random rand = new Random();
        //JFrame frame = new JFrame("Game Window");   
        Board board = new Board();
        Menu menu = new Menu();

        
        menu.display();
       
    
        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 16; j++) {
                if(i == 0) {
                    if(j== 0 || j == 7) {
                        pieces[i][j] = new Rook(PieceColor.BLACK);
                    } else if(j == 1 || j == 6) {
                        pieces[i][j] = new Knight(PieceColor.BLACK);
                    } else if(j == 2 || j == 5) {
                        pieces[i][j] = new Bishop(PieceColor.BLACK);
                    } else if(j == 3) {
                        pieces[i][j] = new Queen(PieceColor.BLACK); 
                    } else if(j == 4) {
                        pieces[i][j] = new King(PieceColor.BLACK); 
                    } else {
                        pieces[i][j] = new Pawn(PieceColor.BLACK);
                    }
                    if(j < 8) {
                        pieces[i][j].setBounds(118 + 71 * j, 116 + 71 * i, 50, 50); // Set bounds for each piece
                    } else {
                        pieces[i][j].setBounds(118 + 71 * (j - 8), 116 + 71 * (i + 1), 50, 50); // Set bounds for each piece
                    }
                    board.add(pieces[i][j].drawPiece());
                    // Initialize pieces for player 1
                }
                else {
                    if(j== 8 || j == 15) {
                        pieces[i][j] = new Rook(PieceColor.WHITE);
                    } else if(j == 9 || j == 14) {
                        pieces[i][j] = new Knight(PieceColor.WHITE);
                    } else if(j == 10 || j == 13) {
                        pieces[i][j] = new Bishop(PieceColor.WHITE);
                    } else if(j == 11) {
                        pieces[i][j] = new Queen(PieceColor.WHITE);
                    } else if(j == 12) {
                        pieces[i][j] = new King(PieceColor.WHITE); 
                    } else {
                        pieces[i][j] = new Pawn(PieceColor.WHITE);
                    }                    if(j < 8) {
                        pieces[i][j].setBounds(118 + 71 * j,447 + 71 * i, 50, 50); // Set bounds for each piece
                    } else {
                        pieces[i][j].setBounds(118 + 71 * (j - 8), 447 + 71 * (i + 1), 50, 50); // Set bounds for each piece
                    }
                    board.add(pieces[i][j].drawPiece());
                    // Initialize pieces for player 2
                }

            }
        }
        
        menu.button.addActionListener(e -> {
            System.out.println("Chess Game Started");
            board.setup();
            menu.undisplay(); // Close the start window
        });

         menu.button2.addActionListener(e -> {
            System.out.println("Checkers Game Started");
            board.setup();
            menu.undisplay();// Close the start window
        });
        
        menu.button3.addActionListener(e -> {
            System.out.println("game exited");
            System.exit(0); // Exit the game
            menu.undisplay();
        });

        board.back.addActionListener(e -> {
            menu.display(); 
            board.undisplay(); // Close the board window 
    
        });
        

           // scan.close();
    }

}
