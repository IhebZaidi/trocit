/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import gui.MyListener1;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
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
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import models.association;
import service.associationservice;

/**
 * FXML Controller class
 *
 * @author barranihamza
 */
public class AssociationADMINController implements Initializable {

    @FXML
    private VBox chosenFruitCard;
    @FXML
    private Label id;
    @FXML
    private ScrollPane scroll;
    @FXML
    private GridPane grid;
    private Label jeton;
    @FXML
    private Label nom;
    private Label role;
    @FXML
    private Button profile;
    
        public static int x;

    
    private List<association> fruits = new ArrayList<>();
    private MyListener1 myListener1;
    associationservice gs = new associationservice();
    @FXML
    private Label metier;
    @FXML
    private Label adresse;
    @FXML
    private Label responsable;
    @FXML
    private Button cagnottE;
    @FXML
    private Button supprimerE;
    @FXML
    private Button ajouterR;
    @FXML
    private Button ModfierExpertise;
    
    private List<association> getData() {
        List<association> fruits = new ArrayList<>();
        
        fruits =gs.affichAssociation();
        
        

        return fruits;
    }
    private void setChosenFruit(association fruit) {
        adresse.setText(fruit.getAdresse());
        metier.setText(fruit.getMetier());

       //jeton.setText(String.valueOf(fruit.getWallet().getNb_jeton()));
      //image = new Image(getClass().getResourceAsStream(fruit.getImgSrc()));
        //fruitImg.setImage(image);
        nom.setText(fruit.getNom());
        responsable.setText(fruit.getResponsable()); 
       id.setText(String.valueOf(fruit.getId()));
       x = Integer.valueOf(id.getText());
    }
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        fruits.addAll(getData());
        if (fruits.size() > 0) {
            setChosenFruit(fruits.get(0));
            myListener1 = new MyListener1() {
               

                @Override
                public void onClickListener(association u) {
                         setChosenFruit(u);
                }
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < fruits.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../views1/item.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                Controller1.ItemController itemController = fxmlLoader.getController();
                itemController.setData(fruits.get(i),myListener1);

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
    private void profile(ActionEvent event) throws IOException {
        
        Parent root7 = FXMLLoader.load(getClass().getResource("../gui/profile.fxml"));
            Scene scene7 = new Scene(root7);
            Stage stage7;
            stage7 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage7.setScene(scene7);
            stage7.show(); 
        
    }    

    @FXML
    private void ModfierExpertise(ActionEvent event) throws IOException {
           FXMLLoader loader = new FXMLLoader ();
          loader.setLocation(getClass().getResource("../gui/modifAssociation.fxml"));
        try {
            loader.load();
        } catch (IOException ex) {
            Logger.getLogger(DonADMINController.class.getName()).log(Level.SEVERE, null, ex);
        }
                            
                            controller.ModifAssociationController ModifController = loader.getController();
                            ModifController.setTextField(nom.getText(),metier.getText(),adresse.getText(),responsable.getText());
                            Parent parent = loader.getRoot();
                            Stage stage = new Stage();
                            stage.setScene(new Scene(parent));
                            stage.initStyle(StageStyle.UTILITY);
                            stage.show();
            
    }


    @FXML
    private void ajouterR(ActionEvent event) throws IOException {
        Parent root2 = FXMLLoader.load(getClass().getResource("../gui/ajoutasso.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
    }

    

    @FXML
    private void supprimerE(ActionEvent event) {
    associationservice gs = new associationservice();
       Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Supprimer Association");
		alert.setHeaderText(null);
		alert.setContentText("Association supprimé avec succès ! !");
		alert.showAndWait();
       gs.supprimeAssociation(AssociationADMINController.x);
    }

    private void ajoutDon(ActionEvent event) throws IOException {
        Parent root2 = FXMLLoader.load(getClass().getResource("../gui/ajoutDon.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
    }

    @FXML
    private void cagnottE(ActionEvent event) throws IOException {
        Parent root2 = FXMLLoader.load(getClass().getResource("../gui/admincagnotte.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
    }


    
}
