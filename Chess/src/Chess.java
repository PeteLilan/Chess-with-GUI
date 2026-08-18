//where it all comes together
import javafx.application.Application;
public class Chess {
	public static void main(String[]args){
		//GameSession game = new GameSession();
		GUI gui = new GUI();
		//Tile[][]board = game.initializeBoard();
		gui.launch(GUI.class, args);
	}
}
