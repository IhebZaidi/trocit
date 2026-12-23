package Controller;

import Models.Troc;
import Services.TrocService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;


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
import javafx.scene.control.Pagination;
import javafx.stage.Stage;
import gui.MyListenerTroc;

public class TrocAdminController implements Initializable {
    @FXML
    private VBox chosenFruitCard;
/*
    @FXML
    private Label fruitNameLable;*/
     @FXML
    private Label nom1;
      @FXML
    private Label nom2;
       @FXML
    private Label adresse1;
      @FXML
    private Label adresse2;
       @FXML
    private Label num1;
      @FXML
    private Label num2;
      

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
    
    
    

    private List<Troc> fruits = new ArrayList<>();
    private Image image;
    private MyListenerTroc myListener;
    
    TrocService gs = new TrocService();
   
    @FXML
    private Button profile;
    @FXML
    private Label id_troc;
    
    

    private List<Troc> getData() {
        List<Troc> fruits = new ArrayList<>();
        
        fruits =gs.fetchTrocs();
        
        

        return fruits;
        
    }

    private void setChosenFruit(Troc fruit) {
        
        nom1.setText(fruit.getNom1());
        nom2.setText(fruit.getNom2());
        adresse1.setText(fruit.getShipping_adress1());
        adresse2.setText(fruit.getShipping_adress2());
        num1.setText(Integer.toString(fruit.getNumtel1()));
        num2.setText(Integer.toString(fruit.getNumtel2()));
                id_troc.setText(Integer.toString(fruit.getId_troc()));
                


        


      //image = new Image(getClass().getResourceAsStream(fruit.getImgSrc()));
        //fruitImg.setImage(image);
     
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        fruits.addAll(getData());
        if (fruits.size() > 0) {
            setChosenFruit(fruits.get(0));
            myListener = new MyListenerTroc() {
               

                @Override
                public void onClickListener(Troc t) {
                         setChosenFruit(t);
                }
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < fruits.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../GUI/ItemTroc.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                TrocItemController itemController = fxmlLoader.getController();
                itemController.setData(fruits.get(i),myListener);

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
    private void supprimer(ActionEvent event) {
        
        gs.RemoveTroc(Integer.valueOf(id_troc.getText()));
    }

    @FXML
    private void profile(ActionEvent event) throws IOException {
        
            Parent root7 = FXMLLoader.load(getClass().getResource("../gui/LivraisonAdminInterface.fxml"));
            Scene scene7 = new Scene(root7);
            Stage stage7;
            stage7 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage7.setScene(scene7);
            stage7.show(); 
        
    }

}
