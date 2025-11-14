/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.zaposlenitermin;

import domen.ZaposleniTermin;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

public class VratiZaposleniTerminSO extends ApstraktnaGenerickaOperacija{
    List<ZaposleniTermin> lista;
    @Override
    protected void preduslovi(Object objekat) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        lista = broker.getAll(new ZaposleniTermin(), " JOIN zaposleni ON zaposlenitermin.zaposleni=zaposleni.idZaposleni JOIN termindezurstva ON zaposlenitermin.termindezurstva=termindezurstva.idTerminDezurstva");
    }

    public List<ZaposleniTermin> getLista() {
        return lista;
    }
    
}
