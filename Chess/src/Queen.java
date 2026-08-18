//implementation of Queen
public class Queen extends Piece{
	//bool determines color, false=white, true=black
	boolean color;
	String rep;
	String tile,name;
	//queen definition, I want to still know what tile my representation of pawn is overriding, and I'll need to know color
	public Queen(int yPos, int xPos, String teamColor, Tile[][]board) {
		this.xPos = xPos;
		this.yPos = yPos;
		name = "Queen";
		if(teamColor.equals("White")) {
			color = false;
			rep = "Q";
		}
		if(teamColor.equals("Black")) {
			color = true;
			rep = "q";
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
	
	public Tile[][] move(String pos, Tile[][] board) {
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
			return board;
		}
		
		else if(board[y][x].getPiece()!= null && board[y][x].getDisplay().toLowerCase().equals(board[y][x].getDisplay())&&color) {
			return board;
		}
		int minY = Math.min(yPos,y);
		int maxY = Math.max(y, yPos);
		if(xPos==x) {
			for(int i = minY+1; i<maxY;i++) {
				if(board[i][xPos].getPiece()!=null) {
					return board;
				}
			}
			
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
		
		else if(yPos==y) {
			int minX = Math.min(x, xPos);
			int maxX = Math.max(x, xPos);
			for(int i = minX+1; i<maxX;i++) {
				if(board[yPos][i].getPiece()!=null) {
					return board;
				}
			}
			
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
		
		else if((yPos-y)/(x-xPos)==-1) {
			int minX = Math.min(x, xPos);
			for(int i = minY+1; i <maxY;i++) {
				minX++;
				if(board[i][minX].getPiece()!=null) {
					return board;
				}
			}
			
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
		
		else if((yPos-y)/(x-xPos)==1) {
			int maxX = Math.max(x, xPos);
			for(int i = minY+1; i <maxY;i++) {
				maxX--;
				if(board[i][maxX].getPiece()!=null) {
					return board;
				}
			}
			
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
