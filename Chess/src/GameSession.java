import java.util.Arrays;
import java.util.Scanner;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Popup;
import javafx.stage.Stage;
//Holds game session actions
//initializes board
public class GameSession {
	//initialize board creates a chess board pattern, black is #, white is *
	public Tile[][] debugBoard(){
		Tile[][] board = new Tile[8][8];
		boolean poundSign = true;
		for(int i = 0;i<board.length;i++) {
			poundSign = !poundSign;
			for(int j = 0;j<board[i].length;j++) {
				board[i][j] = new Tile();
				if(!poundSign) {
					board[i][j].setDisplay("*");
					poundSign = true;
				}
				else {
					board[i][j].setDisplay("#");
					poundSign = false;
				}
			}
		}
		//add white King
		board[7][4].setPiece(new King(7,4,"White",board));
		//add black King
		board[0][4].setPiece(new King(0,4,"Black",board));
		return board;
	}
	public Tile[][] initializeBoard() {
		Tile[][] board = new Tile[8][8];
		boolean poundSign = true;
		for(int i = 0;i<board.length;i++) {
			poundSign = !poundSign;
			for(int j = 0;j<board[i].length;j++) {
				board[i][j] = new Tile();
				if(!poundSign) {
					board[i][j].setDisplay("*");
					poundSign = true;
				}
				else {
					board[i][j].setDisplay("#");
					poundSign = false;
				}
			}
		}
		//we have now added all the squares, now we must add pieces
		//add in white pawns
		for(int i =0; i < board[6].length;i++) {
			board[6][i].setPiece(new Pawn(6,i,"White",board));
		}
		//add white rooks
		board[7][0].setPiece(new Rook(7,0,"White",board));
		board[7][7].setPiece(new Rook(7,7,"White",board));
		
		//add white knights
		board[7][1].setPiece(new Knight(7,1,"White",board));
		board[7][6].setPiece(new Knight(7,6,"White",board));
		
		//add white bishops
		board[7][2].setPiece(new Bishop(7,2,"White",board));
		board[7][5].setPiece(new Bishop(7,5,"White",board));
		
		//add white Queen
		board[7][3].setPiece(new Queen(7,3,"White",board));
		
		//add white King
		board[7][4].setPiece(new King(7,4,"White",board));
		
		//add in black pawns
		for(int i =0; i < board[1].length;i++) {
			board[1][i].setPiece(new Pawn(1,i,"Black",board));
		}
		
		//add black rooks
		board[0][0].setPiece(new Rook(0,0,"Black",board));
		board[0][7].setPiece(new Rook(0,7,"Black",board));
		
		//add black knights
		board[0][1].setPiece(new Knight(0,1,"Black",board));
		board[0][6].setPiece(new Knight(0,6,"Black",board));
		
		//add black bishops
		board[0][2].setPiece(new Bishop(0,2,"Black",board));
		board[0][5].setPiece(new Bishop(0,5,"Black",board));
		
		//add black Queen
		board[0][3].setPiece(new Queen(0,3,"Black",board));
				
		//add black King
		board[0][4].setPiece(new King(0,4,"Black",board));
		
		return board;
	}
	public static boolean Equals(Tile[][]b1, Tile[][]b2) {
		if(b1.length!=b2.length) {
			return false;
		}
		for(int i = 0; i < b1.length;i++) {
			if(b1[i].length!=b2[i].length) {
				return false;
			}
			else {
				for(int j = 0; j < b1[i].length;j++) {
					if(!b1[i][j].getDisplay().equals(b2[i][j].getDisplay())) {
						return false;
					}
				}
			}
		}
		return true;
	}
	//checks cardinal directions, vectors are formatted as (ydir, xdir)
	public static boolean checkCardinal(Tile[][]board,Piece k, int yAxis,int xAxis, int[] dir) {
		int i = yAxis + dir[0];
		int j = xAxis + dir[1];
		while(validIndex(i,j)) {
			if(board[i][j].getPiece()!=null) {
				if(board[i][j].getPiece().getColor()!=k.getColor()) {
					if(board[i][j].getPiece().getName().equals("Queen")||board[i][j].getPiece().getName().equals("Rook")) {
						return true;
					}
					else {
						return false;
					}
				}
				else {
					return false;
				}
			}
			else {
				i = i + dir[0];
				j = j + dir[1];
			}
		}
		return false;
	}
	//checks diagonal directions, vectors are formatted as (ydir, xdir)
	public static boolean checkDiagonal(Tile[][]board,Piece k, int yAxis,int xAxis, int[] dir) {
		int i = yAxis + dir[0];
		int j = xAxis + dir[1];
		while(validIndex(i,j)) {
			if(board[i][j].getPiece()!=null) {
				if(board[i][j].getPiece().getColor()!=k.getColor()) {
					if(board[i][j].getPiece().getName().equals("Queen")||board[i][j].getPiece().getName().equals("Bishop")) {
						return true;
					}
					else {
						return false;
					}
				}
				else {
					return false;
				}
			}
			else {
				i = i + dir[0];
				j = j + dir[1];
			}
		}
		return false;
	}
	//checks if knight can check king
	public static boolean knightCheck(Tile[][]board,Piece k, int yAxis, int xAxis, int[][]dir) {
		for(int i = 0; i <dir.length;i++) {
			if(validIndex(yAxis+dir[i][0],xAxis+dir[i][1])) {
				if(board[yAxis+dir[i][0]][xAxis+dir[i][1]].getPiece()!=null) {
					if(board[yAxis+dir[i][0]][xAxis+dir[i][1]].getPiece().getColor()!=k.getColor()) {
						if(board[yAxis+dir[i][0]][xAxis+dir[i][1]].getPiece().getName().equals("Knight")) {
							return true;
						}
					}
				}
			}
		}
		return false;
	}
	//check if pawn can check king
	public static boolean pawnCheck(Tile[][]board, Piece k, int yAxis, int xAxis) {
		int dir;
		if(k.getColor()) {
			dir = 1;
		}
		else {
			dir = -1;
		}
		if(validIndex(yAxis+dir,xAxis+1)) {
			if(board[yAxis+dir][xAxis+1].getPiece()!=null&&board[yAxis+dir][xAxis+1].getPiece().getColor()!=k.getColor()){
				if(board[yAxis+dir][xAxis+1].getPiece().getName().equals("Pawn")){
					return true;
				}
			}
		}
		if(validIndex(yAxis+dir,xAxis-1)) {
			if(board[yAxis+dir][xAxis-1].getPiece()!=null&&board[yAxis+dir][xAxis-1].getPiece().getColor()!=k.getColor()){
				if(board[yAxis+dir][xAxis-1].getPiece().getName().equals("Pawn")){
					return true;
				}
			}
		}
		return false;
	}
	//check if king checks other king, this is for seeing if that illegal move was played so board will reset to previous state
	public static boolean kingCheck(Tile[][]board, Piece k, int yAxis, int xAxis, int[][]dir) {
		for(int i = 0; i < dir.length;i++) {
			if(validIndex(yAxis+dir[i][0],xAxis+dir[i][1])) {
				if(board[yAxis+dir[i][0]][xAxis+dir[i][1]].getPiece()!=null) {
					if(board[yAxis+dir[i][0]][xAxis+dir[i][1]].getPiece().getName().equals("King")) {
						return true;
					}
				}
			}
		}
		return false;
	}
	//return true if king's current position is vulnerable to getting king captured, false otherwise
	public static boolean check(Tile[][]board,boolean color, int yAxis, int xAxis) {
		Piece k = getKing(color,board);
		//check left horizontal of king
		int[] dir = {0,-1};
		if(checkCardinal(board,k,yAxis,xAxis,dir)) {
			return true;
		}
		
		//right horizontal of king, dir is now {0,1}
		dir[1] = 1;
		if(checkCardinal(board, k, yAxis, xAxis,dir)) {
			return true;
		}
		
		//top vertical of king, dir is now {-1,0}
		dir[0]=-1;
		dir[1]=0;
		if(checkCardinal(board,k, yAxis,xAxis,dir)) {
			return true;
		}
		
		//bottom vertical of king, dir is now {1,0}
		dir[0]=1;
		if(checkCardinal(board,k,yAxis,xAxis,dir)) {
			return true;
		}
		
		//top right diagonal of king, dir is now (-1,1)
		dir[0]=-1;
		dir[1]=1;
		if(checkDiagonal(board,k,yAxis,xAxis,dir)) {
			return true;
		}
		//top left diagonal, dir is now (-1,-1)
		dir[1]=-1;
		if(checkDiagonal(board,k,yAxis,xAxis,dir)) {
			return true;
		}
		
		//bottom left diagonal, dir is now {1,-1}
		dir[0]=1;
		if(checkDiagonal(board,k,yAxis,xAxis,dir)) {
			return true;
		}
		
		//bottom right diagonal, dir is now {1,1}
		dir[1]=1;
		if(checkDiagonal(board,k,yAxis,xAxis,dir)) {
			return true;
		}

		//knight check
		int[][] possibleKnightPos = {{-2,-1},{-2,1},{-1,2},{1,2},{2,1},{2,-1},{1,-2},{-1,-2}};
		if(knightCheck(board,k,yAxis,xAxis,possibleKnightPos)) {
			return true;
		}

		//pawn check
		if(pawnCheck(board,k,yAxis,xAxis)) {
			return true;
		}
		
		//king check
		int[][]adjPos = {{-1,0},{-1,1},{0,1},{1,1},{1,0},{1,-1},{0,-1},{-1,-1}};
		if(kingCheck(board,k,yAxis,xAxis,adjPos)) {
			return true;
		}
		//all possibilities have been checked
		return false;
	}
	//see if a tile is out of bounds
	private static boolean validIndex(int yAxis, int xAxis) {
		return (0<=yAxis &&yAxis<=7)&&(0<=xAxis && xAxis<=7);
	}
	//get instance of king
	public static Piece getKing(boolean c,Tile[][] board) {
		for(int i = 0; i < board.length;i++) {
			for(int j = 0; j < board[i].length;j++) {
				if(board[i][j].getPiece()!=null&&board[i][j].getPiece().getName().equals("King")&&board[i][j].getPiece().getColor()==c) {
					return board[i][j].getPiece();
				}
			}
		}
		throw new RuntimeException("King not found");
	}
	//checks for CheckMate
	public static boolean checkMate(Tile[][]board, boolean color, int yAxis, int xAxis) {
		//if true, king must move
		if(check(board,color,yAxis,xAxis)) {
			int[][]moves = {{-1,0},{-1,1},{0,1},{1,1},{1,0},{1,-1},{0,-1},{-1,-1}};
			for(int i =0; i < moves.length;i++) {
				if(validIndex(yAxis + moves[i][0],xAxis + moves[i][1])) {
					if(!check(board,color,yAxis+moves[i][0],xAxis+moves[i][1])) {
						return false;
					}
				}
			}
			return true;
		}
		else {
			return false;
		}
	}
	public static Tile[][] kingSideCastle(Tile[][]board,boolean color){
		int n;
		if(!color) {
			n = 7;
		}
		else {
			n=0;
		}
			if((board[n][4].getPiece()!=null&&board[7][4].getPiece().getName().equals("King"))&&(board[7][7].getPiece()!=null&&board[7][7].getPiece().getName().equals("Rook"))) {
				Piece k = board[n][4].getPiece();
				Piece r = board[n][7].getPiece();
				
				if((!((King) board[n][4].getPiece()).getMove())&&(!((Rook)board[n][7].getPiece()).getMove())) {
					if(board[n][5].getPiece()==null&&board[n][6].getPiece()==null) {
						for(int i =4;i<8;i++) {
							if(check(board,color,n,i)) {
								return board;
							}
						}
						board[n][4].setDisplay(board[n][4].getPiece().getTile());
						board[n][6].setPiece(board[n][4].getPiece());
						board[n][4].setPiece(null);
						board[n][6].getPiece().tile = board[n][6].getDisplay();
						board[n][6].setDisplay(((King)board[n][6].getPiece()).rep);
						
						board[n][7].setDisplay(board[n][7].getPiece().getTile());
						board[n][5].setPiece(board[n][7].getPiece());
						board[n][7].setPiece(null);
						board[n][5].getPiece().tile = board[n][5].getDisplay();
						board[n][5].setDisplay(((Rook)board[n][5].getPiece()).rep);
						((King)board[n][6].getPiece()).hasMoved=true;
						((Rook)board[n][5].getPiece()).hasMoved=true;
						return board;
					}
					
					else {
						return board;
					}
				}
				
				else {
					return board;
				}
			}
			
			else {
				return board;
			}
	}
	public static Tile[][] queenSideCastle(Tile[][]board,boolean color){
		int n;
		if(!color) {
			n = 7;
		}
		else {
			n=0;
		}
			if((board[n][4].getPiece()!=null&&board[7][4].getPiece().getName().equals("King"))&&(board[7][7].getPiece()!=null&&board[7][7].getPiece().getName().equals("Rook"))) {
				Piece k = board[n][4].getPiece();
				Piece r = board[n][7].getPiece();
				
				if(!(((King) board[n][4].getPiece()).getMove())&&!(((Rook)board[n][7].getPiece()).getMove())) {
					if(board[n][1].getPiece()==null&&board[n][2].getPiece()==null&&board[n][3].getPiece()==null) {
						for(int i =4;i>-1;i--) {
							if(check(board,color,n,i)) {
								return board;
							}
						}
						board[n][4].setDisplay(board[n][4].getPiece().getTile());
						board[n][2].setPiece(board[n][4].getPiece());
						board[n][4].setPiece(null);
						board[n][2].getPiece().tile = board[n][2].getDisplay();
						board[n][2].setDisplay(((King)board[n][2].getPiece()).rep);
						
						board[n][0].setDisplay(board[n][0].getPiece().getTile());
						board[n][3].setPiece(board[n][0].getPiece());
						board[n][0].setPiece(null);
						board[n][3].getPiece().tile = board[n][3].getDisplay();
						board[n][3].setDisplay(((Rook)board[n][3].getPiece()).rep);
						((King)board[n][2].getPiece()).hasMoved=true;
						((Rook)board[n][3].getPiece()).hasMoved=true;
						return board;
					}
					
					else {
						return board;
					}
				}
				
				else {
					return board;
				}
			}
			
			else {
				return board;
			}
	}
	public Tile[][] tryMove(Tile[][] currentBoard, int fromCol, int fromRow, int toCol, int toRow, boolean isBlackTurn,Stage s) {
	    // Or pass/track your stateful board array
		String color, otherColor;
		if(isBlackTurn) {
    		color = "Black";
    		otherColor = "White";
    	}
    	else {
    		color = "White";
    		otherColor = "Black";
    	}
		Piece king = getKing(!isBlackTurn,currentBoard);
	    Piece movingPiece = currentBoard[fromRow][fromCol].getPiece();
	    //check for which color is moving
	    if (movingPiece == null || movingPiece.getColor() != isBlackTurn) {
	        return null; // Signals invalid turn attempt or empty selection
	    }

	    // 1. Deep clone the board layout just like your CLI loop does
	    Tile[][] oldBoard = new Tile[8][8];
	    for (int i = 0; i < 8; i++) {
	        for (int j = 0; j < 8; j++) {
	            oldBoard[i][j] = new Tile();
	            oldBoard[i][j].setDisplay(currentBoard[i][j].getDisplay());
	            oldBoard[i][j].setPiece(currentBoard[i][j].getPiece());
	        }
	    }

	    // 2. Map coordinates to the algebraic format your Piece.move expects
	    char colChar = (char) ('A' + toCol);
	    int rowNum = 8 - toRow;
	    Tile[][] testingBoard;
	    String algebraicDestination = "" + colChar + rowNum;

	    // 3. Process the backend simulation
	    if(fromCol==4&&toCol==7&&((fromRow==0&&toRow==0)||(fromRow==7&&toRow==7))) {
	    	testingBoard = kingSideCastle(currentBoard,isBlackTurn);
	    }
	    else if(fromCol==4&&toCol==0&&((fromRow==0&&toRow==0)||(fromRow==7&&toRow==7))) {
	    	testingBoard = queenSideCastle(currentBoard,isBlackTurn);
	    }
	    else {
	    	testingBoard = movingPiece.move(algebraicDestination, currentBoard);	
	    }
	    
	    // 4. Retrieve king's location using your existing getKing utility
	    Piece k = getKing(isBlackTurn, testingBoard);
	    int xAxis = k.getXPos();
	    int yAxis = k.getYPos();
	    //5. check if king is in checkmate
	    if(checkMate(currentBoard,!isBlackTurn,king.yPos,king.xPos)) {
	    	Popup p = new Popup();
		    Label l = new Label(otherColor + " King is in Checkmate, " + color+ " wins\n Hit button to play again, or close application");
			l.setStyle("-fx-background-color: white; -fx-padding: 10px; -fx-border-color: black;");
			Button playAgain = new Button("Play Again");
			Button close = new Button("Close");
			playAgain.setOnAction(event-> {
				GUI g = new GUI();
				g.start(s);
				p.hide();
			});
			close.setOnAction(event-> {
				System.exit(0);
			});
			VBox title = new VBox();
			HBox buttons = new HBox();
			buttons.setAlignment(Pos.CENTER);
			title.setStyle("-fx-background-color: white;");
			title.getChildren().add(l);
			buttons.getChildren().add(playAgain);
			buttons.getChildren().add(close);
			title.getChildren().add(buttons);
			p.getContent().add(title);
			p.show(s);
			return testingBoard;
	    }
	    // 6. Enforce rules conditions exactly matching your console loop
	    if (Equals(testingBoard, oldBoard)) {
	        return null; // Move didn't alter layout state -> illegal
	    }
	    return testingBoard; // Success! Return the fresh mutated board state
	    
	}
	public void checkPromotion(Tile[][]testingBoard,Stage s) {
		for(int i = 0; i < testingBoard[0].length;i++) {
	    	if(testingBoard[0][i].getPiece()!=null&&testingBoard[0][i].getPiece().getName().equals("Pawn")&&!testingBoard[0][i].getPiece().getColor()) {
	    		testingBoard[0][i].getPiece().Promote(testingBoard,s);
	    	}
	    	if(testingBoard[7][i].getPiece()!=null&&testingBoard[7][i].getPiece().getName().equals("Pawn")&&testingBoard[0][i].getPiece().getColor()) {
	    		testingBoard[7][i].getPiece().Promote(testingBoard,s);
	    	}
	    }
	}
}
