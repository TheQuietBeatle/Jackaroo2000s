package applications;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class Scene3controller {

	@FXML
	Label nameLabel;
	
	public void displayName(String username) {
		nameLabel.setText("Hello: " + username);
	}
	
}