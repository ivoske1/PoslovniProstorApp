/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.osoba;

import domen.Osoba;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lazza
 */
public class VratiOsobeSO extends ApstraktnaGenerickaOperacija {

    List<Osoba> osobe;

    @Override
    protected void preduslovi(Object objekat) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        osobe = broker.getAll(new Osoba(), " JOIN grad on osoba.grad=grad.idGrad");
    }

    public List<Osoba> getOsobe() {
        return osobe;
    }

    

}
