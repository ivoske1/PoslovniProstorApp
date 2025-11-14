/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.zaposleni;

import domen.Zaposleni;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

public class VratiZaposleniSO extends ApstraktnaGenerickaOperacija{
    List<Zaposleni> zaposleni;
    @Override
    protected void preduslovi(Object objekat) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        zaposleni = broker.getAll(new Zaposleni(), null);
    }

    public List<Zaposleni> getZaposleni() {
        return zaposleni;
    }
    
}
