/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NewController;

import Services.ClubServices;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author Iheb
 */
public class AfficherRecommandationController implements Initializable {

    @FXML
    private AnchorPane anchorme;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        
      
        // TODO
    }    

    @FXML
    private void affichageRecomm(MouseEvent event) {
          ClubServices  pss = new ClubServices ();
        pss.Calcul_Comunaute();
        
    }
    
    
    
    
    
}
