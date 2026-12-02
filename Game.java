//import java.util.Scanner;
import java.util.Random;
//import javax.swing.JFrame;
//import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
public class Game {
    public static void main(String [] args){
        Piece pieces[][] = new Piece[8][8];
        Random rand = new Random();
        boolean playerIsWhite;
        boolean player1Turn = true;
        //Scanner scan = new Scanner(System.in);
        //Random rand = new Random();
        //JFrame frame = new JFrame("Game Window");   
        Board board = new Board();
        Menu menu = new Menu();

        
        menu.display();
       playerIsWhite = rand.nextBoolean();
       board.setStartingTurn(playerIsWhite ? PieceColor.WHITE : PieceColor.BLACK);
    if(playerIsWhite == true) {
        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 8; j++) {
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
                    }
                }
                    if(i==1) {
                        pieces[i][j] = new Pawn(PieceColor.BLACK);
                    }
                    board.addPiece(pieces[i][j], i, j);
                    // Initialize pieces for player 1
                }
            }
            for(int i = 6; i < 8; i++) {
                for(int j = 0; j < 8; j++) {
                    if(i == 7) {
                        if(j == 0 || j == 7) {
                            pieces[i][j] = new Rook(PieceColor.WHITE);
                        } else if(j == 1 || j == 6) {
                            pieces[i][j] = new Knight(PieceColor.WHITE);
                        } else if(j == 2 || j == 5) {
                            pieces[i][j] = new Bishop(PieceColor.WHITE);
                        } else if(j == 3) {
                            pieces[i][j] = new Queen(PieceColor.WHITE);
                        } else if(j == 4) {
                            pieces[i][j] = new King(PieceColor.WHITE);
                        }
                    } else if(i == 6) {
                        pieces[i][j] = new Pawn(PieceColor.WHITE);
                    }
                    board.addPiece(pieces[i][j], i, j);
                    // Initialize pieces for player 2
                }

            }
        }
            if(playerIsWhite == false) {
        for(int i = 6; i < 8; i++) {
            for(int j = 0; j < 8; j++) {
                if(i == 7) {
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
                    }
                }
                    if(i==6) {
                        pieces[i][j] = new Pawn(PieceColor.BLACK);
                    }
                    board.addPiece(pieces[i][j], i, j);
                    // Initialize pieces for player 1
                }
            }
            for(int i = 0; i < 2; i++) {
                for(int j = 0; j < 8; j++) {
                    if(i == 0) {
                        if(j == 0 || j == 7) {
                            pieces[i][j] = new Rook(PieceColor.WHITE);
                        } else if(j == 1 || j == 6) {
                            pieces[i][j] = new Knight(PieceColor.WHITE);
                        } else if(j == 2 || j == 5) {
                            pieces[i][j] = new Bishop(PieceColor.WHITE);
                        } else if(j == 3) {
                            pieces[i][j] = new Queen(PieceColor.WHITE);
                        } else if(j == 4) {
                            pieces[i][j] = new King(PieceColor.WHITE);
                        }
                    } else if(i == 1) {
                        pieces[i][j] = new Pawn(PieceColor.WHITE);
                    }
                    board.addPiece(pieces[i][j], i, j);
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
