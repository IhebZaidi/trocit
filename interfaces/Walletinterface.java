/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;
import models.Wallet;
import java.util.List;

/**
 *
 * @author ncib
 */
public interface Walletinterface {
    
    
    public void ajouterwallet(Wallet w);
    
    public List<Wallet> afficherWallet();
    
    public List<Wallet> trie_wallet();
     
    public Wallet getbyidwallet(int id);
    
    public void supprimerwallet(int x) ;
    
    public void modifierwallet(Wallet w ,int x) ;
    
    
}
