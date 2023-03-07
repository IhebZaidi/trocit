/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import Models.Troc;
import Services.TrocService;
import gui.MyListner_offre;
import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Pagination;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import models.Categorie;
import models.Offre;
import models.User;
import models.Wallet;
import services.Userservices;
import services.categorieService;
import services.offreService;

/**
 * FXML Controller class
 *
 * @author Root
 */
public class ProfileOffreController implements Initializable {

    @FXML
    private VBox chosenFruitCard;
    @FXML
    private ScrollPane scroll;
    @FXML
    private GridPane grid;
    private Label nom2;
    private Label adresse1;
    private Label adresse2;
    private Label nom1;
    @FXML
    private Button supprimer;
    @FXML
    private Pagination pagination;

    /**
     * Initializes the controller class.
     */
    
      private List<Offre> offres = new ArrayList<>();
    private Image image;
    private MyListner_offre myListener;
       
      Userservices us= new Userservices();
      Categorie c = new Categorie();
      offreService os = new offreService(); 
      categorieService cs = new categorieService();
            //   int idoffre = controller.ClientitemController.of.getId();

          // User user= us.getbyid_user(os.afficherOffreIdUser(idoffre));
            Offre o = new Offre();
    @FXML
    private Label LabelDate;
    @FXML
    private Label LabelType;
    private Label LabelDescription;
    @FXML
    private Label LabelCategorie;
    @FXML
    private RadioButton RBbien;
    @FXML
    private ToggleGroup RBtype;
    @FXML
    private RadioButton RBservice;
    @FXML
    private TextArea TAdescription;
    @FXML
    private ChoiceBox<String> CBCategorie;
    @FXML
    private DatePicker Datee;
    @FXML
    private Button modifier;
    @FXML 
    private TextField TFtitre;
    @FXML
    private Label LabelId;
   
       private List<Offre> getData() {
            System.out.println("a");
       List<Offre> offres = new ArrayList<>();
        
        offres = os.afficherOffreByIdUser(WelcomeController.v.getId());
        
        
      
        return offres;  
       
    }
        
         private void setOffre(Offre offre) {
           TFtitre.setText(offre.getTitre());
           LabelType.setText(offre.getType());
           TAdescription.setText(offre.getDescription());
           LabelDate.setText(offre.getDate().toString());
           LabelCategorie.setText(offre.getCategorie().getNom());
           LabelId.setText(Integer.toString(offre.getId()));
           
         /*    nom1.setText(fruit.getTitre());
        nom2.setText(fruit.getType());
        adresse1.setText(fruit.getDescription());
        adresse2.setText(fruit.getDate().toString());*/
       // num1.setText(Integer.toString(fruit.getNumtel1()));
       // num2.setText(Integer.toString(fruit.getNumtel2()));
              //  id_troc.setText(Integer.toString(fruit.getId_troc()));


        


      //image = new Image(getClass().getResourceAsStream(fruit.getImgSrc()));
        //fruitImg.setImage(image);
     
    }


    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
            List<String> listecategorie =cs.affichercategorieId() ; 
       CBCategorie.getItems().addAll(listecategorie); 
       
        offres.addAll(getData());
        if (offres.size() > 0) {
            setOffre(offres.get(0));
            myListener = new MyListner_offre() {
               

                @Override
                public void onClickListener(Offre o) {
                         setOffre(o);
                }
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < offres.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../gui/Offreitem.fxml"));
                
                System.out.println("aaa");
                AnchorPane anchorPane = fxmlLoader.load();
                System.out.println("aaa2");
                controller.OffreitemController itemController = fxmlLoader.getController();
                System.out.println("aaa5");
                itemController.setData(offres.get(i),myListener);
                System.out.println("aaa3");
                if (column == 3) {
                    column = 0;
                    row++;
                }

                grid.add(anchorPane, column++, row); //(child,column,row)
                //set grid width
                grid.setMinWidth(Region.USE_COMPUTED_SIZE);
                grid.setPrefWidth(Region.USE_COMPUTED_SIZE);
                grid.setMaxWidth(Region.USE_PREF_SIZE);

                //set grid height
                grid.setMinHeight(Region.USE_COMPUTED_SIZE);
                grid.setPrefHeight(Region.USE_COMPUTED_SIZE);
                grid.setMaxHeight(Region.USE_PREF_SIZE);

                GridPane.setMargin(anchorPane, new Insets(10));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        // TODO
    }    

    private void profile(ActionEvent event) throws IOException {
        Parent root7 = FXMLLoader.load(getClass().getResource("../gui/profile.fxml"));
            Scene scene7 = new Scene(root7);
            Stage stage7;
            stage7 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage7.setScene(scene7);
            stage7.show(); 
        
    }

    @FXML
    private void supprimer(ActionEvent event) {
           	Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Suppression");
		alert.setHeaderText(null);
		alert.setContentText("Offre supprimé avec succés!");
                os.supprimerOffre(Integer.valueOf(LabelId.getText()));
                alert.showAndWait();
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
    @FXML
    private void modifier(ActionEvent event) {
        int test=0;
          LocalDate date1 = Datee.getValue();
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Alert");
        alert.setHeaderText("Champ obligatoire");
// LocalDate date1 = date.getValue();
           if (TFtitre.getText().isEmpty()){
               alert.setContentText("Saisir le titre !");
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
        if (CBCategorie.getValue()==null){
            alert.setContentText("Saisir la categorie ! ");
           alert.showAndWait();  
           test=1;
        }
        if (test==0) {
            Alert alert2 = new Alert(AlertType.INFORMATION);
		alert2.setTitle("Modification");
		alert2.setHeaderText(null);
		alert2.setContentText("Offre modifié avec succés!");
            Wallet w = new Wallet(WelcomeController.v.getWallet().getId_wallet(),WelcomeController.v.getWallet().getNb_jeton(),WelcomeController.v.getWallet().getNb_transaction(),WelcomeController.v.getWallet().getDate_transaction());
            User u = new User(WelcomeController.v.getId(),"","",0,"","","","","",w);
            Date date = Date.valueOf(date1);
            Categorie c = new Categorie(CBCategorie.getValue(),"");
            Offre o = new Offre(TFtitre.getText(),type(),TAdescription.getText(),date,c,u); 
            offreService os = new offreService(); 
            os.modifierOffre(o,  Integer.parseInt(LabelId.getText()));
            alert2.showAndWait();
            
        }
 
}
    
    
}
