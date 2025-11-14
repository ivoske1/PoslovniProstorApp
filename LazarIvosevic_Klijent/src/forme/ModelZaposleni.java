/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme;


import domen.Zaposleni;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModelZaposleni extends AbstractTableModel {

    List<Zaposleni> lista;
    String[] kolone = {"ime i prezime", "korisnickoIme", "sifra"};

    public ModelZaposleni(List<Zaposleni> lista) {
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
        Zaposleni z = lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return z.getIme() + " " + z.getPrezime();
            case 1:
                return z.getKorisnickoIme();
            case 2:
                return z.getSifra();
            default:
                return null;
        }
    }

}
