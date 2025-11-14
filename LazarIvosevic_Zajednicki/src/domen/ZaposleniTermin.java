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

public class ZaposleniTermin implements ApstraktniDomenskiObjekat {

    private Zaposleni zaposleni;
    private TerminDezurstva terminDezurstva;
    private Date datumRada;
    private String smena;
    private String dan;

    public ZaposleniTermin() {
    }

    public ZaposleniTermin(Zaposleni zaposleni, TerminDezurstva terminDezurstva, Date datumRada, String smena, String dan) {
        this.zaposleni = zaposleni;
        this.terminDezurstva = terminDezurstva;
        this.datumRada = datumRada;
        this.smena = smena;
        this.dan = dan;
    }

    public Zaposleni getZaposleni() {
        return zaposleni;
    }

    public void setZaposleni(Zaposleni zaposleni) {
        this.zaposleni = zaposleni;
    }

    public TerminDezurstva getTerminDezurstva() {
        return terminDezurstva;
    }

    public void setTerminDezurstva(TerminDezurstva terminDezurstva) {
        this.terminDezurstva = terminDezurstva;
    }

    public Date getDatumRada() {
        return datumRada;
    }

    public void setDatumRada(Date datumRada) {
        this.datumRada = datumRada;
    }

    public String getSmena() {
        return smena;
    }

    public void setSmena(String smena) {
        this.smena = smena;
    }

    public String getDan() {
        return dan;
    }

    public void setDan(String dan) {
        this.dan = dan;
    }

    @Override
    public int hashCode() {
        return Objects.hash(datumRada);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ZaposleniTermin other = (ZaposleniTermin) obj;
        if (!Objects.equals(this.zaposleni, other.zaposleni)) {
            return false;
        }
        if (!Objects.equals(this.terminDezurstva, other.terminDezurstva)) {
            return false;
        }
        return Objects.equals(this.datumRada, other.datumRada);
    }

    @Override
    public String getNazivTabele() {
        return "zaposlenitermin";
    }

    @Override
    public String getKoloneZaUbacivanje() {
        return "zaposleni,terminDezurstva,datumRada,smena,dan";
    }

    @Override
    public String getVrednostiZaUbacivanje() {
        java.sql.Date datum1 = new java.sql.Date(this.datumRada.getTime());

        return zaposleni.getIdZaposleni() + "," + terminDezurstva.getIdTerminDezurstva() + ",'" + datum1 + "','" + smena + "','" + dan + "'";
    }

    @Override
    public String getPrimarniKljuc() {
        return "zaposlenitermin.zaposleni=" + zaposleni.getIdZaposleni()
                + " and zaposlenitermin.terminDezurstva=" + terminDezurstva.getIdTerminDezurstva();
    }

    @Override
    public String getVrednostZaIzmenu() {
        java.sql.Date datum1 = new java.sql.Date(this.datumRada.getTime());
        return "datumRada='" + datum1 + "', smena='" + smena + "', dan='" + dan + "'";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> getListu(ResultSet rs) {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        try {
            while (rs.next()) {
                int id = rs.getInt("zaposleni.idZaposleni");
                String ime = rs.getString("zaposleni.ime");
                String prezime = rs.getString("zaposleni.prezime");
                String korisnickoIme = rs.getString("zaposleni.korisnickoIme");
                String sifra = rs.getString("zaposleni.sifra");

                Zaposleni zaposleni = new Zaposleni(id, ime, prezime, korisnickoIme, sifra);

                int idTerminDezurstva = rs.getInt("termindezurstva.idTerminDezurstva");

                java.sql.Time uSql1 = rs.getTime("termindezurstva.vremePocetka");
                java.sql.Time uSql2 = rs.getTime("termindezurstva.vremeZavrsetka");

                LocalTime vremePocetka = uSql1.toLocalTime();
                LocalTime vremeZavrsetka = uSql2.toLocalTime();

                TerminDezurstva termin = new TerminDezurstva(idTerminDezurstva, vremePocetka, vremeZavrsetka);

                java.sql.Date uSql1DatumRAda = rs.getDate("zaposlenitermin.datumRada");
                Date datumRada = new Date(uSql1DatumRAda.getTime());
                String smena = rs.getString("zaposlenitermin.smena");
                String dan = rs.getString("zaposlenitermin.dan");

                ZaposleniTermin ztd = new ZaposleniTermin(zaposleni, termin, datumRada,smena,dan);
                lista.add(ztd);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ZaposleniTermin.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    @Override
    public ApstraktniDomenskiObjekat getObjekatIzRS(ResultSet rs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
