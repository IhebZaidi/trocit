/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Models.Livraison;
import Models.Troc;
import Services.LivraisonService;
import Services.TrocService;
import java.net.URL;
import java.sql.Date;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;


/**
 * FXML Controller class
 *
 * @author Youssef
 */
public class AjoutlivraisonController implements Initializable {
    
    ObservableList<String> etatlivraisonList = FXCollections.observableArrayList("Livré","En Attente");
    
    @FXML
    private TextField id_troc;
    @FXML
    private TextField id_livreur;
    @FXML
    private DatePicker date_demande;
    @FXML
    private DatePicker date_livraison;
    @FXML
    private ChoiceBox<String> etat_livraison;
    @FXML
    private Button ajouter;


    
    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        etat_livraison.setValue("Livré");
        etat_livraison.setItems(etatlivraisonList);
        // TODO
    }    
    
     @FXML
    private void ajouter(ActionEvent event) {
     
           Livraison l = new Livraison();

        
        int resIDTROC = Integer.valueOf(id_troc.getText());
        int resIDLIVREUE = Integer.valueOf(id_livreur.getText());
        Date resDateDemande= new Date(date_demande.getValue().getYear(),date_demande.getValue().getMonthValue(),date_demande.getValue().getDayOfMonth());
        Date resDateLivraison= new Date(date_livraison.getValue().getYear(),date_livraison.getValue().getMonthValue(),date_livraison.getValue().getDayOfMonth());
        String resEtat = etat_livraison.getValue();

       

        
        LivraisonService  psd = new LivraisonService ();

        //Walletservices wcd = new Walletservices();
        l = new Livraison(resIDTROC,resIDLIVREUE,resDateDemande,resDateLivraison,resEtat);
                
        psd.addLivraison(l);
        
        

        
        
        
        
        
    }
    
    
    
    
}
