/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.poslovniprostor;

import domen.PoslovniProstor;
import java.util.ArrayList;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

public class VratiPoslovneProstoreSO extends ApstraktnaGenerickaOperacija{
    List<PoslovniProstor> poslovniProstori = new ArrayList<>();
    @Override
    protected void preduslovi(Object objekat) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        poslovniProstori = broker.getAll(new PoslovniProstor(), null);
    }

    public List<PoslovniProstor> getPoslovniProstori() {
        return poslovniProstori;
    }
    
}
