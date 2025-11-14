/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.ugovor;

import domen.Ugovor;
import domen.StavkaUgovora;
import java.util.ArrayList;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lazza
 */
public class VratiUgovorSO extends ApstraktnaGenerickaOperacija{
    List<Ugovor> lista = new ArrayList<>();
    @Override
    protected void preduslovi(Object objekat) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        String upitUgovor = " JOIN zaposleni ON zaposleni.idZaposleni=ugovor.zaposleni JOIN osoba ON osoba.idOsoba=ugovor.osoba JOIN grad ON osoba.grad=grad.idGrad";
        lista = broker.getAll(new Ugovor(), upitUgovor);
        for (Ugovor ugovor : lista) {
            String upitStavka = " JOIN ugovor ON stavkaugovora.ugovor=ugovor.idUgovor JOIN poslovniprostor ON poslovniprostor.idPoslovniProstor=stavkaugovora.poslovniProstor"+upitUgovor+" WHERE stavkaugovora.ugovor="+ugovor.getIdUgovor();
            List<StavkaUgovora> stavke = broker.getAll(new StavkaUgovora(), upitStavka);
            ugovor.setStavke(stavke);
        }
    }

    public List<Ugovor> getLista() {
        return lista;
    }
    
    
}
