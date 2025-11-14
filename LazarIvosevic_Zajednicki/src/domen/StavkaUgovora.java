/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class StavkaUgovora implements ApstraktniDomenskiObjekat {

    private int rb;
    private Date datumOd;
    private Date datumDo;
    private double cenaPoDanu;
    private double cena;
    private PoslovniProstor poslovniProstor;
    private Ugovor ugovor;
    

    public StavkaUgovora() {
    }

    public StavkaUgovora(int rb, Date datumOd, Date datumDo, double cenaPoDanu, double cena, PoslovniProstor poslovniProstor, Ugovor ugovor) {
        this.rb = rb;
        this.datumOd = datumOd;
        this.datumDo = datumDo;
        this.cenaPoDanu = cenaPoDanu;
        this.cena = cena;
        this.poslovniProstor = poslovniProstor;
        this.ugovor = ugovor;
    }

    

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public Date getDatumOd() {
        return datumOd;
    }

    public void setDatumOd(Date datumOd) {
        this.datumOd = datumOd;
    }

    public Date getDatumDo() {
        return datumDo;
    }

    public void setDatumDo(Date datumDo) {
        this.datumDo = datumDo;
    }

    public double getCenaPoDanu() {
        return cenaPoDanu;
    }

    public void setCenaPoDanu(double cenaPoDanu) {
        this.cenaPoDanu = cenaPoDanu;
    }

    public PoslovniProstor getPoslovniProstor() {
        return poslovniProstor;
    }

    public void setPoslovniProstor(PoslovniProstor poslovniProstor) {
        this.poslovniProstor = poslovniProstor;
    }

    public Ugovor getUgovor() {
        return ugovor;
    }

    public void setUgovor(Ugovor ugovor) {
        this.ugovor = ugovor;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }
    

    @Override
    public String toString() {
        return "StavkaUgovora{" + "rb=" + rb + ", cenaPoDanu=" + cenaPoDanu + ", poslovniProstor=" + poslovniProstor + ", iznajmljivanje=" + ugovor.getIdUgovor() + '}';
    }

    
    
    

    

    

    @Override
    public int hashCode() {
        int hash = 7;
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
        final StavkaUgovora other = (StavkaUgovora) obj;
        if (Double.doubleToLongBits(this.poslovniProstor.getCena()) != Double.doubleToLongBits(other.poslovniProstor.getCena())) {
            return false;
        }
        return Objects.equals(this.poslovniProstor, other.poslovniProstor);
    }

    

    @Override
    public String getNazivTabele() {
        return "stavkaugovora";
    }

    @Override
    public String getKoloneZaUbacivanje() {
        return "datumOd,datumDo,cenaPoDanu,cena,poslovniProstor,ugovor";
    }

    @Override
    public String getVrednostiZaUbacivanje() {
        java.sql.Date datumOd = new java.sql.Date(this.datumOd.getTime());
        java.sql.Date datumDo = new java.sql.Date(this.datumDo.getTime());
        return "'" + datumOd + "','" + datumDo + "'," + cenaPoDanu + "," + cena + "," + poslovniProstor.getIdPoslovniProstor()+ "," + ugovor.getIdUgovor();

    }

    @Override
    public String getPrimarniKljuc() {
        return "stavkaugovora.rb=" + rb + " AND stavkaugovora.ugovor=" + ugovor.getIdUgovor();
    }

    @Override
    public String getVrednostZaIzmenu() {
        java.sql.Date datumOd = new java.sql.Date(this.datumOd.getTime());
        java.sql.Date datumDo = new java.sql.Date(this.datumDo.getTime());
        return "datumOd='" + datumOd + "', datumDo='" + datumDo + "'";
    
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
                u.setStavke(new ArrayList<>());
                
                int idPoslovniProstor= rs.getInt("poslovniprostor.idPoslovniProstor");
                String naziv = rs.getString("poslovniprostor.naziv");
                double cena = rs.getDouble("poslovniprostor.cena");
                String opis = rs.getString("poslovniprostor.opis");
                PoslovniProstor pp = new PoslovniProstor(idPoslovniProstor, naziv, opis, cena);

                int rbS = rs.getInt("stavkaugovora.rb");
                java.sql.Date uSqlDatumOd = rs.getDate("stavkaugovora.datumOd");
                Date datumOd = new Date(uSqlDatumOd.getTime());
                java.sql.Date uSqlDatumDo = rs.getDate("stavkaugovora.datumDo");
                Date datumDo = new Date(uSqlDatumDo.getTime());
                double cenaPoDanu = rs.getDouble("stavkaugovora.cenaPoDanu");
                double cenaS = rs.getDouble("stavkaugovora.cena");

                StavkaUgovora su = new StavkaUgovora(rbS, datumOd, datumDo, cenaPoDanu,cenaS, pp, u);
                
                lista.add(su);
            }
        } catch (SQLException ex) {
            Logger.getLogger(StavkaUgovora.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    @Override
    public ApstraktniDomenskiObjekat getObjekatIzRS(ResultSet rs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}