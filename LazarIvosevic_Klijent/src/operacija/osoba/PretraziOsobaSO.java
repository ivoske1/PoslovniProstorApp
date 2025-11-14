/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.osoba;

import domen.Osoba;
import java.util.List;
import java.util.Map;
import operacija.ApstraktnaGenerickaOperacija;

public class PretraziOsobaSO extends ApstraktnaGenerickaOperacija{
    List<Osoba> lista;
    String uslov;

    @Override
    protected void preduslovi(Object objekat) throws Exception {
        Map<String, Object> mapa = (Map<String, Object>) objekat;
        String ime = (String) mapa.get("ime");
        String prezime = (String) mapa.get("prezime");
        String mesto = (String) mapa.get("mesto");
        String a = " JOIN grad ON osoba.grad=grad.idGrad WHERE 1=1 ";
        if (ime != null && !ime.isEmpty()) {
            a += " AND ime LIKE '%" + ime + "%'";
        }
        if (prezime != null && !prezime.isEmpty()) {
            a += " AND prezime LIKE '%" + prezime + "%'";
        }
        if (mesto != null) {
             a += " AND grad.naziv LIKE '%" + mesto + "%'";
        }
        uslov = a;
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        lista = broker.getAll(new Osoba(), uslov);
    }

    public List<Osoba> getLista() {
        return lista;
    }
    
}
