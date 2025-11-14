/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Osoba implements ApstraktniDomenskiObjekat {
    private int idOsoba;
    private String ime;
    private String prezime;
    private String email;
    private String brTelefona;
    private Grad grad;

    public Osoba() {
    }

    public Osoba(int idOsoba, String ime, String prezime, String email, String brTelefona, Grad grad) {
        this.idOsoba = idOsoba;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.brTelefona = brTelefona;
        this.grad = grad;
    }

   

    public int getIdOsoba() {
        return idOsoba;
    }

    public void setIdOsoba(int idOsoba) {
        this.idOsoba = idOsoba;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Grad getGrad() {
        return grad;
    }

    public void setGrad(Grad grad) {
        this.grad = grad;
    }

    public void setBrTelefona(String brTelefona) {
        this.brTelefona = brTelefona;
    }

    public String getBrTelefona() {
        return brTelefona;
    }

    
    
    @Override
    public String toString() {
        return ime + " " + prezime;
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
        final Osoba other = (Osoba) obj;
        return this.idOsoba == other.idOsoba;
    }

    

    

    @Override
    public String getNazivTabele() {
        return "osoba";
    }

    @Override
    public String getKoloneZaUbacivanje() {
        return "ime,prezime,email,brTelefona,grad";
    }

    @Override
    public String getVrednostiZaUbacivanje() {
        return "'" + ime+"','" + prezime + "','" + email  + "','" + brTelefona + "', " + grad.getIdGrad();
    }

    @Override
    public String getPrimarniKljuc() {
        return "osoba.idOsoba=" + idOsoba;
    }

    @Override
    public String getVrednostZaIzmenu() {
        return "email='" + email + "', grad=" + grad.getIdGrad() + ", ime='"+ime+"', prezime='"+prezime+"', brTelefona='"+brTelefona+"'";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> getListu(ResultSet rs) {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        try {
            while(rs.next()){
                int id = rs.getInt("grad.idGrad");
                String naziv = rs.getString("grad.naziv");
                String postanskiBroj = rs.getString("grad.postanskiBroj");
                Grad g = new Grad(id, naziv,postanskiBroj);
                
                int idOsoba = rs.getInt("osoba.idOsoba");
                String ime = rs.getString("osoba.ime");
                String prezime = rs.getString("osoba.prezime");
                String email = rs.getString("osoba.email");
                String brTelefona = rs.getString("osoba.brTelefona");
                Osoba o = new Osoba(idOsoba, ime, prezime, email, brTelefona, g);
                
                lista.add(o);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Osoba.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    @Override
    public ApstraktniDomenskiObjekat getObjekatIzRS(ResultSet rs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
