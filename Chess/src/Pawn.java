//Implementation of the pawn piece
import java.util.Scanner;

import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
public class Pawn extends Piece{
	//bool determines color, false=white, true=black
	boolean color;
	String rep;
	String tile;
	boolean enPassant;
	String name;
	//pawn definition, I want to still know what tile my representation of pawn is overriding, and I'll need to know color
	public Pawn(int yPos, int xPos, String teamColor, Tile[][]board) {
		this.xPos = xPos;
		this.yPos = yPos;
		enPassant = false;
		name = "Pawn";
		if(teamColor.equals("White")) {
			color = false;
			rep = "P";
		}
		if(teamColor.equals("Black")) {
			color = true;
			rep = "p";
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
	
	public Tile[][] move(String pos,Tile[][]board) {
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
		if((!color&&yPos<=y)||(color&&yPos>=y)) {
			return board;
		}
		
		if(board[y][x].getPiece()!= null && board[y][x].getDisplay().toUpperCase().equals(board[y][x].getDisplay())&&!color) {
			System.out.println("Friendly fire");
			return board;
		}
		
		else if(board[y][x].getPiece()!= null && board[y][x].getDisplay().toLowerCase().equals(board[y][x].getDisplay())&&color) {
			System.out.println("Friendly fire");
			return board;
		}
		//we now have the coordinates of destination
		if(!enPassant) {
				if(xPos==x&&(2>=Math.abs(yPos-y))) {
					if((!board[y][x].getDisplay().equals("*"))&&(!board[y][x].getDisplay().equals("#"))&&(board[y][x].getPiece()!=null&&!board[y][x].getPiece().getName().equals("Pawn"))) {
						return board;
					}
					if(Math.abs(y-yPos)==2&&board[Math.max(y, yPos)-1][x].getPiece()!=null) {
						return board;
					}
					board[yPos][xPos].setDisplay(tile);
					if(board[y][x].getPiece()!=null&&board[y][x].getPiece().getName().equals("Pawn")) {
						tile = board[y][x].getPiece().getTile();
					}
					else {
						tile = board[y][x].getDisplay();	
					}
					board[y][x].setPiece(board[yPos][xPos].getPiece());
					board[y][x].setDisplay(rep);
					board[yPos][xPos].setPiece(null);
					yPos = y;
					xPos = x;
					enPassant = true;
					return board;
				}
				
				else if(1==Math.abs(y-yPos)&&Math.abs(x-xPos)==1) {
					if((board[y][x].getDisplay().equals("*"))||(board[y][x].getDisplay().equals("#"))) {
						return board;
					}
					else {
						board[yPos][xPos].setDisplay(tile);
						tile = board[y][x].getPiece().getTile();
						board[y][x].setPiece(board[yPos][xPos].getPiece());
						board[y][x].setDisplay(rep);
						board[yPos][xPos].setPiece(null);
						yPos = y;
						xPos = x;
						enPassant = true;
						return board;
					}
				}

				else {
					return board;
				}
		}
		else {
			
			if(1==Math.abs(yPos-y)&&xPos==x){
				if((!board[y][x].getDisplay().equals("*"))&&(!board[y][x].getDisplay().equals("#"))) {
					return board;
				}
				board[yPos][xPos].setDisplay(tile);
				tile = board[y][x].getDisplay();
				board[y][x].setPiece(board[yPos][xPos].getPiece());
				board[y][x].setDisplay(rep);
				board[yPos][xPos].setPiece(null);
				yPos = y;
				xPos = x;
				return board;
			}
			
			else if(1==Math.abs(y-yPos)&&Math.abs(xPos-x)==1) {
				if((board[y][x].getDisplay().equals("*"))||(board[y][x].getDisplay().equals("#"))) {
					return board;
				}
				else {
					board[yPos][xPos].setDisplay(tile);
					tile = board[y][x].getPiece().getTile();
					board[y][x].setPiece(board[yPos][xPos].getPiece());
					board[y][x].setDisplay(rep);
					board[yPos][xPos].setPiece(null);
					yPos = y;
					xPos = x;
					return board;
				}
			}
			
			else {
				return board;
			}
		}
	}
	
	public void Promote(Tile[][]board,Stage s) {
		String c;
		if(color) {
			c = "Black";
		}
		else {
			c = "White";
		}
		board[yPos][xPos].setDisplay(tile);
		Alert p = new Alert(AlertType.CONFIRMATION);
		p.getButtonTypes().clear(); 
		Label l = new Label(c +" pawn has reached the other side of the board. Piece can now be promoted, what will it become now?");
		l.setStyle("-fx-background-color: white; -fx-padding: 10px; -fx-border-color: black;");
		HBox layout = new HBox();
		VBox title = new VBox();
		layout.setStyle("-fx-background-color: white;");
		title.getChildren().add(l);
		Button queen = new Button("Queen");
		Button knight = new Button("Knight");
		Button bishop = new Button("Bishop");
		Button rook = new Button("Rook");
		queen.setOnAction(event -> {	
			board[yPos][xPos].setPiece(new Queen(yPos,xPos,c,board));
			p.setResult(ButtonType.OK);
			p.close();
		});
		knight.setOnAction(event -> {	
			board[yPos][xPos].setPiece(new Knight(yPos,xPos,c,board));
			p.setResult(ButtonType.OK);
			p.close();
		});
		bishop.setOnAction(event -> {	
			board[yPos][xPos].setPiece(new Bishop(yPos,xPos,c,board));
			p.setResult(ButtonType.OK);
			p.close();
		});
		rook.setOnAction(event -> {	
			board[yPos][xPos].setPiece(new Rook(yPos,xPos,c,board));
			p.setResult(ButtonType.OK);
			p.close();
		});
	    Stage dialogStage = (Stage) p.getDialogPane().getScene().getWindow();
	    dialogStage.setOnCloseRequest(event -> {
	        event.consume(); 
	    });
		layout.getChildren().add(queen);
		layout.getChildren().add(knight);
		layout.getChildren().add(rook);
		layout.getChildren().add(bishop);
		title.getChildren().add(layout);
		p.getDialogPane().setContent(title);
		s.iconifiedProperty().addListener((obs, oldVal, newVal) -> {
		    if (newVal) {
		        p.hide(); // Hides the popup when the window is minimized
		    }
		});
		p.showAndWait();
	}
}
