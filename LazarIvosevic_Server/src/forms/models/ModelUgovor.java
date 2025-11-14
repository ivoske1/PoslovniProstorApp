/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forms.models;

import domen.Ugovor;
import domen.Osoba;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author lazza
 */
public class ModelUgovor extends AbstractTableModel{
    List<Ugovor> lista;
    String[] kolone = {"datum izdavanja","ukupna cena","zaposleni","osoba"};

    public ModelUgovor(List<Ugovor> lista) {
        this.lista = lista;
    }
    
    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Ugovor u = lista.get(rowIndex);
        SimpleDateFormat formater = new SimpleDateFormat("dd.MM.yyyy");
        String datum = formater.format(u.getVremeIzdavanja());
        switch (columnIndex) {
            case 0:
                return datum;
            case 1:
                return u.getUkupnaCena();
            case 2:
                return u.getZaposleni().toString();
            case 3:
                return u.getOsoba().toString();
            default:
                return null;
        }
    }

    public List<Ugovor> getLista() {
        return lista;
    }
    
}
