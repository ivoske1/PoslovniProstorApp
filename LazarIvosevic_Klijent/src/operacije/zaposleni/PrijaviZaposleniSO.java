/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.zaposleni;

import domen.Zaposleni;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lazza
 */
public class PrijaviZaposleniSO extends ApstraktnaGenerickaOperacija{
    Zaposleni p;
    @Override
    protected void preduslovi(Object objekat) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        List<Zaposleni> lista = broker.getAll((Zaposleni) objekat, null);
        for (Zaposleni zaposleni : lista) {
            if (zaposleni.equals((Zaposleni) objekat)) {
                p = zaposleni;
                return;
            }
        }
        p = null;
    }

    public Zaposleni getZaposleni() {
        return p;
    }

    
    
}
