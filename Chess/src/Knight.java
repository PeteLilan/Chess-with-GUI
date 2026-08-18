//implementation of Knight
public class Knight extends Piece{
	//bool determines color, false=white, true=black
	boolean color;
	String rep;
	String tile,name;
	//knight definition, I want to still know what tile my representation of pawn is overriding, and I'll need to know color
	public Knight(int yPos, int xPos, String teamColor, Tile[][]board) {
		this.xPos = xPos;
		this.yPos = yPos;
		name = "Knight";
		if(teamColor.equals("White")) {
			color = false;
			rep = "N";
		}
		if(teamColor.equals("Black")) {
			color = true;
			rep = "n";
		}
		tile = board[yPos][xPos].getDisplay();
		board[yPos][xPos].setDisplay(rep);
		}
	
	public String getName() {
		return name;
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
		}
		
		if(board[y][x].getPiece()!= null && board[y][x].getDisplay().toUpperCase().equals(board[y][x].getDisplay())&&!color) {
			System.out.println("Friendly fire");
			return board;
		}
		
		else if(board[y][x].getPiece()!= null && board[y][x].getDisplay().toLowerCase().equals(board[y][x].getDisplay())&&color) {
			System.out.println("Friendly fire");
			return board;
		}
		
		if(x==xPos +1 && y == yPos-2) {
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
			return board;
		}
		
		else if(x==xPos-1 && y == yPos-2) {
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
			return board;
		}
		
		else if(x==xPos+2 && y == yPos-1) {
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
			return board;
		}
		
		else if(x==xPos+2 && y == yPos+1) {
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
			return board;
		}
		
		else if(x==xPos+1 && y == yPos+2) {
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
			return board;
		}
		
		else if(x==xPos-1 && y == yPos+2) {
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
			return board;
		}
		
		else if(x==xPos-2 && y == yPos+1) {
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
			return board;
		}
		
		else if(x==xPos-2 && y == yPos-1) {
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
			return board;
		}
		
		else {
			return board;
		}
	}
}
