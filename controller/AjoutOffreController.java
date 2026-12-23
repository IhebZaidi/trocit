/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import models.Offre; 
import models.Categorie; 
import models.User;
import models.Wallet;
import services.categorieService;
import services.offreService;

/**
 * FXML Controller class
 *
 * @author Root
 */
public class AjoutOffreController implements Initializable {

    @FXML
    private TextField TFtitre;
    @FXML
    private RadioButton RBbien;
    @FXML
    private ToggleGroup typeajout;
    @FXML
    private RadioButton RBservice;
    @FXML
    private DatePicker date;
    @FXML
    private ChoiceBox<String> CBcategorie;
    @FXML
    private TextArea TAdescription;
    categorieService cs = new categorieService(); 
    offreService os = new offreService();
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
         List<String> listecategorie =cs.affichercategorieId() ; 
       CBcategorie.getItems().addAll(listecategorie); 
        
       

    }    
    

    @FXML
    private void ajouter(ActionEvent event) {
     int test=0; 
        LocalDate date1 = date.getValue();
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Alert");
        alert.setHeaderText("Champ obligatoire");
// LocalDate date1 = date.getValue();
            if (TFtitre.getText().isEmpty()){
            
            alert.setContentText("Saisir le titre ! ");
            alert.showAndWait();
            test=1;
        }
        if (type()==""){
                
		alert.setContentText("Saisir le type ! ");
		alert.showAndWait();    
                test=1;
        }
        if (TAdescription.getText().isEmpty()){
            alert.setContentText("Saisir la description ! ");
            alert.showAndWait();
            test=1;
        }
        //System.out.println(date1);
      //  String ds= date1.toString();
       if (date1==null){
           alert.setContentText("Saisir le date ! ");
           alert.showAndWait();  
           test=1;
        }
        //System.out.println(date1);
        
//System.out.println(CBcategorie.getSelectionModel().getSelectedItem());
        if (CBcategorie.getValue()==null){
            alert.setContentText("Saisir la categorie ! ");
           alert.showAndWait();   
           test=1;
        }
        if(test==0) {
            
            Date date = Date.valueOf(date1);
            Categorie c = new Categorie(CBcategorie.getValue(),"");
             categorieService c1 = new categorieService(); 
             Wallet w5 = new Wallet(2, 100, 1, "20/01/2023");
         User p1 = new User(WelcomeController.v.getId(),"fahmi", "zeidi", 12345, "fedi@ncib","tunis","0000","homme","troqueur",w5);
        
        offreService os= new offreService();
            Offre o = new Offre(TFtitre.getText(),type(),TAdescription.getText(),date,c,p1); 
            os.ajouterOffre(o, c,p1);
        }
        
    }
      public String type(){
        String r="";
        if (RBbien.isSelected()){
            r=RBbien.getText();
        }
        else if (RBservice.isSelected()){
            r=RBservice.getText(); 
        }
        return r; 
    }    
    
    
}
