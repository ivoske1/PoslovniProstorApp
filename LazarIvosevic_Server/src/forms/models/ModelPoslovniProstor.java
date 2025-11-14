/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forms.models;

import domen.Osoba;
import domen.PoslovniProstor;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author lazza
 */
public class ModelPoslovniProstor extends AbstractTableModel{
    List<PoslovniProstor> lista;
    String[] kolone = {"naziv","cena","opis"};

    public ModelPoslovniProstor(List<PoslovniProstor> lista) {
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
        PoslovniProstor pp = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return pp.getNaziv();
            case 1:
                return pp.getCena();
            case 2:
                return pp.getOpis();
            default:
                return null;
        }
    }

    public List<PoslovniProstor> getLista() {
        return lista;
    }
    
    
}
