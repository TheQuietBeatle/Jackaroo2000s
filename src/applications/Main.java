package applications;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Stack;

import javax.swing.ButtonGroup;

import org.w3c.dom.NameList;

import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.util.Duration;
import engine.Game;
import engine.board.Cell;
import exception.GameException;
import exception.InvalidCardException;
import exception.InvalidMarbleException;
import exception.SplitOutOfRangeException;
import model.Colour;
import model.card.Card;
import model.card.standard.Standard;
import model.player.Marble;
import model.player.Player;
import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.util.Duration;


public class Main extends Application implements EventHandler<ActionEvent> {
	private Stage stage1 ;private Scene scene1 ;private AnchorPane root; 
	private Scene scene2 ;private Game game ; private Scene scene ; private Image Icon ; private ArrayList<Button> track ; 
	private HBox hboxtrack1  ;private VBox vboxtrack2  ;private HBox hbox1track3  ;private  VBox vbox1track4   ;
	private Label namelabel ;private TextField namefield ;private Button bt1 ;private Button bt2 ;private Label firepit ; 
	private Label playerlabel;
	private VBox safezoneplayer1 ;
	private HBox safezoneplayer2 ;
	private VBox safezoneplayer3 ;
	private HBox safezoneplayer4 ;
	private HBox HOMEzoneplayer1 ;
	private VBox HOMEzoneplayer2 ;
	private HBox HOMEzoneplayer3 ;
	private VBox HOMEzoneplayer4 ;
	private Label cpu1label ;	private VBox ourplayerhand  ;
	private Button bt3 ;  
	private Button clear ; 
	private Button endturn ; 
	private Label cpu2label ;
	private Label cpu3label ;private Slider split;
	private HBox handBox ;private Label currplayer ;private Label turn  ;private int turncounter ;
	private ArrayList<Button> cardsButton ; private ImageView viewfirepit ;
	public static void main (String [] args ){
		launch(args) ; 
	}

	Player current ;
	
	public void start(Stage stage1) throws Exception {
		this.stage1 = stage1 ; 
		root = new AnchorPane() ;
		 scene = new Scene(root) ;
		Icon = new Image("jackaroo-game-icon-doodle-style-260nw-2571348731.png");
	
		stage1.getIcons().add(Icon);
		stage1.setTitle("Welcome to jackarooooooo  <3") ; 
		stage1.setWidth(800);
		stage1.setHeight(800);
		stage1.setResizable(false);
		stage1.setFullScreen(true);
		stage1.setFullScreenExitHint("IT IS PLAY TIME unless you don't want to play click esc ");
		
		Rectangle recb = new Rectangle() ; 
		recb.setX(50);recb.setY(50);recb.setWidth(1800);recb.setHeight(1000);recb.setFill(Color.ORANGE);recb.setStrokeWidth(5);recb.setStroke(Color.ORANGE);
		
		Text text = new Text();
		text.setText("Welcome to jackaroo");
		text.setX(100);text.setY(200);text.setFont(Font.font( 60));text.setFill(Color.WHITESMOKE);
		
		Line line = new Line();
		line.setStartX(100);line.setStartY(220);
		line.setEndX(700);line.setEndY(220);line.setStrokeWidth(10);line.setStroke(Color.WHITESMOKE);
		
		Rectangle rec = new Rectangle() ; 
		rec.setX(50);rec.setY(50);rec.setWidth(1800);rec.setHeight(1000);rec.setFill(Color.ORANGE);rec.setStrokeWidth(5);rec.setStroke(Color.WHITESMOKE);
	
		Circle circle = new Circle(); 
		circle.setCenterX(1600);circle.setCenterY(800);circle.setRadius(400);circle.setFill(Color.WHITESMOKE);circle.setStroke(Color.WHEAT);
		circle.setStrokeWidth(5);
		
		Image pic = new Image("pngegg.png");
		ImageView view  = new ImageView(pic); 
		view.setX(1400);view.setY(400);view.setScaleX(1.5);view.setScaleY(1.5);
		
		bt1 = new Button("play");bt1.setLayoutX(400);bt1.setLayoutY(400);bt1.setMinSize(200, 100);bt1.setOnAction(this);bt1.setFont(Font.font( 60));
		
		bt2 = new Button("Credits");bt2.setLayoutX(100);bt2.setLayoutY(600);bt2.setMinSize(200, 100);bt2.setFont(Font.font( 60));
		
		Rectangle rec2 = new Rectangle() ; 
		rec2.setX(100);rec2.setY(220);rec2.setWidth(600);rec2.setHeight(500);rec2.setFill(Color.WHITE);rec2.setStrokeWidth(5);rec2.setStroke(Color.WHITESMOKE);
		
		
		namelabel = new Label("Enter your name :") ; namelabel.setLayoutX(120);namelabel.setLayoutY(250) ;
		namelabel.setTextFill(Color.ORANGE) ; 
		namefield = new TextField() ; namefield.setLayoutX(120);namefield.setLayoutY(450) ; 
		namefield.setPromptText("PLayer name ");
		//namefield.getParent().requestFocus();
		
		root.getChildren().add(recb);
		root.getChildren().add(text);root.getChildren().add(line);root.getChildren().add(circle);
		root.getChildren().add(rec2);
		root.getChildren().add(view);root.getChildren().add(bt1);root.getChildren().add(bt2);
		root.getChildren().add(namelabel);root.getChildren().add(namefield);
		
		
		
		stage1.setScene(scene);
		stage1.show();
		
		
		
		
		}
	
	public void handle(ActionEvent event) {
		if (event.getSource() == bt1){
			if (namefield.getText().isEmpty() ){
				showerror("OOPS You did it again ,"," enter your name pls  ") ; 
			}
			else {
				boardscene(namefield.getText());
			}
		}
		if (event.getSource() == bt2){
			showCreditsPopup();
		}
		if (event.getSource() == clear ){
			game.deselectAll();
		}
		if (event.getSource() == endturn ){
			Player cur = game.getPlayers().get(0);
			if (cur.getSelectedCard() == null  ){
				int  rand = (int)(Math.random() * cur.getHand().size());
				
					try {
						cur.selectCard(cur.getHand().get(rand));
					} catch (InvalidCardException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					try {
						cur.play();
					} catch (GameException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				
			}
			game.endPlayerTurn();
			game.checkWin() ;
			
			
			for (int i = 1 ; i < 4 ; i++){
				if (game.canPlayTurn()){
					try {
						game.playPlayerTurn();
					} catch (GameException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				game.endPlayerTurn();
				game.checkWin() ;
				if (game.checkWin() != null ){
					showWinningPopup() ;
				}
			}
		}
		
		Player curr = game.getPlayers().get(0);
		for (int i = 0 ; i  < track.size() ;i++ ){
			
			if (event.getSource() == track.get(i) ){
				try {
					curr.selectMarble(game.getBoard().getTrack().get(i).getMarble());
				} catch (InvalidMarbleException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				}
			}
				for (int j = 0 ; j < cardsButton.size() ; j++ ){
					if (event.getSource() == track.get(j)){
						Card sel_card = game.getPlayers().get(0).getHand().get(j) ; 
						try {
							curr.selectCard(sel_card);
							game.playPlayerTurn();
							for (int k = 1 ; k<4 ; k++){
								if (game.canPlayTurn()){
									
										try {
											game.playPlayerTurn();
										} catch (GameException e) {
											// TODO Auto-generated catch block
											e.printStackTrace();
										}
									
								}
								game.endPlayerTurn();
								
							}
						} catch (Exception e) {
							showerror("OOPs i Did it again" , "Something went wrong");
							
						
					}
					
				}
				
					nextturn();}
		
	}
		
	 private void showWinningPopup() {
	        Stage popup = new Stage();
	        popup.initModality(Modality.APPLICATION_MODAL); // Block other windows
	        popup.initStyle(StageStyle.UNDECORATED); // No window borders

	        Label winLabel = new Label("🎉 You Win! 🎉");
	        winLabel.setFont(Font.font("Arial", 36));
	        winLabel.setTextFill(Color.DARKGREEN);
	        winLabel.setEffect(new DropShadow(10, Color.GOLD));

	        VBox popupLayout = new VBox(20, winLabel);
	        popupLayout.setStyle("-fx-alignment: center; -fx-background-color: white; -fx-padding: 30px; -fx-border-radius: 10; -fx-background-radius: 10;");

	        Scene popupScene = new Scene(popupLayout, 300, 200);
	        popup.setScene(popupScene);

	        // Add animation (scale effect)
	        ScaleTransition st = new ScaleTransition(Duration.millis(500), popupLayout);
	        st.setFromX(0);
	        st.setFromY(0);
	        st.setToX(1);
	        st.setToY(1);
	        st.setCycleCount(1);
	        st.play();

	        popup.showAndWait(); // Show the popup and wait until it's closed
	    }

	private void boardscene(String name ) {
		
		try{
			game = new Game(namefield.getText());
			}catch (IOException e ){
				System.out.print(e);
			}
		root = new AnchorPane() ;
		//BorderPane root = new BorderPane() ;
		scene = new Scene(root,Color.BISQUE) ; 
		Icon = new Image("jackaroo-game-icon-doodle-style-260nw-2571348731.png");
	
		Slider split = new Slider(1, 6, 1);
		split.setLayoutX(600);split.setLayoutY(100);
		split.setOrientation(Orientation.VERTICAL);
		split.setShowTickLabels(true);         // Show tick labels
		split.setShowTickMarks(true);          // Show tick marks
		split.setMajorTickUnit(1);            // Major ticks every 10
		split.setMinorTickCount(0);            // Minor ticks between major ticks
		split.setBlockIncrement(1);
		split.setSnapToTicks(true); // Forces values to integers// Arrow keys increment

	        Label valueLabel = new Label("Value: " + split.getValue());valueLabel.setLayoutX(650);valueLabel.setLayoutY(200);
	        try {
				game.editSplitDistance((int)split.getValue());
			} catch (SplitOutOfRangeException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
	       
		
		stage1.getIcons().add(Icon);
		stage1.setTitle("Welcome to jackarooooooo  <3") ; 		stage1.setFullScreen(true);

		stage1.setResizable(true);
		stage1.setFullScreenExitHint("IT IS PLAY TIME unless you don't want to play click esc ");
	
		Rectangle rec = new Rectangle() ; 
		rec.setX(50);rec.setY(50);rec.setWidth(1800);rec.setHeight(1000);rec.setFill(Color.ORANGE);rec.setStrokeWidth(5);rec.setStroke(Color.WHITESMOKE);
	
		Image pic1 = new Image("images.png"); 
		
		
		hboxtrack1 = new HBox(0);
		hboxtrack1.setLayoutX(990);hboxtrack1.setLayoutY(160);
		for (int i = 0 ; i < 25 ; i++ ){ 
			ImageView view2  = new ImageView(pic1); 
			view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			hboxtrack1.getChildren().add(view2) ; 
		}
		vboxtrack2 = new VBox(0);
		vboxtrack2.setLayoutX(960);vboxtrack2.setLayoutY(160);
		for (int i = 0 ; i < 25 ; i++ ){ 
			ImageView view2  = new ImageView(pic1); 
			view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			vboxtrack2.getChildren().add(view2) ; 
		}
		 hbox1track3 = new HBox(0);
		hbox1track3.setLayoutX(960);hbox1track3.setLayoutY(910);
		for (int i = 0 ; i < 25 ; i++ ){ 
			ImageView view2  = new ImageView(pic1); 
			view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			hbox1track3.getChildren().add(view2) ; 
		}
		
		 vbox1track4 = new VBox(0);
		vbox1track4.setLayoutX(1710);vbox1track4.setLayoutY(190);
		for (int i = 0 ; i < 25 ; i++ ){ 
			ImageView view2  = new ImageView(pic1); 
			view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			vbox1track4.getChildren().add(view2) ; 
		}
			 playerlabel = new Label(name);playerlabel.setLayoutX(1100);playerlabel.setLayoutY(790+60+30+70);playerlabel.setFont(new Font("Arial", 40));
			 cpu1label = new Label("CPU 1 ");cpu1label.setLayoutX(760);cpu1label.setLayoutY(190+300-10);cpu1label.setFont(new Font("Arial", 40));cpu1label.setRotate(90);
			 cpu2label = new Label("CPU 2 ");cpu2label.setLayoutX(1100);cpu2label.setLayoutY(50);cpu2label.setFont(new Font("Arial", 40));
			 cpu3label = new Label("CPU 3 ");cpu3label.setLayoutX(1700);cpu3label.setLayoutY(190+300+200);cpu3label.setFont(new Font("Arial", 40));cpu3label.setRotate(270);
		 safezoneplayer1 = new VBox();safezoneplayer1.setLayoutX(1410);safezoneplayer1.setLayoutY(790);
		 for (int i = 0 ; i < 4 ; i++ ){ 
				ImageView view2  = new ImageView(pic1); 
				view2.setFitWidth(30);view2.setFitHeight(30);
				view2.autosize();
				safezoneplayer1.getChildren().add(view2) ; 
			}
		 safezoneplayer2 = new HBox();
		 safezoneplayer2.setLayoutX(990);safezoneplayer2.setLayoutY(190+300+120);
		 for (int i = 0 ; i < 4 ; i++ ){ 
				ImageView view2  = new ImageView(pic1); 
				view2.setFitWidth(30);view2.setFitHeight(30);
				view2.autosize();
				safezoneplayer2.getChildren().add(view2) ; 
			}
		 safezoneplayer3 = new VBox();
		 safezoneplayer3.setLayoutX(1260);safezoneplayer3.setLayoutY(190);
		 for (int i = 0 ; i < 4 ; i++ ){ 
				ImageView view2  = new ImageView(pic1); 
				view2.setFitWidth(30);view2.setFitHeight(30);
				view2.autosize();
				safezoneplayer3.getChildren().add(view2) ; 
			}
		 safezoneplayer4 = new HBox();
		 safezoneplayer4.setLayoutX(990+300+300);safezoneplayer4.setLayoutY(190+300-30);
		 for (int i = 0 ; i < 4 ; i++ ){ 
				ImageView view2  = new ImageView(pic1); 
				view2.setFitWidth(30);view2.setFitHeight(30);
				view2.autosize();
				safezoneplayer4.getChildren().add(view2) ; 
				
			}
		 HOMEzoneplayer1 = new HBox();
		 HOMEzoneplayer1.setLayoutX(1300);HOMEzoneplayer1.setLayoutY(790+180);
		 for (int i = 0 ; i < 4 ; i++ ){ 
				ImageView view2  = new ImageView(pic1); 
				view2.setFitWidth(30);view2.setFitHeight(30);
				view2.autosize();
				HOMEzoneplayer1.getChildren().add(view2) ; 
			}
		 HOMEzoneplayer2 = new VBox();
		 HOMEzoneplayer2.setLayoutX(990-60-30);HOMEzoneplayer2.setLayoutY(190+300+120);
		 for (int i = 0 ; i < 4 ; i++ ){ 
				ImageView view2  = new ImageView(pic1); 
				view2.setFitWidth(30);view2.setFitHeight(30);
				view2.autosize();
				HOMEzoneplayer2.getChildren().add(view2) ; 
			}
		 HOMEzoneplayer3 = new HBox();
		 HOMEzoneplayer3.setLayoutX(1300);HOMEzoneplayer3.setLayoutY(100);
		 for (int i = 0 ; i < 4 ; i++ ){ 
				ImageView view2  = new ImageView(pic1); 
				view2.setFitWidth(30);view2.setFitHeight(30);
				view2.autosize();
				HOMEzoneplayer3.getChildren().add(view2) ; 
			}
		 HOMEzoneplayer4 = new VBox();
		 HOMEzoneplayer4.setLayoutX(990+300+300+60+90+30);HOMEzoneplayer4.setLayoutY(190+300-30);
		 for (int i = 0 ; i < 4 ; i++ ){ 
				ImageView view2  = new ImageView(pic1); 
				view2.setFitWidth(30);view2.setFitHeight(30);
				view2.autosize();
				HOMEzoneplayer4.getChildren().add(view2) ; 
			}

		
		 firepit = new Label("firepit");firepit.setFont(new Font("Arial", 30));firepit.setLayoutX(1335);firepit.setLayoutY(500);
		
		track = new ArrayList<Button>();
		for (int i = 0 ; i < 100 ; i++ ){
			Button cell = new Button();
			cell.setMinSize(50, 150);cell.setMaxSize(50, 150);
			cell.setOnAction(this);
			track.add(cell) ; 
		}
		
		  ourplayerhand = new VBox(10); 
		  ourplayerhand.setLayoutX(50);
		  ourplayerhand.setLayoutY(150);
		 
		 
		     clear =  new Button("clear my choice ") ; clear.setOnAction(this);
		    clear.setLayoutX(50);clear.setLayoutY(50);
		     endturn =  new Button("skip ") ; endturn.setOnAction(this);
		    endturn.setLayoutX(250);endturn.setLayoutY(50);
			currplayer = new Label("Current Player  : ") ;currplayer.setLayoutX(350);currplayer.setLayoutY(50);currplayer.setFont(new Font("Arial", 30));
			 turncounter = 0 ; 
			turn  = new Label("Turn "+ turncounter) ;turn.setLayoutX(350);turn.setLayoutY(150);turn.setFont(new Font("Arial", 30));
			Image back = new Image("Ace.png");
			ImageView viewback = new ImageView(back);viewback.setScaleX(0.15);viewback.setScaleY(0.15);
			viewback.setLayoutX(720);viewback.setLayoutY(-300);
			 
		root.getChildren().add(rec);
		root.getChildren().add(hboxtrack1);
		root.getChildren().add(vboxtrack2);
		root.getChildren().add(hbox1track3);
		root.getChildren().add(vbox1track4);
		root.getChildren().add(safezoneplayer1);root.getChildren().add(safezoneplayer2);root.getChildren().add(safezoneplayer3);root.getChildren().add(safezoneplayer4);
		root.getChildren().add(HOMEzoneplayer1);root.getChildren().add(HOMEzoneplayer2);root.getChildren().add(HOMEzoneplayer3);root.getChildren().add(HOMEzoneplayer4);
		root.getChildren().add(playerlabel);
		root.getChildren().add(endturn);
		root.getChildren().add(clear);
		root.getChildren().add(firepit);
		root.getChildren().add( cpu1label );
		root.getChildren().add( cpu2label);
		root.getChildren().add( cpu3label) ;
		root.getChildren().add(currplayer) ;
		root.getChildren().add(turn) ;
		root.getChildren().add(viewback) ;
		root.getChildren().add(ourplayerhand) ;		 

		root.getChildren().add(split) ;root.getChildren().add(valueLabel) ;
		stage1.setScene(scene);
		stage1.show();
		
		nextturn();
		}

	private void nextturn() {
		turncounter ++ ; 
		
		hbox1track3.getChildren().clear();
		for (int  i =37  ; i >=13 ; i--){
			Cell cell = game.getBoard().getTrack().get(i) ;
			String m_image_s = getinmarblecolor(cell.getMarble());
			Image  m_image = new Image(m_image_s); 
			ImageView view2  = new ImageView(m_image);
			
			view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			track.get(i).setGraphic(view2);track.get(i).setMaxSize(30, 30);track.get(i).setMinSize(30, 30);
			
			hbox1track3.getChildren().add(track.get(i)) ;
			
		}
		vboxtrack2.getChildren().clear();
		for (int  i =38 ; i <=62  ; i++){
			Cell cell = game.getBoard().getTrack().get(i) ; 
			String m_image_s = getinmarblecolor(cell.getMarble());
			Image  m_image = new Image(m_image_s); 
			ImageView view2  = new ImageView(m_image);
			
			view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			track.get(i).setGraphic(view2);track.get(i).setMaxSize(30, 30);track.get(i).setMinSize(30, 30);
			
			vboxtrack2.getChildren().add(track.get(i)) ;
		}
		hboxtrack1.getChildren().clear();
		for (int  i =63 ; i <=87  ; i++){
			

			Cell cell = game.getBoard().getTrack().get(i) ; 
			String m_image_s = getinmarblecolor(cell.getMarble());
			Image  m_image = new Image(m_image_s); 
			ImageView view2  = new ImageView(m_image);
			view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();

			track.get(i).setGraphic(view2);track.get(i).setMaxSize(30, 30);track.get(i).setMinSize(30, 30);
			
			hboxtrack1.getChildren().add(track.get(i)) ;
		}
		
		
		vbox1track4.getChildren().clear();
		for (int  i =88 ; i >=12  ; i ++ ){
			Cell cell = game.getBoard().getTrack().get(i) ; 
			String m_image_s = getinmarblecolor(cell.getMarble());
			Image  m_image = new Image(m_image_s); 
			ImageView view2  = new ImageView(m_image);view2.setFitWidth(30);view2.setFitHeight(30);
			
			track.get((i+100)%100).setGraphic(view2);track.get(i).setMaxSize(30, 30);track.get(i).setMinSize(30, 30);
			
			track.get((i+100)%100).setGraphic(view2);
			vbox1track4.getChildren().add(track.get((i+100)%100)) ;
			
			if (i == 99 ){i=0;}
			
		}
		for (int  i =0 ; i <=12  ; i ++ ){
			Cell cell = game.getBoard().getTrack().get(i) ; 
			String m_image_s = getinmarblecolor(cell.getMarble());
			Image  m_image = new Image(m_image_s); 
			ImageView view2  = new ImageView(m_image);view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			track.get((i+100)%100).setGraphic(view2);track.get(i).setMaxSize(30, 30);track.get(i).setMinSize(30, 30);
			
			track.get((i+100)%100).setGraphic(view2);
			vbox1track4.getChildren().add(track.get((i+100)%100)) ;
			
			
		}
		/*----------------------------------------------------------------------------------------------------------------------*/
		HOMEzoneplayer1.getChildren().clear();
		for (int  i =0 ; i < game.getPlayers().get(0).getMarbles().size() ; i ++ ){
			Marble marble = game.getPlayers().get(0).getMarbles().get(i); 
			String m_image_s = getinmarblecolor(marble);
			Image  m_image = new Image(m_image_s);
			ImageView view2  = new ImageView(m_image);view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			HOMEzoneplayer1.getChildren().add(view2) ;
			
			
		}
		HOMEzoneplayer2.getChildren().clear();
		for (int  i =0 ; i < game.getPlayers().get(1).getMarbles().size() ; i ++ ){
			Marble marble = game.getPlayers().get(1).getMarbles().get(i); 
			String m_image_s = getinmarblecolor(marble);
			Image  m_image = new Image(m_image_s);
			ImageView view2  = new ImageView(m_image);view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			HOMEzoneplayer2.getChildren().add(view2) ;
			
			
		}
		HOMEzoneplayer3.getChildren().clear();
		for (int  i =0 ; i < game.getPlayers().get(2).getMarbles().size() ; i ++ ){
			Marble marble = game.getPlayers().get(2).getMarbles().get(i); 
			String m_image_s = getinmarblecolor(marble);
			Image  m_image = new Image(m_image_s);
			ImageView view2  = new ImageView(m_image);view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			HOMEzoneplayer3.getChildren().add(view2) ;
			
			
		}
		HOMEzoneplayer4.getChildren().clear();
		for (int  i =0 ; i < game.getPlayers().get(3).getMarbles().size() ; i ++ ){
			Marble marble = game.getPlayers().get(3).getMarbles().get(i); 
			String m_image_s = getinmarblecolor(marble);
			Image  m_image = new Image(m_image_s);
			ImageView view2  = new ImageView(m_image);view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			HOMEzoneplayer4.getChildren().add(view2) ;
			
			
		}
		/*----------------------------------------------------------------------------------------------------------------------*/
		safezoneplayer1.getChildren().clear();
		for (int  i =0 ; i < 4 ; i ++ ){
			Marble marble = game.getBoard().getSafeZones().get(0).getCells().get(i).getMarble(); 
			String m_image_s = getinmarblecolor(marble);
			Image  m_image = new Image(m_image_s);
			ImageView view2  = new ImageView(m_image);view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			safezoneplayer1.getChildren().add(view2) ;
			
			
		}
		safezoneplayer2.getChildren().clear();
		for (int  i =0 ; i < 4 ; i ++ ){
			Marble marble = game.getBoard().getSafeZones().get(1).getCells().get(i).getMarble(); 
			String m_image_s = getinmarblecolor(marble);
			Image  m_image = new Image(m_image_s);
			ImageView view2  = new ImageView(m_image);view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			safezoneplayer2.getChildren().add(view2) ;
			
			
		}
		safezoneplayer3.getChildren().clear();
		for (int  i =0 ; i < 4 ; i ++ ){
			Marble marble = game.getBoard().getSafeZones().get(2).getCells().get(i).getMarble(); 
			String m_image_s = getinmarblecolor(marble);
			Image  m_image = new Image(m_image_s);
			ImageView view2  = new ImageView(m_image);view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			safezoneplayer3.getChildren().add(view2) ;
			
			
		}
		safezoneplayer4.getChildren().clear();
		for (int  i =0 ; i < 4 ; i ++ ){
			Marble marble = game.getBoard().getSafeZones().get(3).getCells().get(i).getMarble(); 
			String m_image_s = getinmarblecolor(marble);
			Image  m_image = new Image(m_image_s);
			ImageView view2  = new ImageView(m_image);view2.setFitWidth(30);view2.setFitHeight(30);
			view2.autosize();
			safezoneplayer4.getChildren().add(view2) ;	
		}
		
		/*----------------------------------------------------------------------------------------------------------------------*/
		playerlabel.setText(game.getPlayers().get(0).getName()+"\n" + " has "  + game.getPlayers().get(0).getHand().size() +"cards" ) ; 
		cpu1label.setText(game.getPlayers().get(1).getName()+"\n" + " has "  + game.getPlayers().get(1).getHand().size() +"cards" ) ; 
		cpu2label.setText(game.getPlayers().get(2).getName()+"\n" + " has "  + game.getPlayers().get(2).getHand().size() +"cards" ) ;
		cpu3label.setText(game.getPlayers().get(3).getName()+"\n" + " has "  + game.getPlayers().get(3).getHand().size() +"cards" ) ; 
		
		currplayer .setText("Current player is : "+ game.getActivePlayerColour());
		turn.setText("Turn : " + turncounter);
		
		
		
		/*----------------------------------------------------------------------------------------------------------------------*/
		if (game.getFirePit().size() >  0){
			int lastind = game.getFirePit().size()  - 1 ; 
			if (game.getFirePit().get(lastind) != null ){
				String cardpic = getinCard(game.getFirePit().get(lastind));
				Image firepit = new Image(cardpic);
				 viewfirepit = new ImageView(firepit) ; 
			}
		}
		
		/*----------------------------------------------------------------------------------------------------------------------*/
		ourplayerhand.getChildren().clear();
		cardsButton = new ArrayList<Button>();
		for (int i = 0 ; i < game.getPlayers().get(0).getHand().size() ; i ++ ){
			System.out.println(i);
			Card cur = game.getPlayers().get(0).getHand().get(i) ; 
			String cardp = getinCard(cur);
			Image cardpic = new Image(cardp);
			ImageView viewcard = new ImageView(cardpic) ;
			String  cardinfo  ; 
			if (cur instanceof Standard ){
				Standard str = (Standard)cur ;
				cardinfo = str.getName() + " Rank is " + str.getRank() ;
			}
			else {
				cardinfo = cur.getName() ;
			}
			bt3 =new Button(cardinfo,viewcard);bt3.setOnAction(this);
			cardsButton.add(bt3);bt3.setMaxSize(300, 174);
			bt3.setMinSize(300, 174);
			ourplayerhand.getChildren().add(bt3) ;
		}

	}

	private String getinmarblecolor(Marble marble) {
		
		if (marble == null){return  "images (1).png"; }
		else{
			Colour color = marble.getColour() ; 
			switch (color){
				case RED : return "redm.png";  
				case BLUE : return "bluem.png"; 
				case YELLOW : return  "yellowm.png";
				case GREEN : return "greenm.png" ;  
				default :return  "images (1).png"; 
			}		
			}
	}

	private String getinCard(Card card) {  
		switch (card.getName()){
			case "Ace" : return "1.png";  
			case "Two" : return "2.png"; 
			case "Three" : return "3.png"; 
			case "Four" : return "4.png"; 
			case "Five" : return "5.png"; 
			case "Six" : return "6.png"; 
			case "Seven" : return "7.png"; 
			case "Eight" : return "8.png"; 
			case "Nine" : return "9.png"; 
			case "Ten" : return "10.png"; 
			case "Jack" : return "11.png"; 
			case "Queen" : return "13.png"; 
			case "King" : return "12.png"; 
			case "MarbleBurner" : return "14.png"; 
			case "MarbleSaver" : return "15.png"; 
			default :return  null ; 
		}		
	}
	private void showerror(String title, String message) {
	        Stage window = new Stage();

	        window.initModality(Modality.APPLICATION_MODAL);
	        window.setTitle(title);
	        window.setMinWidth(800);

	        Label label = new Label(message);
	        label.setTextFill(Color.RED);
	        label.setFont(Font.font("System", FontWeight.BOLD, 14));
	        label.setWrapText(true);

	        Button closeButton = new Button("Close");
	        closeButton.setOnAction(e -> window.close());
	        closeButton.setDefaultButton(true);

	        VBox layout = new VBox(15);
	        layout.setPadding(new Insets(20));
	        layout.getChildren().addAll(label, closeButton);
	        layout.setAlignment(Pos.CENTER);

	        Scene scene = new Scene(layout);
	        window.setScene(scene);
	        window.showAndWait();
	    }


	 public static void showCreditsPopup() {
	        Stage window = new Stage();

	        window.initModality(Modality.APPLICATION_MODAL);
	        window.setTitle("Credits");
	        window.setMinWidth(800);

	        Label label = new Label("Credits");
	        label.setTextFill(Color.RED);
	        label.setFont(Font.font("System", FontWeight.BOLD, 14));
	        label.setWrapText(true);

	        Button closeButton = new Button("Close");
	        closeButton.setOnAction(e -> window.close());
	        closeButton.setDefaultButton(true);

	        VBox layout = new VBox(15);
	        layout.setPadding(new Insets(20));
	        layout.getChildren().addAll(label, closeButton);
	        layout.setAlignment(Pos.CENTER);

	        Scene scene = new Scene(layout);
	        window.setScene(scene);
	        window.showAndWait();
	        }
	
	

	 public void nextPlayerTurnWithDelay(Runnable nextTurnAction) {
	     PauseTransition pause = new PauseTransition(Duration.seconds(1));
	     pause.setOnFinished(event -> nextTurnAction.run());
	     pause.play();
	 }

}





