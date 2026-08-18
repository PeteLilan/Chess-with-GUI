
public class Tile {
	private String display;
	private Piece piece;
	//empty tile has null on the piece field
	public Tile() {
		display ="";
		piece = null;
	}
	public String getDisplay() {
		return display;
	}
	public Piece getPiece() {
		return piece;
	}
	public void setDisplay(String s) {
		display = s;
	}
	public void setPiece(Piece p) {
		piece = p;
	}
}
