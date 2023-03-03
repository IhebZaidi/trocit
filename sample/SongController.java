package sample;

import gui.MyListener;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import models.User;

/**
 * Created by Mahmoud Hamwi on 02-Feb-21.
 */
public class SongController {
    @FXML
    private ImageView img;

    @FXML
    private Label songName;

    @FXML
    private Label artist;

    private User song;
    
    
   
    private MyListener myListener;

    public void setData(User fruit, MyListener myListener) {
        this.song = fruit;
        this.myListener = myListener;
        songName.setText(song.getNom());
        artist.setText(song.getPrenom());
        
    }
    
    
    
    
    
   
}
