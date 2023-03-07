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
import java.time.LocalDate;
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
import javafx.stage.Stage;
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
        id_livreur.setText(String.valueOf(controller.WelcomeController.v.getId()));
        System.out.print(String.valueOf(controller.WelcomeController.v.getId()));
    }    
    void setUpdate(boolean b) {
        this.update = b;

    }
    @FXML
    private void modifier(ActionEvent event) {
        
         Livraison l = new Livraison();
          LocalDate localDate = date_demande.getValue();
                LocalDate localDate1 = date_livraison.getValue();

        int resIDTROC = Integer.valueOf(id_troc.getText());
        int resIDLIVREUE = Integer.valueOf(id_livreur.getText());
        Date resDateDemande = Date.valueOf(localDate);
        Date resDateLivraison = Date.valueOf(localDate1);
        String resEtat = etat_livraison.getValue();
        //Walletservices wcd = new Walletservices();
        LivraisonService  psd = new LivraisonService ();
       

        l = new Livraison(resIDTROC,resIDLIVREUE,resDateDemande,resDateLivraison,resEtat);


        psd.modifierLivraison(l,LivraisonsController.x);
        ((Stage)(((Button)event.getSource()).getScene().getWindow())).close();
        
 


        
    }
    
    @FXML
    private void quitter(ActionEvent event) {
        System.exit(1);
    }
    
     void setTextField(String restrocid, String livreurid, String resetat,String dateDemande,String dateLivraison) {

        id_troc.setText(restrocid);
        id_livreur.setText(String.valueOf(controller.WelcomeController.v.getId()));
        etat_livraison.setValue(resetat);
        initDatePicker(dateDemande);
        initDatePicker1(dateLivraison);


        




    }
     
     public void initDatePicker(String dateDemande) {
    LocalDate localDateDemande = LocalDate.parse(dateDemande);
    date_demande.setValue(localDateDemande);
   
}
 public void initDatePicker1(String dateLivraison) {
    LocalDate localDateLivraison = LocalDate.parse(dateLivraison);
    date_livraison.setValue(localDateLivraison);}
  
}
