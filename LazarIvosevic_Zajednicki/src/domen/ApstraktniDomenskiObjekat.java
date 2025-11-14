/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.List;

public interface ApstraktniDomenskiObjekat extends Serializable{
    public String getNazivTabele();
    public String getKoloneZaUbacivanje();
    public String getVrednostiZaUbacivanje();
    public String getPrimarniKljuc();
    public String getVrednostZaIzmenu();
    public List<ApstraktniDomenskiObjekat> getListu(ResultSet rs);
    public ApstraktniDomenskiObjekat getObjekatIzRS(ResultSet rs);
}



