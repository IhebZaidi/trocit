/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;
import models.User;
import models.Wallet;
import java.util.List;
/**
 *
 * @author ncib
 */
public interface Userinterface {
    
     
    
    public void ajouteruser(User p);
    
    public List<User> afficheruser();
    
     public List<User> trie_user();
     
     public List<User> recherche_user(String nom);
     
     public User getbyid_user(int id);
    
    public void supprimeruser(int p) ;
    
    public void modifieruser(User p , int x) ;
    public int Login(String email,String password);
   public void sendsms(int x);
    
}
