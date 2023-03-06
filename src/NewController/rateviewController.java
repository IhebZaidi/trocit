/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NewController;

import Models.Club;
import Models.Communaute;
import Services.RatingService;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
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
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.controlsfx.control.Rating;
import trocit2.MyListener;

/**
 * FXML Controller class
 *
 * @author Iheb
 */
public class rateviewController implements Initializable {

    @FXML
    private VBox chosenFruitCard;
    @FXML
    private ImageView fruitImg;
    @FXML
    private Label avis;
    @FXML
    private Rating rate;
    @FXML
    private HBox hboxtransport;
    @FXML
    private ScrollPane scroll;
    @FXML
    private GridPane grid;
    @FXML
    private AnchorPane anchorforedit;
    Models.Rating currentcamp;
     private Parent fxml;
      private List<Models.Rating> campings = new ArrayList<>();
    private Image image;
    private MyListener myListener;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO  hboxcamping.setVisible(false);
        anchorforedit.setVisible(false);
       
        
        try {
            // TODO
            afficher();
        } catch (SQLException ex) {
        }
    }







 public void afficher() throws SQLException
    {
               campings.addAll(getData());
        if (campings.size() > 0) {
            setChosenCamping(campings.get(0));
            myListener = new MyListener() {
           

            

                @Override
                public void onClickListener(Communaute communaute) {
                 
                }

                @Override
                public void onClickListener(Club club) {
                    throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
                }

                @Override
                public void onClickListener(Models.Rating rate) {
                    setChosenCamping(rate);
                }
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < campings.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../NewGui/onerateview.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                OnerateviewController OnerateviewController = fxmlLoader.getController();
                OnerateviewController.setData(campings.get(i),myListener);

                if (column == 2) {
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
    private void supprimerrate(ActionEvent event) throws IOException {
        
              RatingService s = new RatingService();
        s.supprimerCommunaute(currentcamp.getId());
        Alert a = new Alert(Alert.AlertType.INFORMATION, "your rate has been deleted");
                a.show();
                           FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/ratingview.fxml"));
                           Parent root =load.load();
                           rateviewController c2=  load.getController();
                           Scene ss= new Scene(root);
                           Stage se= new Stage();
                           se=(Stage)((Node)event.getSource()).getScene().getWindow();
                           se.setScene(ss);
                           se.show();
    }

    @FXML
    private void gotocamping(MouseEvent event) throws IOException {
        
          FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/communauteview.fxml"));
                           Parent root =load.load();
                           communauteviewController c2=  load.getController();
                           Scene ss= new Scene(root);
                           Stage se= new Stage();
                           se=(Stage)((Node)event.getSource()).getScene().getWindow();
                           se.setScene(ss);
                           se.show();
    }
    
    
    
    
    
    
    
    
    private List<Models.Rating> getData() throws SQLException {
      
            List<Models.Rating> campings = new ArrayList<>();
        RatingService s = new RatingService();
        Models.Rating camp1;

        for (int i = 0; i < s.afficherRating().size(); i++) {
            Models.Rating get = s.afficherRating().get(i);
            
            
            camp1 = new Models.Rating();
            camp1.setId(get.getId());
            camp1.setAvis(get.getAvis());
            camp1.setRate(get.getRate());
            camp1.setId_comm(get.getId_comm());
            camp1.setId_utilisateur(get.getId_utilisateur());
          
         
           
            
         
            campings.add(camp1);
        }
    

      
        return campings;
    }
    
    
     private void setChosenCamping(Models.Rating camp) {
        currentcamp=camp;
        avis.setText(camp.getAvis());
        rate.setRating( camp.getRate());
       
        chosenFruitCard.setStyle("-fx-background-color: #6DD100;\n" +
                "    -fx-background-radius: 30;");
    }
}
