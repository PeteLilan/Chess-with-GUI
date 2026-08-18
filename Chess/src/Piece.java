//Generic Piece class

import javafx.stage.Stage;

abstract class Piece{
	int xPos;
	int yPos;
	String name,tile,rep;
	boolean color;
	public Piece() {
		xPos = 0;
		yPos = 0;
		name = "";
		tile = "";
	}
	public int getXPos() {
		return xPos;
	}
	void Promote(Tile[][]b,Stage s) {}
	boolean getMove() {return true;}
	public int getYPos() {
		return yPos;
	}
	
	public void setXPos(int newVal) {
		xPos = newVal;
	}
	
	public void setYPos(int newVal) {
		yPos = newVal;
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
	
	public abstract Tile[][] move(String pos, Tile[][]board);
}
