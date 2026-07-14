package applications;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class login extends Application implements EventHandler<ActionEvent> {

	@Override
	public void handle(ActionEvent event) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void start(Stage Stage) throws Exception {
		AnchorPane root2 = new AnchorPane() ;
		Scene scene2 = new Scene(root2,Color.BLUE) ;
		Rectangle rec2 = new Rectangle(2000, 2000, Color.BISQUE) ; 
		Rectangle rec3 = new Rectangle(2000, 2000, Color.BISQUE) ; 
		rec3.setX(50);rec3.setY(50);rec3.setWidth(1800);rec3.setHeight(1000);rec3.setFill(Color.ORANGE);rec3.setStrokeWidth(5);rec3.setStroke(Color.WHITESMOKE);

		Text text1 = new Text();
		text1.setText("Enter your name : ");
		text1.setX(100);text1.setY(500);text1.setFont(Font.font( 60));text1.setFill(Color.WHITESMOKE);
		
		TextField txt = new TextField() ;txt.setLayoutX(100); txt.setLayoutY(520); txt.setFont(Font.font( 60));text1.setFill(Color.ANTIQUEWHITE);
		
		Button playButton = new Button("PlayButton" ) ;playButton.setLayoutY(400);playButton.setMinSize(200, 100);playButton.setOnAction(this);
		playButton.setLayoutX(100);playButton.setLayoutY(650);playButton.setFont(Font.font( 60));
		
		Rectangle rec = new Rectangle() ; 
		rec.setX(50);rec.setY(50);rec.setWidth(1800);rec.setHeight(1000);rec.setFill(Color.ORANGE);rec.setStrokeWidth(5);rec.setStroke(Color.WHITESMOKE);
		
		Circle circle = new Circle(); 
		circle.setCenterX(1600);circle.setCenterY(800);circle.setRadius(400);circle.setFill(Color.WHITESMOKE);circle.setStroke(Color.WHEAT);
		circle.setStrokeWidth(5);
		
		Image pic = new Image("pngegg.png");
		ImageView view  = new ImageView(pic); 
		view.setX(1400);view.setY(400);view.setScaleX(1.5);view.setScaleY(1.5);
		
		
		root2.getChildren().add(rec2);	
		root2.getChildren().add(rec3) ;
		root2.getChildren().add(text1);		
		root2.getChildren().add(txt);
		root2.getChildren().add(circle);
		root2.getChildren().add(view) ;
		root2.getChildren().add(playButton);
		
		
		Stage.setScene(scene2);
		Stage.show();			
	}

}
