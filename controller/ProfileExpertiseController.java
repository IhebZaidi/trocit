/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;


import gui.MyListenerExpertise;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import models.Expertise;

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
import javafx.stage.Stage;
import services.ExpertiseService;



import java.time.LocalDate;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import services.RapportService;

public class ProfileExpertiseController implements Initializable {
    @FXML
    private VBox chosenFruitCard;
/*
    @FXML
    private Label fruitNameLable;*/
     @FXML
    private Label role;
      @FXML
    private Label jeton;
     
      
       @FXML
    private Label nom;
      
/*
    @FXML
    private Label fruitPriceLabel;*/
/*
    @FXML
    private ImageView fruitImg;
*/
    @FXML
    private ScrollPane scroll;

    @FXML
    private GridPane grid;
     
    public static int x;

    private List<Expertise> fruits = new ArrayList<>();
    private Image image;
    private MyListenerExpertise myListenerExpertise;
    ExpertiseService gs = new ExpertiseService();
    
    @FXML
    private Button supprimerE;
   
    @FXML
    private Button ModfierExpertise;
    @FXML
    private Label ref_produit;
    @FXML
    private Label IDEXPP;

    private List<Expertise> getData() {
        List<Expertise> fruits = new ArrayList<>();
        
        fruits =gs.afficherexpertise1();
        
        

        return fruits;
    }

    private void setChosenFruit(Expertise fruit) {
         LocalDate localDate = LocalDate.now();
        jeton.setText(fruit.getdescription());
       //jeton.setText(String.valueOf(fruit.getWallet().getNb_jeton()));
      //image = new Image(getClass().getResourceAsStream(fruit.getImgSrc()));
        //fruitImg.setImage(image);
        nom.setText(fruit.gettitre());
        role.setText(localDate.toString()); 
       IDEXPP.setText(String.valueOf(fruit.getId_expertise()));
       x = Integer.valueOf(IDEXPP.getText());
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        fruits.addAll(getData());
        if (fruits.size() > 0) {
            setChosenFruit(fruits.get(0));
            myListenerExpertise = new MyListenerExpertise() {
               
                @Override
                public void onClickListener10(Expertise u) {
                    setChosenFruit(u);
                }
                
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < fruits.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../gui/itemExpertise.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                Controller.ItemExpertiseController itemController = fxmlLoader.getController();
                itemController.setData(fruits.get(i),myListenerExpertise);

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
    }

    @FXML
    private void supprimerE(ActionEvent event) {
         ExpertiseService es = new ExpertiseService();
       Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setTitle("Supprimer Expertise");
		alert.setHeaderText(null);
		alert.setContentText("Expertise supprimé avec succès ! !");
		alert.showAndWait();
              es.supprimerexpertise(ProfileExpertiseController.x);
        
           
    }

    @FXML
    private void ModfierExpertise(ActionEvent event) throws IOException {
         Parent root7 = FXMLLoader.load(getClass().getResource("../gui/ModifierExpertise.fxml"));
            Scene scene7 = new Scene(root7);
            Stage stage7;
            stage7 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage7.setScene(scene7);
            stage7.show(); 
           
        
    }


    
        
    

    

    @FXML
    private void verfierbadge(ActionEvent event) {
        
         Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setTitle("Verification");
		alert.setHeaderText(null);
		alert.setContentText("Vous étes verifié! !");
	  Alert alert2 = new Alert(Alert.AlertType.INFORMATION);
		alert2.setTitle("Verification");
		alert2.setHeaderText(null);
		alert2.setContentText("vous n'etes pas verifié!");	
        RapportService b = new RapportService(); 
       int v=b.verification(ProfileExpertiseController.x);
        if (v>=3){
          alert.showAndWait();
        }
        else {
          alert2.showAndWait();  
        }
        System.out.println("v : "+v);
        
        
    }
        
        
    
    
}
