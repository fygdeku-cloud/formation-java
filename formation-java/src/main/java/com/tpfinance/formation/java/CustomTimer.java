/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tpfinance.formation.java;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;
import java.util.TimerTask;

/**
 *
 * @author fygdev
 */
public class CustomTimer extends TimerTask {
    private int t=10;
    private int s = 0;
    private double m = 0;
    private ArrayList<Integer> num = new ArrayList<>();
    int sm = 0;
    
    @Override
    public void run(){ 
        System.out.println("Prepare toi : " +t);
        if(t==5){
            System.out.println("ATTENTION RANDOM DES VALEURS ALEATOIRES");
            Random r = new Random();
            int number = r.nextInt(40);
            num.add(r.nextInt(40));
            num.add(r.nextInt(40));
            num.add(r.nextInt(40));
            num.add(r.nextInt(40));
            for(int i=0; i<num.size(); i++){
                s = s + num.get(i);
            }
            m = s / num.size();
            System.out.println("Les chiffres aleatoires sont : "+num);
            System.out.println("la moyenne aleatoire est donc : "+m);
        }
        if(t==4){
            System.out.println("ATTENTION BIENTOT LES VALEURS DU CASINO");
        }
        if(t==0){            
           //EXERCICE 2 DE GRAVEN
           
           Random r2 = new Random();
           ArrayList<Integer> list = new ArrayList<>();
           list.add(r2.nextInt(20));
           list.add(r2.nextInt(20));
           list.add(r2.nextInt(20));
           System.out.println("Les Valeurs choisi par le casino sont : " +list);
           
           Map<String, Integer> joueur = new HashMap<>();
           joueur.put("Fyg", 20);
           joueur.put("bk", 30);
           joueur.put("purentin", 40);
           joueur.put("wer", 45);
           joueur.put("bkp", 39);
           joueur.put("axis", 23);
           joueur.put("dev", 67);
           System.out.println(joueur);
           joueur.remove("wer");
           joueur.replace("axis", 00);
           System.out.println(joueur);
           joueur.put("wer", 98);
           if(joueur.containsKey("wer")){
              for(Entry<String, Integer> element : joueur.entrySet()){
                  sm = sm + element.getValue();
              } 
               System.out.println("Lasomme de la hashmap est : "+sm);
           }
           
           cancel();
        }
        t--;
    }
    
}
