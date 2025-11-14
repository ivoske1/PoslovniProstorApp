/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db.impl;

import domen.ApstraktniDomenskiObjekat;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import repository.db.DbConnectionFactory;
import repository.db.DbRepository;

/**
 *
 * @author lazza
 */
public class DbRepositoryGeneric implements DbRepository<ApstraktniDomenskiObjekat> {

    @Override
    public int add(ApstraktniDomenskiObjekat param) throws Exception {
        String upit = "INSERT INTO " + param.getNazivTabele() + "(" + param.getKoloneZaUbacivanje() + ") VALUES(" + param.getVrednostiZaUbacivanje() + ")";
        PreparedStatement st = DbConnectionFactory.getInstance().getConnection().prepareStatement(upit,Statement.RETURN_GENERATED_KEYS);
        st.executeUpdate();
        ResultSet rs = st.getGeneratedKeys();
        int id = -1;
        if(rs.next()){
            id = rs.getInt(1);
        }
        st.close();
        rs.close();
        return id;
    }

    @Override
    public void edit(ApstraktniDomenskiObjekat param) throws Exception {
        String upit = "UPDATE " + param.getNazivTabele() + " SET " + param.getVrednostZaIzmenu() + " WHERE " + param.getPrimarniKljuc();
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
        st.executeUpdate(upit);
        st.close();
    }

    @Override
    public void delete(ApstraktniDomenskiObjekat param) throws Exception {

        String upit = "DELETE FROM " + param.getNazivTabele() + " WHERE " + param.getPrimarniKljuc();
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
        int a = st.executeUpdate(upit);

        st.close();
    }

    @Override
    public List<ApstraktniDomenskiObjekat> getAll(ApstraktniDomenskiObjekat param, String uslov) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        String upit = "SELECT * FROM " + param.getNazivTabele();
        if (uslov != null) {
            upit += uslov;
        }
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
        ResultSet rs = st.executeQuery(upit);
        lista = param.getListu(rs);

        rs.close();
        st.close();
        return lista;
    }

}
