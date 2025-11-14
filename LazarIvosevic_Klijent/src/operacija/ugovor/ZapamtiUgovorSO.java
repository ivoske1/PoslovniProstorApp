/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.ugovor;

import domen.Ugovor;
import domen.StavkaUgovora;
import java.util.List;
import java.util.Map;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lazza
 */
public class ZapamtiUgovorSO extends ApstraktnaGenerickaOperacija {
    Ugovor u;
    @Override
    protected void preduslovi(Object objekat) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        Map<String, Object> mapa = (Map<String, Object>) objekat;
         u = (Ugovor) mapa.get("ugovor");

        List<StavkaUgovora> stavke = (List<StavkaUgovora>) mapa.get("stavke");
        List<StavkaUgovora> zaBrisanje = (List<StavkaUgovora>) mapa.get("zaBrisanje");
        

        broker.edit(u);

        if (zaBrisanje != null) {
            for (StavkaUgovora s : zaBrisanje) {
                broker.delete(s);
            }
        }

        if (stavke != null && stavke.size()!=0) {
            for (StavkaUgovora s : stavke) {
                if (s.getRb()== -1) {
                    int id = broker.add(s);
                    s.setRb(id);
                } else {
                    broker.edit(s);
                }
            }
        }
        u.setStavke(stavke);
    }

    public Ugovor getU() {
        return u;
    }
    
}
