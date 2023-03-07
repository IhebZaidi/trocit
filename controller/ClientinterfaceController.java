package controller;

import controller.WelcomeController;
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
import gui.MyListener_user;
import gui.MyListner_offre;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.scene.input.MouseEvent;
import javafx.stage.StageStyle;
import services.offreService;
import services.categorieService;
import models.Offre;
import models.Categorie;


public class ClientinterfaceController implements Initializable {

    @FXML
    private HBox recentlyPlayedContainer;


    public static int x = WelcomeController.v.getNumero();
    
    private HBox favoriteContainer;
    Offre offre;
    categorieService cs = new categorieService(); 
     private MyListner_offre myListener;
    List<Offre> recentlyPlayed;
    List<Offre> favorites;
    offreService os = new offreService();
    @FXML
    private Label username;
    @FXML
    private Button profile;
    @FXML
    private Label categoriePopulaire;
    @Override
    public void initialize(URL location, ResourceBundle resources) {
      categoriePopulaire.setText(cs.categoriePopulaire());
            System.out.println("aaaaaa : "+cs.categoriePopulaire());
        
        username.setText(WelcomeController.v.getNom());        
        
        recentlyPlayed = new ArrayList<>(getRecentlyPlayed());
       // favorites = new ArrayList<>(getFavorites());

        try {
            for (Offre o : recentlyPlayed) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../gui/clientitem.fxml"));

                VBox vBox = fxmlLoader.load();
                ClientitemController songController = fxmlLoader.getController();
                songController.setData(o,myListener);

                recentlyPlayedContainer.getChildren().add(vBox);
            }

           /* for (Offre o : favorites) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../gui/clientitem.fxml"));

                VBox vBox = fxmlLoader.load();
                ClientitemController songController = fxmlLoader.getController();
                songController.setData(o,myListener);

                favoriteContainer.getChildren().add(vBox);
            }*/
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private List<Offre> getRecentlyPlayed() {
         List<Offre> offres = new ArrayList<>();
        
        offres = os.afficherOffreSaufUser(WelcomeController.v.getId());
        
        

        return offres;
    }

   /* public List<Offre> getFavorites(){
         List<Offre> offres = new ArrayList<>();
        
        offres = os.afficherOffre();
        
        

        return offres;
    }*/

    @FXML
    private void profile(ActionEvent event) throws IOException {
        
        Parent root7 = FXMLLoader.load(getClass().getResource("../gui/Profil.fxml"));
            Scene scene7 = new Scene(root7);
            Stage stage7;
            stage7 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage7.setScene(scene7);
            stage7.show(); 
        
    }

    @FXML
    private void AjouterOffre(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader ();
                            loader.setLocation(getClass().getResource("../gui/AjoutOffre.fxml"));
                            try {
                                loader.load();
                            } catch (IOException ex) {
                                Logger.getLogger(ClientinterfaceController.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            
                           
                            Parent parent = loader.getRoot();
                            Stage stage = new Stage();
                            stage.setScene(new Scene(parent));
                            stage.initStyle(StageStyle.UTILITY);
                            stage.show();
        
    }

    @FXML
    private void don(MouseEvent event) {
                          FXMLLoader loader = new FXMLLoader ();
                            loader.setLocation(getClass().getResource("../gui/market.fxml"));
                            try {
                                loader.load();
                            } catch (IOException ex) {
                                Logger.getLogger(ClientinterfaceController.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            
                           
                            Parent parent = loader.getRoot();
                            Stage stage = new Stage();
                            stage.setScene(new Scene(parent));
                            stage.initStyle(StageStyle.UTILITY);
                            stage.show();
        
        
    }

    @FXML
    private void club(MouseEvent event) {
        
                            FXMLLoader loader = new FXMLLoader ();
                            loader.setLocation(getClass().getResource("../gui/AfficherClubUser.fxml"));
                            try {
                                loader.load();
                            } catch (IOException ex) {
                                Logger.getLogger(ClientinterfaceController.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            
                           
                            Parent parent = loader.getRoot();
                            Stage stage = new Stage();
                            stage.setScene(new Scene(parent));
                            stage.initStyle(StageStyle.UTILITY);
                            stage.show();
        
        
    }
}
