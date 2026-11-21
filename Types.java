/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tpfinance.formation.java;

/**
 *
 * @author fygdev
 */
public enum Types {
    EMPLOYE(20), GUICHETIER(30), CAISSIER(40), CONDUCTEUR(50);
    
    private int buy;
    
    Types(int buy){
        this.buy = buy;
    }
    
    public int getBuy(){
        return this.buy;
    }
    public void setBuy(int b){
        this.buy = b;
    }
}
