/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NewController;

import Models.Club;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import trocit2.MyListener;

/**
 * FXML Controller class
 *
 * @author Iheb
 */
public class OneclubviewuserController implements Initializable {

    @FXML
    private Label Club_name;
    @FXML
    private Label Manager_name;
    @FXML
    private Label Capacity;
    @FXML
    private Label Location;

private Club camp;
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
    
    
    
        public void setData(Club camp, MyListener myListener) {
        this.camp = camp;
        this.camp.setId(camp.getId());
        this.myListener = myListener;
        Club_name.setText(camp.getClub_name());
        Manager_name.setText(camp.getManager_name());
        Capacity.setText(""+camp.getCapacity());
        Location.setText(""+camp.getLocation());
        
    }

    @FXML
    private void RejoindreClub(ActionEvent event) {
        
    }
    
}
