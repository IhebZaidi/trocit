/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NewController;

import Models.Communaute;
import java.net.URL;
import java.util.ResourceBundle;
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
public class onecommunauteviewController implements Initializable {

    @FXML
    private Label Nom;
    @FXML
    private Label Description;
    @FXML
    private Label Date;
    @FXML
    private Label Type;
    @FXML
    private Label Location;
 private Communaute camp;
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
     public void setData(Communaute camp, MyListener myListener) {
        this.camp = camp;
        this.myListener = myListener;
        Nom.setText(camp.getNom());
        Description.setText(camp.getDescription());
        Date.setText(""+camp.getDate());
        Type.setText(""+camp.getType());
        Location.setText(""+camp.getLocation());
        
    }
    
}
