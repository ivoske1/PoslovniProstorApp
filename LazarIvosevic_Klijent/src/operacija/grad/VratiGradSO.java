/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.grad;

import domen.Grad;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lazza
 */
public class VratiGradSO extends ApstraktnaGenerickaOperacija{
    List<Grad> gradovi;
    @Override
    protected void preduslovi(Object objekat) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        gradovi = broker.getAll(new Grad(), null);
    }

    public List<Grad> getGradovi() {
        return gradovi;
    }

    
    
}
