/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forms.models;

import domen.Ugovor;
import domen.StavkaUgovora;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author lazza
 */
public class ModelStavkaUgovor  extends AbstractTableModel{
    List<StavkaUgovora> lista;
    String[] kolone = {"datum od","datum do","cena/dan","cena","poslovni prostor"};

    public ModelStavkaUgovor(List<StavkaUgovora> lista) {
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
        StavkaUgovora su = lista.get(rowIndex);
        SimpleDateFormat formater = new SimpleDateFormat("dd.MM.yyyy");
        String datum1 = formater.format(su.getDatumOd());
        String datum2 = formater.format(su.getDatumDo());
        switch (columnIndex) {
            case 0:
                return datum1;
            case 1:
                return datum2;
            case 2:
                return su.getCenaPoDanu();
            case 3:
                return su.getCena();
            case 4:
                return su.getPoslovniProstor().toString();
            default:
                return null;
        }
    }

    public List<StavkaUgovora> getLista() {
        return lista;
    }
    
}
