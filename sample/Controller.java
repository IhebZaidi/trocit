package sample;

import controller.WelcomeController;
import gui.MyListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import models.User;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import services.Userservices;

public class Controller implements Initializable {

    @FXML
    private HBox recentlyPlayedContainer;


    
    
    @FXML
    private HBox favoriteContainer;
    User song;
     private MyListener myListener;
    List<User> recentlyPlayed;
    List<User> favorites;
    Userservices gs = new Userservices();
    @FXML
    private Label username;
    @FXML
    private Button profile;
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        
        
        
        username.setText(WelcomeController.v.getNom());        
        
        recentlyPlayed = new ArrayList<>(getRecentlyPlayed());
        favorites = new ArrayList<>(getFavorites());

        try {
            for (User song : recentlyPlayed) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("song.fxml"));

                VBox vBox = fxmlLoader.load();
                SongController songController = fxmlLoader.getController();
                songController.setData(song,myListener);

                recentlyPlayedContainer.getChildren().add(vBox);
            }

            for (User song : favorites) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("song.fxml"));

                VBox vBox = fxmlLoader.load();
                SongController songController = fxmlLoader.getController();
                songController.setData(song,myListener);

                favoriteContainer.getChildren().add(vBox);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private List<User> getRecentlyPlayed() {
         List<User> fruits = new ArrayList<>();
        
        fruits =gs.afficheruser();
        
        

        return fruits;
    }

    public List<User> getFavorites(){
        List<User> fruits = new ArrayList<>();
        
        fruits =gs.afficheruser();
        
        

        return fruits;
    }

    @FXML
    private void profile(ActionEvent event) throws IOException {
        
        Parent root7 = FXMLLoader.load(getClass().getResource("../gui/FXML.fxml"));
            Scene scene7 = new Scene(root7);
            Stage stage7;
            stage7 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage7.setScene(scene7);
            stage7.show(); 
        
    }
}
