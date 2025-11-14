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

public class Grad implements ApstraktniDomenskiObjekat {

    private int idGrad;
    private String naziv;
    private String postanskiBroj;

    public Grad() {
    }

    public Grad(int idGrad, String naziv, String postanskiBroj) {
        this.idGrad = idGrad;
        this.naziv = naziv;
        this.postanskiBroj = postanskiBroj;
    }

    public int getIdGrad() {
        return idGrad;
    }

    public void setIdGrad(int idGrad) {
        this.idGrad = idGrad;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getPostanskiBroj() {
        return postanskiBroj;
    }

    public void setPostanskiBroj(String postanskiBroj) {
        this.postanskiBroj = postanskiBroj;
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
        final Grad other = (Grad) obj;
        return Objects.equals(this.naziv, other.naziv);
    }

    @Override
    public String getNazivTabele() {
        return "grad";
    }

    @Override
    public String getKoloneZaUbacivanje() {
        return "naziv,postanskiBroj";
    }

    @Override
    public String getVrednostiZaUbacivanje() {
        return "'" + naziv + "','" + postanskiBroj + "'";
    }

    @Override
    public String getPrimarniKljuc() {
        return "grad.idGrad=" + idGrad;
    }

    @Override
    public String getVrednostZaIzmenu() {
        return "naziv='" + naziv + "' AND postanskiBroj='" + postanskiBroj + "'";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> getListu(ResultSet rs) {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        try {
            while (rs.next()) {
                int id = rs.getInt("grad.idGrad");
                String naziv = rs.getString("grad.naziv");
                String postanskiBroj = rs.getString("grad.postanskiBroj");

                Grad g = new Grad(id, naziv,postanskiBroj);
                lista.add(g);
            }
        } catch (SQLException ex) {
            Logger.getLogger(Grad.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }

    @Override
    public ApstraktniDomenskiObjekat getObjekatIzRS(ResultSet rs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
