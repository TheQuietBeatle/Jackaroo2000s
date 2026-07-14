package applications;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Scene1controller {
	private Stage stage ;
	private Scene scene ; 
	private Parent root ; 
	public void switch_to_playscene(ActionEvent event ) throws IOException{
		System.out.println("loading ..................");
		//root = FXMLLoader.load(getClass().getResource("Sceneplay.fxml")) ; 
		root = FXMLLoader.load(getClass().getResource("Name.fxml")) ; 

		stage = (Stage)((Node)event.getSource()).getScene().getWindow() ;
		scene = new Scene(root) ; 
		stage.setScene(scene);
		stage.show();
	}
	public void Credits(ActionEvent e){
		System.out.println("George Sameh Kasdy Hanna , mina hany , hoss , amir  ");
	}
	public void switch_to_menuscene(ActionEvent event ) throws IOException{
		Parent root = FXMLLoader.load(getClass().getResource("Main.fxml")) ; 
		stage = (Stage)((Node)event.getSource()).getScene().getWindow() ;
		scene = new Scene(root) ; 
		stage.setScene(scene);
		stage.show();
	}
}
