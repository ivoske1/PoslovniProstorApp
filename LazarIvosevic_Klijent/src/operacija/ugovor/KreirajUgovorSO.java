/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.ugovor;

import domen.Ugovor;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lazza
 */
public class KreirajUgovorSO extends ApstraktnaGenerickaOperacija{
    int id=-1;
    @Override
    protected void preduslovi(Object objekat) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        if(objekat instanceof Ugovor){
            id = broker.add((Ugovor)objekat);
        }
        
    }

    public int getId() {
        return id;
    }
    
}
