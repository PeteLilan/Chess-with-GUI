//implementation of king

import javafx.scene.control.Label;
import javafx.stage.Popup;

public class King extends Piece{
	//bool determines color, false=white, true=black
		boolean color,hasMoved,inCheck;
		String rep;
		String tile,name;
		//king definition, I want to still know what tile my representation of pawn is overriding, and I'll need to know color
		public King(int yPos, int xPos, String teamColor, Tile[][]board) {
			this.xPos = xPos;
			this.yPos = yPos;
			name = "King";
			if(teamColor.equals("White")) {
				color = false;
				rep = "K";
			}
			if(teamColor.equals("Black")) {
				color = true;
				rep = "k";
			}
			tile = board[yPos][xPos].getDisplay();
			board[yPos][xPos].setDisplay(rep);
			hasMoved=false;
			}
		
		public String getName() {
			return name;
		}
		
		public boolean getMove() {
			return hasMoved;
		}
		public String getTile() {
			return tile;
		}
		
		public boolean getColor() {
			return color;
		}
		
		public Tile[][] move(String pos, Tile[][]board) {
			
			int x,y;
			x = -1;
			y=-1;
			if(pos.length()!=2) {
				System.out.println("Invalid move");
				return board;
			}
			else {
				String strXPos = pos.substring(0,1).toUpperCase();
				switch(strXPos){
					case "A":
						x = 0;
						break;
				
					case "B":
						x = 1;
						break;
					
					case "C":
						x = 2;
						break;
					
					case "D":
						x = 3;
						break;
					
					case "E":
						x = 4;
						break;
					
					case "F":
						x = 5;
						break;
					
					case "G":
						x = 6;
						break;
				
					case "H":
						x = 7;
						break;

					default:
						System.out.println("Invalid Position");
						return board;
				}
				y = Integer.valueOf(pos.substring(1,2));
				
				if(y > 8 || y < 1) {
					System.out.println("Invalid move");
					return board;
				}
				y=8-y;
				if(board[y][x].getPiece()!= null && board[y][x].getDisplay().toUpperCase().equals(board[y][x].getDisplay())&&!color) {
					
					return board;
				}
				
				else if(board[y][x].getPiece()!= null && board[y][x].getDisplay().toLowerCase().equals(board[y][x].getDisplay())&&color) {
					
					return board;
				}
				if(check(board,color,y,x)) {
					inCheck=true;
				}
				if(Math.abs(xPos-x)<=1&&Math.abs(yPos-y)<=1&&!check(board,color,y,x)) {
					board[yPos][xPos].setDisplay(tile);
					if(board[y][x].getPiece()==null) {
						tile = board[y][x].getDisplay();
					}
					else {
						tile = board[y][x].getPiece().getTile();
					}
					board[y][x].setPiece(board[yPos][xPos].getPiece());
					board[y][x].setDisplay(rep);
					board[yPos][xPos].setPiece(null);
					yPos = y;
					xPos = x;
					hasMoved = true;
					return board;
				}
				
				else {
					return board;
				}
			}
		}
		//checks cardinal directions, vectors are formatted as (ydir, xdir)
		public boolean checkCardinal(Tile[][]board,int yAxis,int xAxis, int[] dir) {
			int i = yAxis + dir[0];
			int j = xAxis + dir[1];
			while(validIndex(i,j)) {
				if(board[i][j].getPiece()!=null) {
					if(board[i][j].getPiece().getColor()!=color) {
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
		public boolean checkDiagonal(Tile[][]board, int yAxis,int xAxis, int[] dir) {
			int i = yAxis + dir[0];
			int j = xAxis + dir[1];
			while(validIndex(i,j)) {
				if(board[i][j].getPiece()!=null) {
					if(board[i][j].getPiece().getColor()!=color) {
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
		public boolean knightCheck(Tile[][]board, int yAxis, int xAxis, int[][]dir) {
			for(int i = 0; i <dir.length;i++) {
				if(validIndex(yAxis+dir[i][0],xAxis+dir[i][1])) {
					if(board[yAxis+dir[i][0]][xAxis+dir[i][1]].getPiece()!=null) {
						if(board[yAxis+dir[i][0]][xAxis+dir[i][1]].getPiece().getColor()!=color) {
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
		public boolean pawnCheck(Tile[][]board, int yAxis, int xAxis) {
			int dir;
			if(color) {
				dir = 1;
			}
			else {
				dir = -1;
			}
			if(validIndex(yAxis+dir,xAxis+1)) {
				if(board[yAxis+dir][xAxis+1].getPiece()!=null&&board[yAxis+dir][xAxis+1].getPiece().getColor()!=color){
					if(board[yAxis+dir][xAxis+1].getPiece().getName().equals("Pawn")){
						return true;
					}
				}
			}
			if(validIndex(yAxis+dir,xAxis-1)) {
				if(board[yAxis+dir][xAxis-1].getPiece()!=null&&board[yAxis+dir][xAxis-1].getPiece().getColor()!=color){
					if(board[yAxis+dir][xAxis-1].getPiece().getName().equals("Pawn")){
						return true;
					}
				}
			}
			return false;
		}
		//check if king checks other king, this is for seeing if that illegal move was played so board will reset to previous state
		public boolean kingCheck(Tile[][]board, int yAxis, int xAxis, int[][]dir) {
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
		public boolean check(Tile[][]board,boolean color, int yAxis, int xAxis) {
			//check left horizontal of king
			int[] dir = {0,-1};
			if(checkCardinal(board,yAxis,xAxis,dir)) {
				return true;
			}
			
			//right horizontal of king, dir is now {0,1}
			dir[1] = 1;
			if(checkCardinal(board,yAxis, xAxis,dir)) {
				return true;
			}
			
			//top vertical of king, dir is now {-1,0}
			dir[0]=-1;
			dir[1]=0;
			if(checkCardinal(board,yAxis,xAxis,dir)) {
				return true;
			}
			
			//bottom vertical of king, dir is now {1,0}
			dir[0]=1;
			if(checkCardinal(board,yAxis,xAxis,dir)) {
				return true;
			}
			
			//top right diagonal of king, dir is now (-1,1)
			dir[0]=-1;
			dir[1]=1;
			if(checkDiagonal(board,yAxis,xAxis,dir)) {
				return true;
			}
			//top left diagonal, dir is now (-1,-1)
			dir[1]=-1;
			if(checkDiagonal(board,yAxis,xAxis,dir)) {
				return true;
			}
			
			//bottom left diagonal, dir is now {1,-1}
			dir[0]=1;
			if(checkDiagonal(board,yAxis,xAxis,dir)) {
				return true;
			}
			
			//bottom right diagonal, dir is now {1,1}
			dir[1]=1;
			if(checkDiagonal(board,yAxis,xAxis,dir)) {
				return true;
			}

			//knight check
			int[][] possibleKnightPos = {{-2,-1},{-2,1},{-1,2},{1,2},{2,1},{2,-1},{1,-2},{-1,-2}};
			if(knightCheck(board,yAxis,xAxis,possibleKnightPos)) {
				return true;
			}

			//pawn check
			if(pawnCheck(board,yAxis,xAxis)) {
				return true;
			}
			
			//king check
			int[][]adjPos = {{-1,0},{-1,1},{0,1},{1,1},{1,0},{1,-1},{0,-1},{-1,-1}};
			if(kingCheck(board,yAxis,xAxis,adjPos)) {
				return true;
			}
			//all possibilities have been checked
			return false;
		}
		//see if a tile is out of bounds
		private static boolean validIndex(int yAxis, int xAxis) {
			return (0<=yAxis &&yAxis<=7)&&(0<=xAxis && xAxis<=7);
		}
}
