/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forms.models;

import domen.ZaposleniTermin;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author lazza
 */
public class ModelZaposleniTermin extends AbstractTableModel {

    List<ZaposleniTermin> lista;
    String[] kolone = {"zaposleni", "termin", "datum rada", "smena", "dan"};

    public ModelZaposleniTermin(List<ZaposleniTermin> lista) {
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
        ZaposleniTermin zt = lista.get(rowIndex);
        SimpleDateFormat formater = new SimpleDateFormat("dd.MM.yyyy");
        String datum = formater.format(zt.getDatumRada());
        switch (columnIndex) {
            case 0:
                return zt.getZaposleni().toString();
            case 1:
                return zt.getTerminDezurstva().getVremePocetka() + "-"
                        + zt.getTerminDezurstva().getVremeZavrsetka();
            case 2:
                return datum;
            case 3:
                return zt.getSmena();
            case 4:
                return zt.getDan();
            default:
                return null;
        }
    }

    public List<ZaposleniTermin> getLista() {
        return lista;
    }

}
