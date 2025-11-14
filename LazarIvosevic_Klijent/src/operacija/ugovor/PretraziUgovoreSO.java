/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.ugovor;

import domen.Ugovor;
import domen.Osoba;
import domen.StavkaUgovora;
import domen.PoslovniProstor;
import domen.Zaposleni;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import operacija.ApstraktnaGenerickaOperacija;

public class PretraziUgovoreSO extends ApstraktnaGenerickaOperacija {

    List<Ugovor> lista = new ArrayList<>();
    String uslovUgovor = " JOIN zaposleni ON zaposleni.idZaposleni=ugovor.zaposleni JOIN osoba ON osoba.idOsoba=ugovor.osoba JOIN grad ON osoba.grad=grad.idGrad";
    List<StavkaUgovora> stavke = new ArrayList<>();
    String uslovStavka = " JOIN ugovor ON stavkaugovora.ugovor=ugovor.idUgovor JOIN poslovniprostor ON poslovniprostor.idPoslovniProstor=stavkaugovora.poslovniProstor" + uslovUgovor;

    @Override
    protected void preduslovi(Object objekat) throws Exception {
        Map<String, Object> mapa = (Map<String, Object>) objekat;
        Zaposleni zaposleni = (Zaposleni) mapa.get("zaposleni");
        Osoba osoba = (Osoba) mapa.get("osoba");
        Date datum = (Date) mapa.get("datum");
        PoslovniProstor poslovniProstor = (PoslovniProstor) mapa.get("poslovniProstor");

        String a = " WHERE 1=1 ";
        if (zaposleni != null) {
            a += " AND ugovor.zaposleni=" + zaposleni.getIdZaposleni();
        }
        if (osoba != null) {
            a += " AND ugovor.osoba=" + osoba.getIdOsoba();
        }
        if (datum != null) {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            String datumSQL = formatter.format(datum);
            a += " AND ugovor.vremeIzdavanja LIKE '" + datumSQL + "%'";
        }
        if (poslovniProstor != null) {

            a += " AND poslovniprostor.naziv LIKE '%" + poslovniProstor.getNaziv() + "%'";

        }
        uslovStavka += a;
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {

        List<StavkaUgovora> listaStavka = broker.getAll(new StavkaUgovora(), uslovStavka);
        for (StavkaUgovora stavka : listaStavka) {

            if (vecPostojiUListi(lista, stavka.getUgovor().getIdUgovor(),stavka) == false) {
                stavka.getUgovor().getStavke().add(stavka);
                lista.add(stavka.getUgovor());
            }

        }

    }

    public static boolean vecPostojiUListi(List<Ugovor> lista, int id,StavkaUgovora stavka) {
        for (Ugovor u : lista) {
            if (u.getIdUgovor()== id) {
                u.getStavke().add(stavka);
                return true;
            }
        }
        return false;
    }

    public List<Ugovor> getLista() {
        return lista;
    }

}
