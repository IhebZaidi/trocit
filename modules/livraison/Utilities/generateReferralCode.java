/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Utilities;

import java.util.Random;

/**
 *
 * @author Youssef
 */
public class generateReferralCode {
   public static String genererCodeParrainage() {
    String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    StringBuilder code = new StringBuilder();
    Random rnd = new Random();
    for (int i = 0; i < 8; i++) {
        code.append(caracteres.charAt(rnd.nextInt(caracteres.length())));
    }
           System.out.println("Le code de parainnage est :" + code);

    return code.toString();
}

}
