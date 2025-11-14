/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PoslovniProstor implements ApstraktniDomenskiObjekat{
    private int idPoslovniProstor;
    private String naziv;
    private String opis;
    private double cena;
    
    public PoslovniProstor() {
    }

    public PoslovniProstor(int idPoslovniProstor, String naziv, String opis, double cena) {
        this.idPoslovniProstor = idPoslovniProstor;
        this.naziv = naziv;
        this.opis = opis;
        this.cena = cena;
    }

    public int getIdPoslovniProstor() {
        return idPoslovniProstor;
    }

    public void setIdPoslovniProstor(int idPoslovniProstor) {
        this.idPoslovniProstor = idPoslovniProstor;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }
   
    
    

    @Override
    public String toString() {
        return naziv;
    }

    

    @Override
    public int hashCode() {
        int hash = 3;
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
        final PoslovniProstor other = (PoslovniProstor) obj;
        return Objects.equals(this.naziv, other.naziv);
    }

    

    @Override
    public String getNazivTabele() {
        return "poslovniprostor";
    }

    @Override
    public String getKoloneZaUbacivanje() {
        return "naziv,cena,opis";
    }

    @Override
    public String getVrednostiZaUbacivanje() {
        return "'"+naziv+"',"+cena+",'"+opis+"'";
    }

    @Override
    public String getPrimarniKljuc() {
        return "poslovniprostor.idPoslovniProstor="+idPoslovniProstor;
    }

    @Override
    public String getVrednostZaIzmenu() {
        return "naziv='" + naziv + "', cena=" + cena + ", opis='"+ opis+"'";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> getListu(ResultSet rs) {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        try {
            while(rs.next()){
                int idPoslovniProstor= rs.getInt("poslovniprostor.idPoslovniProstor");
                String naziv = rs.getString("poslovniprostor.naziv");
                double cena = rs.getDouble("poslovniprostor.cena");
                String opis = rs.getString("poslovniprostor.opis");
                PoslovniProstor pp = new PoslovniProstor(idPoslovniProstor, naziv, opis, cena);
                lista.add(pp);
            }
        } catch (SQLException ex) {
            Logger.getLogger(PoslovniProstor.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    @Override
    public ApstraktniDomenskiObjekat getObjekatIzRS(ResultSet rs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}