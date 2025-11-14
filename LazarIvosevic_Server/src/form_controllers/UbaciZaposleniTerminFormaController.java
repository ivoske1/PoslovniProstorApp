/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form_controllers;

import domen.TerminDezurstva;
import domen.Zaposleni;
import domen.ZaposleniTermin;
import forms.UbaciTerminDezurstvaForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;

public class UbaciZaposleniTerminFormaController {

    private final UbaciTerminDezurstvaForma utdf;
    private List<Zaposleni> zaposleni = cordinator.Cordinator.getInstance().getZaposleni();
    private List<TerminDezurstva> termini = cordinator.Cordinator.getInstance().getTermini();

    public UbaciZaposleniTerminFormaController(UbaciTerminDezurstvaForma utdf) {
        this.utdf = utdf;
        utdf.setLocationRelativeTo(null);
        utdf.setTitle("Ubaci termin dezurstva");
        popuniCombo();
        addActionListeners();
    }

    private void addActionListeners() {
        utdf.ubaci(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Zaposleni z = (Zaposleni) utdf.getjComboBoxZaposleni().getSelectedItem();
                TerminDezurstva td = (TerminDezurstva) utdf.getjComboBoxTermini().getSelectedItem();
                String datumS = utdf.getjTextFieldDatumRada().getText().trim();
                String smena = utdf.getjTextFieldSmena().getText().trim();
                String dan = utdf.getjTextFieldDan().getText().trim();
                SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
                sdf.setLenient(false);
                Date datum = null;
                try {
                    datum = sdf.parse(datumS);
                } catch (ParseException ee) {

                }
                if (datum == null || z == null || td == null || smena==null || dan==null) {
                    JOptionPane.showMessageDialog(utdf, "Sistem ne moze da zapamti termin dezurstva!", "Greska", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                ZaposleniTermin zt = new ZaposleniTermin(z, td, datum,smena,dan);
                komunikacija.Komunikacija.getInstance().ubaciTermin(zt);
                cordinator.Cordinator.getInstance().getZaposleniTermini().add(zt);
                JOptionPane.showMessageDialog(utdf, "Sistem je zapamtio termin dezurstva!", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                utdf.dispose();
            }
        });
    }

    public void otvoriFormu() {
        utdf.setVisible(true);
    }

    private void popuniCombo() {
        utdf.getjComboBoxTermini().addItem(null);
        utdf.getjComboBoxZaposleni().addItem(null);
        for (Zaposleni z : zaposleni) {
            utdf.getjComboBoxZaposleni().addItem(z);
        }
        for (TerminDezurstva td : termini) {
            utdf.getjComboBoxTermini().addItem(td);
        }
    }

}
