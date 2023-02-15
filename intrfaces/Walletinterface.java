/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package intrfaces;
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
     
    public List<Wallet> getbyid_wallet(int id);
    
    public void supprimerwallet(int x) ;
    
    public void modifierwallet(Wallet w ,int x) ;
    
    
}
