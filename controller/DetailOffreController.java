/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import models.Offre;
import models.Categorie; 
import models.User;
import services.Userservices;
import services.categorieService;
import services.offreService;

/**
 * FXML Controller class
 *
 * @author Root
 */
public class DetailOffreController implements Initializable {

    @FXML
    private Label titreOffre;
    @FXML
    private Label typeOffre;
    @FXML
    private Label dateOffre;
    @FXML
    private Label descriptionOffre;
    @FXML
    private Label categorieOffre;
    @FXML
    private Label nomUser;
    @FXML
    private Label adresseUser;
    @FXML
    private Label numeroUser;
    @FXML
    private Label emailUser;
    @FXML
    private Button troquer;
    @FXML
    private Button demandeExpertise;

    /**
     * Initializes the controller class.
     */
    public static Offre oo;
    
    Categorie c = new Categorie();
   offreService os = new offreService(); 
   categorieService cs = new categorieService();
    Userservices us= new Userservices(); 
    //os.OffreGetById(ClientitemController.of.g)
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        int idoffre = ClientitemController.of.getId();
      titreOffre.setText(ClientitemController.of.getTitre());
      typeOffre.setText(ClientitemController.of.getType());
      dateOffre.setText(ClientitemController.of.getDate().toString());
      descriptionOffre.setText(ClientitemController.of.getDescription());
      categorieOffre.setText(ClientitemController.of.getCategorie().getNom());
      
     // int id_user = os.afficherOffreIdUser(idoffre); 
      
      User user= us.getbyid_user(os.afficherOffreIdUser(idoffre));
      nomUser.setText(user.getNom()+" "+user.getPrenom());
      adresseUser.setText(user.getAdresse());
        numeroUser.setText(Integer.toString(user.getNumero()));
     emailUser.setText(user.getEmail());

      
    }    

    @FXML
    private void troquer(ActionEvent event) throws IOException {
        
        Parent root7 = FXMLLoader.load(getClass().getResource("../gui/AjoutTroc.fxml"));
            Scene scene7 = new Scene(root7);
            Stage stage7;
            stage7 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage7.setScene(scene7);
            stage7.show(); 
        
    }

    @FXML
    private void demandeExpertise(ActionEvent event) throws IOException {
        
             Parent root7 = FXMLLoader.load(getClass().getResource("../gui/AjouterExpertise.fxml"));
            Scene scene7 = new Scene(root7);
            Stage stage7;
            stage7 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage7.setScene(scene7);
            stage7.show(); 
            oo = os.OffreGetById( ClientitemController.of.getId());
        
        
    }
    
}
