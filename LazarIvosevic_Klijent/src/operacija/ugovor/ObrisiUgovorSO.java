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
public class ObrisiUgovorSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object objekat) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        Ugovor brisanje = (Ugovor) objekat;
        broker.delete(brisanje);
    }
    
}
