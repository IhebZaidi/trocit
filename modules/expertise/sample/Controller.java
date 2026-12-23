package sample;

import Interface.MyListener10;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import Models.Expertise;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import Services.ExpertiseService;

public class Controller implements Initializable {

    @FXML
    private HBox recentlyPlayedContainer;

    @FXML
    private HBox favoriteContainer;
    Expertise song;
     private MyListener10 myListener10;
    List<Expertise> recentlyPlayed;
    List<Expertise> favorites;
    ExpertiseService gs = new ExpertiseService();
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        recentlyPlayed = new ArrayList<>(getRecentlyPlayed());
        favorites = new ArrayList<>(getFavorites());

        try {
            for (Expertise song : recentlyPlayed) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("song.fxml"));

                VBox vBox = fxmlLoader.load();
                SongController songController = fxmlLoader.getController();
                songController.setData(song,myListener10);

                recentlyPlayedContainer.getChildren().add(vBox);
            }

            for (Expertise song : favorites) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("song.fxml"));

                VBox vBox = fxmlLoader.load();
                SongController songController = fxmlLoader.getController();
                songController.setData(song,myListener10);

                favoriteContainer.getChildren().add(vBox);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private List<Expertise> getRecentlyPlayed() {
         List<Expertise> fruits = new ArrayList<>();
        
        fruits =gs.afficherexpertise();
        
        

        return fruits;
    }

    public List<Expertise> getFavorites(){
        List<Expertise> fruits = new ArrayList<>();
        
        fruits =gs.afficherexpertise();
        
        

        return fruits;
    }
}
