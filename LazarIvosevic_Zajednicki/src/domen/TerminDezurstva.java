/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TerminDezurstva implements ApstraktniDomenskiObjekat {

    private int idTerminDezurstva;
    private LocalTime vremePocetka;
    private LocalTime vremeZavrsetka;

    public TerminDezurstva() {
    }

    public TerminDezurstva(int idTerminDezurstva, LocalTime vremePocetka, LocalTime vremeZavrsetka) {
        this.idTerminDezurstva = idTerminDezurstva;
        this.vremePocetka = vremePocetka;
        this.vremeZavrsetka = vremeZavrsetka;
    }

    public int getIdTerminDezurstva() {
        return idTerminDezurstva;
    }

    public void setIdTerminDezurstva(int idTerminDezurstva) {
        this.idTerminDezurstva = idTerminDezurstva;
    }

    public LocalTime getVremePocetka() {
        return vremePocetka;
    }

    public void setVremePocetka(LocalTime vremePocetka) {
        this.vremePocetka = vremePocetka;
    }

    public LocalTime getVremeZavrsetka() {
        return vremeZavrsetka;
    }

    public void setVremeZavrsetka(LocalTime vremeZavrsetka) {
        this.vremeZavrsetka = vremeZavrsetka;
    }

    @Override
    public String toString() {
        return vremePocetka.toString() + " - " + vremeZavrsetka.toString();
    }

    @Override
    public int hashCode() {
        return Objects.hash(idTerminDezurstva);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TerminDezurstva)) {
            return false;
        }
        TerminDezurstva other = (TerminDezurstva) obj;
        return this.idTerminDezurstva == other.idTerminDezurstva;
    }

    @Override
    public String getNazivTabele() {
        return "termindezurstva";
    }

    @Override
    public String getKoloneZaUbacivanje() {
        return "vremePocetka, vremeZavrsetka";
    }

    @Override
    public String getVrednostiZaUbacivanje() {
        java.sql.Time vremePocetka = java.sql.Time.valueOf(this.vremePocetka);
        java.sql.Time vremeZavrsetka = java.sql.Time.valueOf(this.vremeZavrsetka);

        return "'" + vremePocetka + "','" + vremeZavrsetka + "'";

    }

    @Override
    public String getPrimarniKljuc() {
        return "termindezurstva.idTerminDezurstva=" + idTerminDezurstva;
    }

    @Override
    public String getVrednostZaIzmenu() {
        java.sql.Time vremePocetka = java.sql.Time.valueOf(this.vremePocetka);
        java.sql.Time vremeZavrsetka = java.sql.Time.valueOf(this.vremeZavrsetka);
        return "termindezurstva.vremePocetka='" + vremePocetka + "', termindezurstva.vremeZavrsetka='" + vremeZavrsetka + "'";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> getListu(ResultSet rs) {
        List<ApstraktniDomenskiObjekat> listaTerminaDezurstava = new ArrayList<>();
        try {
            while (rs.next()) {
                int id = rs.getInt("termindezurstva.idTerminDezurstva");

                java.sql.Time uSql1 = rs.getTime("termindezurstva.vremePocetka");
                java.sql.Time uSql2 = rs.getTime("termindezurstva.vremeZavrsetka");

                LocalTime vremePocetka = uSql1.toLocalTime();
                LocalTime vremeZavrsetka = uSql2.toLocalTime();

                TerminDezurstva s = new TerminDezurstva(id, vremePocetka, vremeZavrsetka);
                listaTerminaDezurstava.add(s);
            }
        } catch (SQLException ex) {
            Logger.getLogger(TerminDezurstva.class.getName()).log(Level.SEVERE, null, ex);
        }
        return listaTerminaDezurstava;
    }

    @Override
    public ApstraktniDomenskiObjekat getObjekatIzRS(ResultSet rs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
