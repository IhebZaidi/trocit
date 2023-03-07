/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Models.Livraison;
import Services.LivraisonService;
import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Pagination;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import gui.MyListenerLivraison;

/**
 * FXML Controller class
 *
 * @author Youssef
 */
public class LivraisonsController implements Initializable { @FXML
    private VBox chosenFruitCard;
/*
    @FXML
    private Label fruitNameLable;*/
    private Label nom1;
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
    
    public static int x ;
    
    

    private List<Livraison> fruits = new ArrayList<>();
    private Image image;
    private MyListenerLivraison myListener;
    LivraisonService gs = new LivraisonService();
    @FXML
    private Button profile;
    @FXML
    private Label date_livraison;
    @FXML
    private Label id_livreur;
    @FXML
    private Label date_demande;
    @FXML
    private Label etat;
    @FXML
    private Label id_troc;
    @FXML
    private Label id_livraison;
    @FXML
    private Button modifier;
    @FXML
    private Button refresh;
    @FXML
    private Button meteo;
    

    public List<Livraison> getData() {
        List<Livraison> fruits = new ArrayList<>();
        
        fruits =gs.fetchLivraisons();
        
        

        return fruits;
    }

    private void setChosenFruit(Livraison fruit) {
        id_troc.setText(Integer.toString(fruit.getId_troc()));
        id_livreur.setText(Integer.toString(fruit.getId_livreur()));
      date_demande.setText(fruit.getDate_demande().toString());
            date_livraison.setText(fruit.getDate_livraison().toString());
            id_livraison.setText(Integer.toString(fruit.getId_livraison()));




        etat.setText(fruit.getEtat());
        
      //image = new Image(getClass().getResourceAsStream(fruit.getImgSrc()));
        //fruitImg.setImage(image);
     
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        
fruits.addAll(getData());
        if (fruits.size() > 0) {
            setChosenFruit(fruits.get(0));
            myListener = new MyListenerLivraison() {
               

                @Override
                public void onClickListener(Livraison l) {
                         setChosenFruit(l);
                }
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < fruits.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../GUI/ItemLivraison.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                LivraisonItemController livraisonitemController = fxmlLoader.getController();
                livraisonitemController.setData(fruits.get(i),myListener);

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

    private void supprimer(ActionEvent event) {
        
        gs.RemoveLivraison(Integer.valueOf(id_livraison.getText()));
        fruits = getData();
        refreshGrid();
        
        
    }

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
    private void modifier(ActionEvent event) {
        
         FXMLLoader loader = new FXMLLoader ();
                            loader.setLocation(getClass().getResource("../GUI/modifLivraison.fxml"));
                            try {
                                loader.load();
                            } catch (IOException ex) {
                                Logger.getLogger(LivraisonsController.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            
                            ModifLivraisonController ModifLivraisonController = loader.getController();
                            ModifLivraisonController.setUpdate(true);
                            ModifLivraisonController.setTextField(id_troc.getText(),id_livreur.getText(),etat.getText(),date_demande.getText(),date_livraison.getText());
                            Parent parent = loader.getRoot();
                            Stage stage = new Stage();
                            stage.setScene(new Scene(parent));
                            stage.initStyle(StageStyle.UTILITY);
                            stage.show();
                            x = Integer.valueOf(id_livraison.getText());
                            

                           
    }
    
    
   public void refreshGrid() {
    // Effacer toutes les lignes actuelles de la grille
    grid.getChildren().clear();
    grid.getRowConstraints().clear();
    // Regénérer la grille avec les données mises à jour
    int column = 0;
    int row = 1;
    try {
        for (int i = 0; i < fruits.size(); i++) {
            FXMLLoader fxmlLoader = new FXMLLoader();
            fxmlLoader.setLocation(getClass().getResource("../GUI/ItemLivraison.fxml"));
            AnchorPane anchorPane = fxmlLoader.load();

            LivraisonItemController livraisonitemController = fxmlLoader.getController();
            livraisonitemController.setData(fruits.get(i),myListener);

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
    private void refresh(ActionEvent event) {
        
        fruits = getData();
        refreshGrid();


    }

    @FXML
    private void meteo(ActionEvent event) {
        
         FXMLLoader loader = new FXMLLoader ();
                            loader.setLocation(getClass().getResource("../utilities/Meteo.fxml"));
                            try {
                                loader.load();
                            } catch (IOException ex) {
                                Logger.getLogger(LivraisonsController.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            
                          
                            Parent parent = loader.getRoot();
                            Stage stage = new Stage();
                            stage.setScene(new Scene(parent));
                            stage.initStyle(StageStyle.UTILITY);
                            stage.show();
        
        
    }

           

}