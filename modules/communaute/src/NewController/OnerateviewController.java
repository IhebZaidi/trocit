/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NewController;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import org.controlsfx.control.Rating;
import trocit2.MyListener;

/**
 * FXML Controller class
 *
 * @author Iheb
 */
public class OnerateviewController implements Initializable {

    @FXML
    private Label id_comm;
    @FXML
    private Label id_utlisateur;
    @FXML
    private Rating rates;
 private Models.Rating camp;
    private MyListener myListener;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void onclick(MouseEvent event) {
                 myListener.onClickListener(camp);

    }
    
    
    public void setData(Models.Rating camp, MyListener myListener) {
        this.camp = camp;
        
        this.myListener = myListener;
        id_utlisateur.setText(""+camp.getId_utilisateur());
        id_comm.setText(""+camp.getId_comm());
        rates.setRating(camp.getRate());
       
   
        
    }
}
