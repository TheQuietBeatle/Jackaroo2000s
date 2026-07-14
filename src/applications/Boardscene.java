package applications;

import model.card.Card;
import model.player.Player;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Boardscene extends Application implements EventHandler<ActionEvent> {
	Player current ;
	@Override
	public void handle(ActionEvent event) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void start(Stage stage1) throws Exception {
		
		AnchorPane root = new AnchorPane() ;
		//BorderPane root = new BorderPane() ;
		Scene scene = new Scene(root,Color.BISQUE) ;
		String css = this.getClass().getResource("application.css").toExternalForm() ; 
		scene.getStylesheets().add(css) ; 
		Image Icon = new Image("jackaroo-game-icon-doodle-style-260nw-2571348731.png");
	
		stage1.getIcons().add(Icon);
		stage1.setTitle("Welcome to jackarooooooo  <3") ; 
		stage1.setWidth(800);
		stage1.setHeight(800);
		stage1.setResizable(false);
		stage1.setFullScreen(true);
		stage1.setFullScreenExitHint("IT IS PLAY TIME unless you don't want to play click esc ");
		
		Rectangle rec = new Rectangle() ; 
		rec.setX(50);rec.setY(50);rec.setWidth(1800);rec.setHeight(1000);rec.setFill(Color.ORANGE);rec.setStrokeWidth(5);rec.setStroke(Color.WHITESMOKE);
	
		Image pic1 = new Image("DqcP8Qk.png"); 
		
		
		HBox hbox = new HBox(0);
		hbox.setLayoutX(590);hbox.setLayoutY(160);
		for (int i = 0 ; i < 25 ; i++ ){ 
			ImageView view2  = new ImageView(pic1); 
			view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			hbox.getChildren().add(view2) ; 
		}
		
		VBox vbox = new VBox(0);
		vbox.setLayoutX(560);vbox.setLayoutY(160);
		for (int j = 0 ; j < 25 ; j++ ){ 
			ImageView view3  = new ImageView(pic1); 
			view3.setFitWidth(30);view3.setFitHeight(30);
			view3.autosize();
			vbox.getChildren().add(view3) ; 
		
		}
		HBox hbox1 = new HBox(0);
		hbox1.setLayoutX(560);hbox1.setLayoutY(910);
		for (int i = 0 ; i < 25 ; i++ ){ 
			ImageView view2  = new ImageView(pic1); 
			view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			hbox1.getChildren().add(view2) ; 
		}
		
		VBox vbox1 = new VBox(0);
		vbox1.setLayoutX(1310);vbox1.setLayoutY(190);
		for (int j = 0 ; j < 25 ; j++ ){ 
			ImageView view3  = new ImageView(pic1); 
			view3.setFitWidth(30);view3.setFitHeight(30);
			view3.autosize();
			vbox1.getChildren().add(view3) ; 
		
		}
		Rectangle cardrec1 = new Rectangle(500, 150,  Color.BEIGE);
		cardrec1.setLayoutX(700);cardrec1.setLayoutY(950);cardrec1.setStrokeWidth(5);cardrec1.setStroke(Color.ORANGE);
		
		Rectangle cardrec3 = new Rectangle(500, 150,  Color.BEIGE);
		cardrec3.setLayoutX(700);cardrec3.setLayoutY(0);cardrec3.setStrokeWidth(5);cardrec3.setStroke(Color.ORANGE);
		
		Rectangle cardrec2 = new Rectangle(150, 500,  Color.BEIGE);
		cardrec2.setLayoutX(00);cardrec2.setLayoutY(300);cardrec2.setStrokeWidth(5);cardrec2.setStroke(Color.ORANGE);
		
		Rectangle cardrec4 = new Rectangle(150, 500,  Color.BEIGE);
		cardrec4.setLayoutX(1775);cardrec4.setLayoutY(300);cardrec4.setStrokeWidth(5);cardrec4.setStroke(Color.ORANGE);
		
		 HBox handBox = new HBox(10); // spacing between cards
		    handBox.setLayoutX(300); // adjust as needed for centering
		    handBox.setLayoutY(750); // near the bottom of an 800px scene

		    // Example card images for the hand
		    for (int i = 0; i < 5; i++) {
		    	Card card  = current.getHand().get(i);
		        Image cardImg = new Image("card" + (i+1) + ".png"); // Replace with your card image paths
		        ImageView cardView = new ImageView(cardImg);
		        cardView.setFitWidth(80);
		        cardView.setFitHeight(120);
		        cardView.setPreserveRatio(true);

		        // Optional: Add click event to play the card
		        

		        handBox.getChildren().add(cardView);
		    }

		    

		
		
		root.getChildren().add(rec);
		root.getChildren().add(hbox);
		root.getChildren().add(vbox);
		root.getChildren().add(hbox1);
		root.getChildren().add(vbox1);
		root.getChildren().add(cardrec1);root.getChildren().add(cardrec3);root.getChildren().add(cardrec2);root.getChildren().add(cardrec4);
		root.getChildren().add(handBox);
		
		stage1.setScene(scene);
		stage1.show();
		}

} 
