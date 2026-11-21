/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.tpfinance.formation.java;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Timer;
import java.util.TimerTask;

/**
 *
 * @author fygdev
 */
public class FormationJava {

    public static void main(String[] args) {
//        for(Types t : Types.values()){
//            if(!t.equals(t.CONDUCTEUR)){
//                System.out.println("Il s'agit d'un "+t+ " et il a comme salaire "+t.getBuy()+ " Dollars");
//            }
//        }
//        System.out.println("Hello World!");
//          ArrayList<Integer> list = new ArrayList();
//          list.add(23);
//          list.add(12);
//          list.add(23);
//          System.out.println(list.get(2));
//          System.out.println(list);
//          list.remove(1);
//          System.out.println(list);
//          System.out.println("com.tpfinance.formation.java.FormationJava.main()");
//          
//          int s=0;
//          double m=0;
//          Map<String, Integer> metier= new HashMap<>();
//          
//          metier.put("manigoldo", 24);
//          metier.put("kratos", 40);
//          metier.put("fyg", 39);
//          metier.put("graven", 50);
//          metier.remove("graven");
//          System.out.println(metier.toString());
//          for(Entry<String, Integer> element : metier.entrySet()){
//              s = s + element.getValue();
//              System.out.println("la Valeur est "+element.getValue()+ " et sa clef est " +element.getKey());
//          }
//          m = s / metier.size();
//          System.out.println("la somme est "+s+ " et la moyenne est "+m);
//          metier.clear();
            
            Timer sec = new Timer();
            sec.schedule(new CustomTimer(), 1000, 1000);
          
          
    }
}
