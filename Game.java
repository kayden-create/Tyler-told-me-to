//import java.util.Scanner;
import java.awt.Dimension;
import java.util.Random;
//import javax.swing.JFrame;
//import java.awt.Color;
public class Game {
    private boolean isChess;

    private void setupGame(Board board, boolean chess) {
        isChess = chess;
        if (isChess) {
            board.setupChess();
        } else {
            board.setupCheckers();
        }
    }

    public static void main(String [] args){
        Piece pieces[][] = new Piece[8][8];
        Random rand = new Random();
        boolean playerIsWhite;
        Board chessBoard = new Board();
        Board checkersBoard = new Board();
        Menu menu = new Menu();
        Game game = new Game();
        chessBoard.setMinimumSize(new Dimension(620 , 550));
        checkersBoard.setMinimumSize(new Dimension(620 , 550));
        menu.display();
       playerIsWhite = rand.nextBoolean();
       chessBoard.setMainPlayerWhite(playerIsWhite);
       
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
                    chessBoard.addPiece(pieces[i][j], i, j);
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
                    chessBoard.addPiece(pieces[i][j], i, j);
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
                    } else if(j == 4) {
                        pieces[i][j] = new Queen(PieceColor.BLACK); 
                    } else if(j == 3) {
                        pieces[i][j] = new King(PieceColor.BLACK); 
                    }
                }
                    if(i==6) {
                        pieces[i][j] = new Pawn(PieceColor.BLACK);
                    }
                    chessBoard.addPiece(pieces[i][j], i, j);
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
                        } else if(j == 4) {
                            pieces[i][j] = new Queen(PieceColor.WHITE);
                        } else if(j == 3) {
                            pieces[i][j] = new King(PieceColor.WHITE);
                        }
                    } else if(i == 1) {
                        pieces[i][j] = new Pawn(PieceColor.WHITE);
                    }
                    chessBoard.addPiece(pieces[i][j], i, j);
                    // Initialize pieces for player 2
                }

            }
        }

        //sets up the checkers board with pieces
        if(playerIsWhite == true) {
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 8; j++) {
               if((i + j) % 2 == 1) {
                    pieces[i][j] = new Checker(PieceColor.BLACK);
                    checkersBoard.addPiece(pieces[i][j], i, j);
                    // Initialize pieces for player 1
                }
            }
        }
            for(int i = 5; i < 8; i++) {
                for(int j = 0; j < 8; j++) {
             if((i + j) % 2 == 1) {
                    pieces[i][j] = new Checker(PieceColor.WHITE);
                    checkersBoard.addPiece(pieces[i][j], i, j);
                    // Initialize pieces for player 2
                }
              }
            }
        }
            if(playerIsWhite == false) {
        for(int i = 5; i < 8; i++) {
            for(int j = 0; j < 8; j++) {
                if ((i + j) % 2 == 1) {
                    pieces[i][j] = new Checker(PieceColor.BLACK);
                    checkersBoard.addPiece(pieces[i][j], i, j);
                    // Initialize pieces for player 1
                }
            }
            }
            for(int i = 0; i < 3; i++) {
                for(int j = 0; j < 8; j++) {
                  if ((i + j) % 2 == 1) {  
                    pieces[i][j] = new Checker(PieceColor.WHITE);
                    checkersBoard.addPiece(pieces[i][j], i, j);
                    // Initialize pieces for player 2
                }
                }
            }
        }
        menu.button.addActionListener(e -> {
            System.out.println("Chess Game Started");
            game.setupGame(chessBoard, true);
            menu.undisplay(); // Close the start window
        });

         menu.button2.addActionListener(e -> {
            System.out.println("Checkers Game Started");
            game.setupGame(checkersBoard, false);
            menu.undisplay();// Close the start window
        });
        
        menu.button3.addActionListener(e -> {
            System.out.println("game exited");
            System.exit(0); // Exit the game
            menu.undisplay();
        });

        java.awt.event.ActionListener returnToMenu = e -> {
            menu.display(); 
            chessBoard.undisplay();
            checkersBoard.undisplay(); // Close the board window 
        };
        chessBoard.back.addActionListener(returnToMenu);
        checkersBoard.back.addActionListener(returnToMenu);
        

           // scan.close();
    }

}
