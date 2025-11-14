/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Ugovor implements ApstraktniDomenskiObjekat {

    private int idUgovor;
    private Date vremeIzdavanja;
    private double ukupnaCena;
    private Zaposleni zaposleni;
    private Osoba osoba;
    private List<StavkaUgovora> stavke;

    public Ugovor() {
        this.stavke = new ArrayList<>();
    }

    public Ugovor(int idUgovor, Date vremeIzdavanja, double ukupnaCena, Zaposleni zaposleni, Osoba osoba) {
        this.idUgovor = idUgovor;
        this.vremeIzdavanja = vremeIzdavanja;
        this.ukupnaCena = ukupnaCena;
        this.zaposleni = zaposleni;
        this.osoba = osoba;
    }

    public int getIdUgovor() {
        return idUgovor;
    }

    public void setIdUgovor(int idUgovor) {
        this.idUgovor = idUgovor;
    }

    public Date getVremeIzdavanja() {
        return vremeIzdavanja;
    }

    public void setVremeIzdavanja(Date vremeIzdavanja) {
        this.vremeIzdavanja = vremeIzdavanja;
    }

    public double getUkupnaCena() {
        return ukupnaCena;
    }

    public void setUkupnaCena(double ukupnaCena) {
        this.ukupnaCena = ukupnaCena;
    }

    public Zaposleni getZaposleni() {
        return zaposleni;
    }

    public void setZaposleni(Zaposleni zaposleni) {
        this.zaposleni = zaposleni;
    }

    public Osoba getOsoba() {
        return osoba;
    }

    public void setOsoba(Osoba osoba) {
        this.osoba = osoba;
    }

    public List<StavkaUgovora> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaUgovora> stavke) {
        this.stavke = stavke;
    }

    

    
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 67 * hash + this.idUgovor;
        hash = 67 * hash + Objects.hashCode(this.zaposleni);
        hash = 67 * hash + Objects.hashCode(this.osoba);
        return hash;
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
        final Ugovor other = (Ugovor) obj;
        return this.idUgovor == other.idUgovor;
    }

    @Override
    public String toString() {
        return "Ugovor{" + "idUgovor=" + idUgovor + ", vremeIzdavanja=" + vremeIzdavanja + ", ukupnaCena=" + ukupnaCena + ", zaposleni=" + zaposleni + ", osoba=" + osoba + ", stavke=" + stavke + '}';
    }

    

    
    

    @Override
    public String getNazivTabele() {
        return "ugovor";
    }

    @Override
    public String getKoloneZaUbacivanje() {
        return "vremeIzdavanja,ukupnaCena,zaposleni,osoba";
    }

    @Override
    public String getVrednostiZaUbacivanje() {
        java.sql.Date datum1 = new java.sql.Date(this.vremeIzdavanja.getTime());

        return "'" + datum1 + "'," + ukupnaCena + "," + zaposleni.getIdZaposleni() + "," + osoba.getIdOsoba();
    }

    @Override
    public String getPrimarniKljuc() {
        return "ugovor.idUgovor=" + idUgovor;
    }

    @Override
    public String getVrednostZaIzmenu() {
        SimpleDateFormat sqlFormat = new SimpleDateFormat("dd.MM.yyyy.");
        java.sql.Date datum1 = new java.sql.Date(this.vremeIzdavanja.getTime());
        return "vremeIzdavanja='" + datum1 + "', ukupnaCena=" + ukupnaCena + ", zaposleni=" + zaposleni.getIdZaposleni() + ", osoba=" + osoba.getIdOsoba();
    }

    @Override
    public List<ApstraktniDomenskiObjekat> getListu(ResultSet rs) {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        try {
            while (rs.next()) {
                int idUgovor = rs.getInt("ugovor.idUgovor");
                java.sql.Date uSql1 = rs.getDate("ugovor.vremeIzdavanja");
                Date vremeIzdavanja = new Date(uSql1.getTime());
                double ukupnaCena = rs.getDouble("ugovor.ukupnaCena");

                int idZaposleni = rs.getInt("zaposleni.idZaposleni");
                String ime = rs.getString("zaposleni.ime");
                String prezime = rs.getString("zaposleni.prezime");
                String korisnickoIme = rs.getString("zaposleni.korisnickoIme");
                String sifra = rs.getString("zaposleni.sifra");

                Zaposleni zaposleni = new Zaposleni(idZaposleni, ime, prezime, korisnickoIme,sifra);

                int idGrada = rs.getInt("grad.idGrad");
                String nazivGrada = rs.getString("grad.naziv");
                String postanskiBroj = rs.getString("grad.postanskiBroj");

                Grad g = new Grad(idGrada, nazivGrada,postanskiBroj);

                int idOsoba = rs.getInt("osoba.idOsoba");
                String imeO = rs.getString("osoba.ime");
                String prezimeO = rs.getString("osoba.prezime");
                String email = rs.getString("osoba.email");
                String brTelefona = rs.getString("osoba.brTelefona");
                Osoba o = new Osoba(idOsoba, imeO, prezimeO, email, brTelefona, g);

                Ugovor u = new Ugovor(idUgovor, vremeIzdavanja, ukupnaCena, zaposleni, o);
                u.setStavke(stavke);
                lista.add(u);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Ugovor.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    @Override
    public ApstraktniDomenskiObjekat getObjekatIzRS(ResultSet rs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
