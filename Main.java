package trees;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import trees.gui.binaryvizualizer;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException{
    	primaryStage.setTitle("Binary tree visualization");
    	primaryStage.setScene(new binaryvizualizer().start(primaryStage));
    }
      

    public static void main(String[] args) {
        launch(args);
    }
}
