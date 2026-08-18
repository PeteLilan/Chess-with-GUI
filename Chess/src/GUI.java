import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.stage.Popup;
import javafx.scene.control.Label;
public class GUI extends Application{
	// Global fields to track which panel nodes are interacting
	private GameSession session = new GameSession();
	private Tile[][] activeBoard;
	private int turnsCount = 0;
	private ImageView activeDraggedPiece;
	private StackPane activeSourceSquare;
	private StackPane highlightedSquare;
	Label l;
	Popup p;
	//initialize board
	@Override
	public void start(Stage s) {
		s.setOnCloseRequest(event -> {
		    if (p != null && p.isShowing()) {
		        p.hide();
		    }
		});
		GridPane board = new GridPane();
		board.setPrefWidth(600);
		board.setPrefHeight(600);
		//Force rows and columns to share grid space equally (12.5% each)
		for (int i = 0; i < 8; i++) {
			ColumnConstraints colConst = new ColumnConstraints();
			colConst.setPercentWidth(100.0 / 8);
			board.getColumnConstraints().add(colConst);
			
			RowConstraints rowConst = new RowConstraints();
			rowConst.setPercentHeight(100.0 / 8);
			board.getRowConstraints().add(rowConst);
		}
		Label moveLog = new Label("Move Log\n");
		moveLog.setStyle("-fx-padding: 10px; ");
		StackPane layOut = new StackPane(moveLog);
		layOut.setAlignment(moveLog,Pos.TOP_CENTER);
		Scene moveLogScene = new Scene(layOut,200,600);
		Stage stage = new Stage();
		stage.setTitle("Move log");
		stage.setScene(moveLogScene);
		stage.setX(260);
		stage.setY(65);
		stage.show();
		activeBoard = session.initializeBoard();
			for (int i = 0; i < 8; i++) {
		        for (int j = 0; j < 8; j++) {
		            StackPane tile = new StackPane();
		            tile.setStyle("-fx-background-color: " + ((i + j) % 2 == 0 ? "#EEEED2" : "#515752") + ";");
		            // Seal array positions onto the node so drag drop knows where it landed
		            tile.setUserData(new int[]{j, i}); 
		            addDropTargetFeature(tile,s,moveLog);
		            board.add(tile, j, i);
		        }
		    }
			
			// 2. Populate the structural grid using backend values
		    refreshVisualPieces(board);
		// 1. Create the scene with your exact desired window dimensions
		Scene scene = new Scene(board, 600, 600);

        // Keep the window a perfect square during resize smoothly
        scene.widthProperty().addListener((obs, oldVal, newVal) -> {
            double width = newVal.doubleValue();
            // Calculate what the Stage height needs to be to keep the content area square
            double targetStageHeight = width + (s.getHeight() - scene.getHeight());
            if (Math.abs(s.getHeight() - targetStageHeight) > 1) {
                s.setHeight(targetStageHeight);
            }
        });

        scene.heightProperty().addListener((obs, oldVal, newVal) -> {
            double height = newVal.doubleValue();
            // Calculate what the Stage width needs to be to keep the content area square
            double targetStageWidth = height + (s.getWidth() - scene.getWidth());
            if (Math.abs(s.getWidth() - targetStageWidth) > 1) {
                s.setWidth(targetStageWidth);
            }
        });
		s.setScene(scene);
		s.setTitle("JavaFX Chessboard, white turn");

		// 2. FORCE JavaFX to calculate the 12.5% square sizes BEFORE showing the window
		board.applyCss();
		board.layout();

		// 3. Now show the window safely without the sizing glitch
		s.show();
		p = new Popup();
		l = new Label("White turn");
		l.setStyle("-fx-background-color: white; -fx-padding: 10px; -fx-border-color: black;");
		p.getContent().add(l);
		p.setAutoHide(true);
		p.show(s);
	}
	
	// Extracted helper method to keep initialization blocks clean
    private void configurePieceSizing(ImageView view, StackPane sq) {
        view.setPreserveRatio(true);
        
        // FIX #1: This forces the image's entire bounding box (including transparent areas)
        // to register click and drag events, making dragging 100% reliable.
        view.setPickOnBounds(true); 
        
        view.fitWidthProperty().bind(
            javafx.beans.binding.Bindings.when(sq.widthProperty().greaterThan(0))
                .then(sq.widthProperty().multiply(0.8))
                .otherwise(60.0)
        );
        view.fitHeightProperty().bind(
            javafx.beans.binding.Bindings.when(sq.heightProperty().greaterThan(0))
                .then(sq.heightProperty().multiply(0.8))
                .otherwise(60.0)
        );
    }

    // Handles clicking/dragging a piece from a square
    private void addDragSourceFeature(ImageView piece, StackPane originalSquare) {
        
        // If they drag, trigger the highlight
    	boolean currentTurnsCount = turnsCount %2 != 0;
    	Piece k = session.getKing(currentTurnsCount, activeBoard);
    	if(!session.checkMate(activeBoard, currentTurnsCount, k.yPos, k.xPos)) {
        piece.setOnDragDetected(event -> {
            // FIX #2: Dynamically find the current parent square instead of relying on stale parameters
            StackPane currentSquare = (StackPane) piece.getParent();
            if (currentSquare == null) return;

            if (highlightedSquare != null) {
                resetSquareColor(highlightedSquare);
            }
            highlightedSquare = currentSquare;
            currentSquare.setStyle("-fx-background-color: #EA2367;");
            Dragboard db = piece.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putString("chess_piece");
            db.setContent(content);
            activeDraggedPiece = piece;
            activeSourceSquare = currentSquare;

            event.consume();
        });
    }
        // Reset when drag completes entirely
        piece.setOnDragDone(event -> {
            if (highlightedSquare != null) {
                resetSquareColor(highlightedSquare);
                highlightedSquare = null;
            }
            activeDraggedPiece = null;
            activeSourceSquare = null;
            event.consume();
        });
    }

    // Handles clicking on squares to highlight, and dragover/drops
    private void addDropTargetFeature(StackPane targetSquare, Stage s, Label label) {

        // Highlight the square when it is clicked directly
        targetSquare.setOnMouseClicked(event -> {
            // 1. If there's already a highlighted square elsewhere, reset it back to normal
            if (highlightedSquare != null) {
                resetSquareColor(highlightedSquare);
            }

            // 2. Set this square as our active target and apply the highlight color
            if(!targetSquare.getChildren().isEmpty()) {
                highlightedSquare = targetSquare;
                targetSquare.setStyle("-fx-background-color: #EA2367;");	
            }
            
            // 3. We check if there is a piece inside dynamically ON CLICK
            if (!targetSquare.getChildren().isEmpty() && targetSquare.getChildren().get(0) instanceof ImageView) {
                activeDraggedPiece = (ImageView) targetSquare.getChildren().get(0);
                activeSourceSquare = targetSquare;
            } else {
                // Clicked an empty square, so clear any active piece selections
                activeDraggedPiece = null;
                activeSourceSquare = null;
            }
            event.consume();
        });

        // Accept drag-and-drop actions moving over the tile
        targetSquare.setOnDragOver(event -> {
            if (event.getGestureSource() != targetSquare && event.getDragboard().hasString()) {
                event.acceptTransferModes(TransferMode.MOVE);
            }
            event.consume();
        });

        // Handle dropping a piece onto this square
        targetSquare.setOnDragDropped(event -> {
            boolean moveAccepted = false;
            if (activeDraggedPiece != null && activeSourceSquare != null) {
                int[] origin = (int[]) activeSourceSquare.getUserData();
                int[] destination = (int[]) targetSquare.getUserData();   
                boolean currentTurnColor = (turnsCount % 2 != 0); // false = White, true = Black
                // Send positions to the backend bridge method we just added
                Tile[][] resultBoard = session.tryMove(activeBoard, origin[0], origin[1], destination[0], destination[1], currentTurnColor,s);
                if (resultBoard != null) {
                    activeBoard = resultBoard; // Commit valid state changes
                    turnsCount++;
                    moveAccepted = true;
                    moveLogUpdate(currentTurnColor,activeBoard[destination[1]][destination[0]].getPiece().getName(),origin,destination,turnsCount,label);
                    refreshVisualPieces((GridPane) targetSquare.getParent());
                    Piece k = session.getKing(!currentTurnColor, resultBoard);
                    if(!session.checkMate(resultBoard, !currentTurnColor, k.yPos, k.xPos)) {
                    // Force interface to map cleanly to updated matrix changes
                    session.checkPromotion(activeBoard,s);
                    String turn = (currentTurnColor)? "white turn":"black turn";
                    s.setTitle("JavaFX Chessboard, " + turn);
                    l.setText((currentTurnColor)?"White turn":"Black turn");
                    //popup shows turn
                    	p.show(s);
                    }
                    else {
                    	disable(targetSquare);
                    }
                }
                else {
                	King k = (King)session.getKing(currentTurnColor,activeBoard);
                	if(k.inCheck) {
                		Popup illegal = new Popup();
                		Label illegalLabel = new Label("King put himself in check, that is illegal, board has been reset to previous setup.");
                		illegalLabel.setStyle("-fx-background-color: white; -fx-padding: 10px; -fx-border-color: black;");
                		illegal.getContent().add(illegalLabel);
                		illegal.setAutoHide(true);
                		illegal.show(s);
                		k.inCheck = false;
                	}
                	else {
                		Popup illegal = new Popup();
                		Label illegalLabel = new Label("Illegal move, board has been set back to previous turn, try again.");
                		illegalLabel.setStyle("-fx-background-color: white; -fx-padding: 10px; -fx-border-color: black;");
                		illegal.getContent().add(illegalLabel);
                		illegal.setAutoHide(true);
                		illegal.show(s);
                	}
                }

                resetSquareColor(activeSourceSquare);
                if (highlightedSquare != null) {
                    resetSquareColor(highlightedSquare);
                    highlightedSquare = null;
                }
            }
            event.setDropCompleted(moveAccepted);
            event.consume();
        });
    }
    
    private void disable(StackPane targetSquare) {
    	targetSquare.setOnDragDone(event -> {
    	    targetSquare.setDisable(true);
    	    event.consume();
    	});
    }
    // Helper method to mathematically reset a square's standard grid colors
    private void resetSquareColor(StackPane square) {
        Integer col = GridPane.getColumnIndex(square);
        Integer row = GridPane.getRowIndex(square);
        int c = (col != null) ? col : 0;
        int r = (row != null) ? row : 0;
        square.setStyle("-fx-background-color: " + ((r + c) % 2 == 0 ? "#EEEED2" : "#515752") + ";");
    }
    
    private void refreshVisualPieces(GridPane boardGrid) {
        for (javafx.scene.Node node : boardGrid.getChildren()) {
            if (node instanceof StackPane) {
                StackPane tile = (StackPane) node;
                tile.getChildren().clear(); // Strip out old graphic images safely

                int[] indexes = (int[]) tile.getUserData();
                Tile dataTile = activeBoard[indexes[1]][indexes[0]];

                if (dataTile.getPiece() != null) {
                    Piece backendPiece = dataTile.getPiece();
                    String colorName = backendPiece.getColor() ? "Black" : "White";
                    String assetPath = "/" + colorName + backendPiece.getName() + ".png";
                    try {
                        ImageView pieceView = new ImageView(new Image(getClass().getResourceAsStream(assetPath)));
                        configurePieceSizing(pieceView, tile);
                        addDragSourceFeature(pieceView, tile);
                        tile.getChildren().add(pieceView);
                    } catch (Exception e) {
                        System.out.println("Missing graphic resource file: " + assetPath);
                    }
                }
            }
        }
    }
    //arrays are row, column
    private void moveLogUpdate(boolean color, String pieceName, int[] origin, int[]dest, int turn, Label l) {
    	int fromCol = origin[1]+1;
    	int toCol = dest[1]+1;
    	String entry =turn +".";
    	if(color) {
    		entry = entry + "Black moved ";
    	}
    	else {
    		entry = entry + "White moved ";
    	}
    	char fromRow = (char)('A' + origin[0]);
    	String from = fromRow + "" + fromCol;
    	char toRow = (char)('A' + dest[0]);
    	String to = toRow + "" + toCol;
    	entry = entry + pieceName + " from " + from + " to " + to+"\n";
    	l.setText(l.getText() + entry);
    }
}
