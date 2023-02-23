/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Models.Troc;
import Services.TrocService;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.binding.Bindings;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

/**
 * FXML Controller class
 *
 * @author Youssef
 */
public class ajoutController implements Initializable {

    /**
     * Initializes the controller class.
     */
    
    
    @FXML
     private TextField produit1ref;
    @FXML
    private TextField produit2ref;
    @FXML
    private TextField nom1;
    @FXML
     private TextField nom2;
    @FXML
    private TextField numtel1;
    @FXML
    private TextField numtel2;
    @FXML
     private TextField shipping_adress1;
    @FXML
    private TextField shipping_adress2;
    @FXML
    private TextField description;
    @FXML
    private Button ajouter;
    @FXML
    private Button quitter;
    private boolean update;

    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
     void setUpdate(boolean b) {
        this.update = b;

    }
    @FXML
    private void ajouter(ActionEvent event) {
     
        
        
        int resProd1 = Integer.valueOf(produit1ref.getText());
        int resProd2 = Integer.valueOf(produit2ref.getText());
        String resNom1 = nom1.getText();
        String resNom2 = nom2.getText();
        int resNum1 = Integer.valueOf(numtel1.getText());
        int resNum2= Integer.valueOf(numtel2.getText());
        String resAdress1 = shipping_adress1.getText();
        String resAdress2 = shipping_adress2.getText();
        String resDesc = description.getText();
         TrocService pcd = new TrocService();
        //Walletservices wcd = new Walletservices();
        Troc t = new Troc(resProd1,resProd2,resNum1,resNum2,resNom1,resNom2,resAdress1,resAdress2,resDesc);
       
        if (resNom1.isEmpty() || resNom2.isEmpty() || resAdress1.isEmpty() || resAdress2.isEmpty() || resDesc.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setContentText("Please Fill All DATA");
            alert.showAndWait();

        } else {
                  
        pcd.addTroc(t);
        Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Confirmation");
		alert.setHeaderText(null);
		alert.setContentText("Votre demande est en cours traitement, en attendant la confirmation de l'autre troquer");
                alert.showAndWait();
        }


        
        
        
        

        
        
        
        
        
    }
    
    @FXML
    private void quitter(ActionEvent event) {
        System.exit(0);
    }
    
    
   // @FXML
  // private void checkinputnumber(KeyEvent event){
       // if(event.getCharacter().matches("[^\\e\t\r\\d+$]")){
       //    event.consume();
      // } 
   // }
    /*@FXML
     private void checkinputnumber(KeyEvent evt){
        String resProd1 = produit1ref.getText();
        int length = resProd1.length();
        char c = evt.getKeyChar();
        
        if(evt.getKeyChar()>='0' && evt.getKeyChar()<='9'){
            if(length<10){
                produit1ref.setEditable(true);
            }else {
                
                                produit1ref.setEditable(false);

               
            }
            
        }else{
            if(evt.getExtendedKeyCode()==KeyEvent.VK_BACK_SPACE || evt.getExtendedKeyCode()==KeyEvent.VK_DELETE ) {
                produit1ref.setEditable(true);
            }else{
                                produit1ref.setEditable(false);

            }
        }
        
        
        
     }
    
    */

    void setTextField(String reProd1, String reProd2, String Resnom1, String Resnom2, String resNumtel1, String resNumtel2, String Resshipping_adress1, String Resshipping_adress2, String Resdescription) {
        
        produit1ref.setText(reProd1);
        produit2ref.setText(reProd2);
        nom1.setText(Resnom1);
        nom2.setText(Resnom2);
        numtel1.setText(resNumtel1);
        numtel2.setText(resNumtel2);
        shipping_adress1.setText(Resshipping_adress1);
        shipping_adress2.setText(Resshipping_adress2);
        description.setText(Resdescription);




    }
}
