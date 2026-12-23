/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controllers;

import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import services.offreService;
import models.Offre;
import models.Categorie; 
import services.categorieService;
import javafx.scene.input.MouseEvent;
import javafx.event.EventHandler;
import javafx.animation.PauseTransition;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import javafx.util.Duration;
import services.clickService;
/**
 * FXML Controller class
 *
 * @author Root
 */
public class ApplicationController implements Initializable {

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
    private TextField TFtitreModif;
    @FXML
    private DatePicker dateModif;
    @FXML
    private ChoiceBox<String> CBcategorieModif;
    @FXML
    private RadioButton RBbienModif;
    @FXML
    private ToggleGroup typemodif;
    @FXML
    private RadioButton RBserviceModif;
    @FXML
    private TextArea TAdescriptionModif;
    @FXML
    private TextArea TAdescription;
    @FXML
    private ChoiceBox<Integer> CBidModif;
    @FXML
    private ChoiceBox<Integer> CBidSupp;
    @FXML
    private ListView<Offre> listviewOffre;
    @FXML
    private TextArea TAdescriptionCategorie;
    @FXML
    private ChoiceBox<String> CBidModifCategorie;
    @FXML
    private TextArea TAdescriptionModifCategorie;
    @FXML
    private ChoiceBox<String> CBidSuppCategorie;
    @FXML
    private ListView<Categorie> listviewCategorie;
    @FXML
    private TextField TFnomCategorie;
    categorieService cs = new categorieService(); 
    offreService os = new offreService();
    clickService click = new clickService(); 
    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        
       List<String> listecategorie =cs.affichercategorieId() ; 
       CBcategorie.getItems().addAll(listecategorie); 
       
       List<Integer> listeoffre =os.afficherOffreId(); 
       CBidModif.getItems().addAll(listeoffre);
       CBcategorieModif.getItems().addAll(listecategorie);
       CBidSupp.getItems().addAll(listeoffre);
       CBidSuppCategorie.getItems().addAll(listecategorie); 
       CBidModifCategorie.getItems().addAll(listecategorie);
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
            Offre o = new Offre(TFtitre.getText(),type(),TAdescription.getText(),date,c); 
            offreService os = new offreService(); 
            os.ajouterOffre(o, c);
        }
        
    }
      public String type(){
        String r="";
        if (RBbien.isSelected()||RBbienModif.isSelected()){
            r=RBbien.getText();
        }
        else if (RBservice.isSelected()||RBserviceModif.isSelected()){
            r=RBservice.getText(); 
        }
        return r; 
    }
    @FXML
    private void affecter(ActionEvent event) {
        
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Alert");
        if (CBidModif.getValue()==null){
             alert.setContentText("Saisir l'id !");
               alert.showAndWait();
        }
        else {
            offreService os = new offreService(); 
            Offre o = os.OffreGetById(CBidModif.getValue()); 
            TFtitreModif.setText(o.getTitre());
            TAdescriptionModif.setText(o.getDescription());
            
            
        }
    }

    @FXML
    private void modifer(ActionEvent event) {
        int test=0;
          LocalDate date1 = dateModif.getValue();
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Alert");
        alert.setHeaderText("Champ obligatoire");
// LocalDate date1 = date.getValue();
           if (CBidModif.getValue()==null){
               alert.setContentText("Saisir l'id !");
               alert.showAndWait();
               test=1;
           }
            if (TFtitreModif.getText().isEmpty()){
            
            alert.setContentText("Saisir le titre ! ");
            alert.showAndWait();
            test=1;
        }
        if (type()==""){
                
		alert.setContentText("Saisir le type ! ");
		alert.showAndWait();  
                test=1;
               
        }
        if (TAdescriptionModif.getText().isEmpty()){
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
        if (CBcategorieModif.getValue()==null){
            alert.setContentText("Saisir la categorie ! ");
           alert.showAndWait();  
           test=1;
        }
        if (test==0) {
            Date date = Date.valueOf(date1);
            Categorie c = new Categorie(CBcategorieModif.getValue(),"");
            Offre o = new Offre(TFtitreModif.getText(),type(),TAdescriptionModif.getText(),date,c); 
            offreService os = new offreService(); 
            os.modifierOffre(o, CBidModif.getValue());
        }
    }

    @FXML
    private void supprimer(ActionEvent event) {
        offreService os= new offreService(); 
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Alert");
        alert.setHeaderText("Champ obligatoire !");
        if (CBidSupp.getValue()==null){
            alert.setContentText("Saisir l'id");
            alert.showAndWait();
        }
        else {
        os.supprimerOffre(CBidSupp.getValue());
        
        }
    }

    @FXML
    private void afficher(ActionEvent event) {
        Offre o = new Offre(); 
        int userid=1; 
        List<Offre> listoffre = os.afficherOffre();
        ObservableList<Offre> liste = FXCollections.observableList(listoffre);
        listviewOffre.setItems(liste);
        listviewOffre.setOnMouseClicked(new EventHandler<MouseEvent>() {
// metier 
    public void handle(MouseEvent event) {
        Offre offreSelected = listviewOffre.getSelectionModel().getSelectedItem();
         if (offreSelected!= null) {
            PauseTransition pause = new PauseTransition(Duration.seconds(5));
            pause.setOnFinished(new EventHandler<ActionEvent>() {
                
                public void handle(ActionEvent event) {
                    if (listviewOffre.getSelectionModel().getSelectedItem() == offreSelected) {
                        //listView.getSelectionModel().clearSelection();
                        if (!click.checkClick(offreSelected.getId(), userid)){
                            click.ajouterClick(offreSelected.getId(), userid);
                        }
                        System.out.println(offreSelected);
                        //System.out.println();
                    }
                }
            });
            pause.play();
            
    }
    }
    });
}
                

    

    @FXML
    private void ajouterCategorie(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Alert");
        alert.setHeaderText("Champ obligatoire");
        if (TFnomCategorie.getText().isEmpty()){
            alert.setContentText("Saisir le nom de categorie ! ");
            alert.showAndWait();
            
        }
        if (TAdescriptionCategorie.getText().isEmpty()){
            alert.setContentText("Saisir la description de categorie ! ");
            alert.showAndWait();
        }
        else {
            Categorie c = new Categorie(TFnomCategorie.getText(),TAdescriptionCategorie.getText()); 
            
            cs.ajouterCategorie(c);
        
    }
    }

    @FXML
    private void modiferCategorie(ActionEvent event) {
         Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Alert");
        alert.setHeaderText("Champ obligatoire");
        if (CBidModifCategorie.getValue()==null){
            alert.setContentText("Saisir le nom de categorie ! ");
            alert.showAndWait();
            
        }
        if (TAdescriptionModifCategorie.getText().isEmpty()){
            alert.setContentText("Saisir la description de categorie ! ");
            alert.showAndWait();
        }
             else {
           // Categorie c = new Categorie(TFnomCategorie.getText(),TAdescriptionCategorie.getText()); 
            
            cs.modifierCategorie(CBidModifCategorie.getValue(),TAdescriptionModifCategorie.getText());
        
    }
        
    }

    @FXML
    private void supprimerCategorie(ActionEvent event) {
       
        cs.supprimerCategorie(CBidSuppCategorie.getValue());
        
    }

    @FXML
    private void afficherCategorie(ActionEvent event) {
        
        List<Categorie> listcategorie = cs.afficherCategorie();
        ObservableList<Categorie> listec = FXCollections.observableList(listcategorie);
        listviewCategorie.setItems(listec);
    }
    
}
