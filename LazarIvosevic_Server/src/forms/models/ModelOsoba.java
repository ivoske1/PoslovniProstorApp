/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forms.models;

import domen.Osoba;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModelOsoba extends AbstractTableModel{
    List<Osoba> lista;
    String[] kolone = {"ime i prezime","email","telefon","mesto"};

    public ModelOsoba(List<Osoba> lista) {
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
        Osoba o = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return o.getIme() + " " + o.getPrezime();
            case 1:
                return o.getEmail();
            case 2:
                return o.getBrTelefona();
            case 3:
                return o.getGrad().getNaziv();
            default:
                return null;
        }
    }

    public List<Osoba> getLista() {
        return lista;
    }
    
}
