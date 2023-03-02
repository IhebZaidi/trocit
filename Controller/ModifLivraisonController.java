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
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.util.Callback;

/**
 * FXML Controller class
 *
 * @author Youssef
 */
public class ModifLivraisonController implements Initializable {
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
    private Button modifier;
    
    private boolean update;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
         etat_livraison.setValue("Livré");
        etat_livraison.setItems(etatlivraisonList);
    }    
    void setUpdate(boolean b) {
        this.update = b;

    }
    @FXML
    private void modifier(ActionEvent event) {
        
         Livraison l = new Livraison();

        int resIDTROC = Integer.valueOf(id_troc.getText());
        int resIDLIVREUE = Integer.valueOf(id_livreur.getText());
        Date resDateDemande= new Date(date_demande.getValue().getYear(),date_demande.getValue().getMonthValue(),date_demande.getValue().getDayOfMonth());
        Date resDateLivraison= new Date(date_livraison.getValue().getYear(),date_livraison.getValue().getMonthValue(),date_livraison.getValue().getDayOfMonth());
        String resEtat = etat_livraison.getValue();
        //Walletservices wcd = new Walletservices();
        LivraisonService  psd = new LivraisonService ();
       

        l = new Livraison(resIDTROC,resIDLIVREUE,resDateDemande,resDateLivraison,resEtat);


        psd.modifierLivraison(l,AfficherLivraisonController.x);

        
    }
    
    @FXML
    private void quitter(ActionEvent event) {
        System.exit(1);
    }
    
     void setTextField(String restrocid, String livreurid, String resetat) {

        id_troc.setText(restrocid);
        id_livreur.setText(livreurid);
        etat_livraison.setValue(resetat);
        




    }

  
}
