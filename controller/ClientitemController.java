package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import models.User;
import models.Offre;
import gui.MyListner_offre;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import services.categorieService;
import services.offreService;
public class ClientitemController {
    @FXML
    private ImageView img;

    @FXML
    private Label songName;

    @FXML
    private Label artist;

    private Offre offre;
    
    public static Offre of = new Offre();
    offreService os = new offreService();
   
    private MyListner_offre myListener;
    @FXML
    private Button detailsOffre;

    public void setData(Offre o, MyListner_offre myListener) {
        this.offre = o;
        this.myListener = myListener;
        songName.setText(offre.getTitre());
        artist.setText(offre.getType());
        
    }

    @FXML
    private void detailsOffre(ActionEvent event) {
     of = os.OffreGetById(offre.getId());
     categorieService.verif_view();
             FXMLLoader loader = new FXMLLoader ();
                            loader.setLocation(getClass().getResource("../gui/detailOffre.fxml"));
                            try {
                                loader.load();
                            } catch (IOException ex) {
                                Logger.getLogger(ClientitemController.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            
                           
                            Parent parent = loader.getRoot();
                            Stage stage = new Stage();
                            stage.setScene(new Scene(parent));
                            stage.initStyle(StageStyle.UTILITY);
                            stage.show();
    }
    
    
    
    
    
   
}
