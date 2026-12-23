package sample;

import Interface.MyListener10;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import Models.Expertise;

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

    private Expertise song;
    
    
   
    private MyListener10 myListener10;

    public void setData(Expertise fruit, MyListener10 myListener) {
        this.song = fruit;
        this.myListener10 = myListener;
      //  songName.setText(song.getNom());
       // artist.setText(song.getPrenom());
        
    }
    
    
    
    
    
   
}
