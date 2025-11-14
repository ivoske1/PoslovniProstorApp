/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form_controllers;

import domen.Grad;
import domen.Osoba;
import forms.KreirajOsobaForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import javax.swing.JOptionPane;

public class KreirajOsobaFormaController {

    private final KreirajOsobaForma kof;
    private Osoba o;
    private List<Grad> sviGradovi;
    private boolean pregled = false;

    public KreirajOsobaFormaController(KreirajOsobaForma kof, Osoba o) {
        this.kof = kof;
        kof.setLocationRelativeTo(null);
        kof.setTitle("Kreiraj osobu");
        kof.getjButtonZapamti().setVisible(false);
        sviGradovi = cordinator.Cordinator.getInstance().getGradovi();
        kof.getjComboBoxGrad().addItem(null);
        for (Grad grad : sviGradovi) {
            kof.getjComboBoxGrad().addItem(grad);
        }
        kof.getjButtonObrisi().setVisible(false);
        kof.getjButtonOmoguciIzmenu().setVisible(false);
        if (o != null) {
            this.o = o;
            kof.setTitle("Prikaz osobe");
            kof.getjLabelNaslov().setText("Prikaz osobe");
            pregled = true;
            kof.getjButtonKreiraj().setVisible(false);
            kof.getjButtonZapamti().setVisible(false);
            kof.getjButtonOmoguciIzmenu().setVisible(true);
            kof.getjTextFieldIme().setText(o.getIme());
            kof.getjTextFieldPrezime().setText(o.getPrezime());
            kof.getjTextFieldEmail().setText(o.getEmail());
            kof.getjComboBoxGrad().setSelectedItem(o.getGrad());
            kof.getjTextFieldTelefon().setText(o.getBrTelefona());
            kof.getjButtonObrisi().setVisible(true);

        }
        addActionListeners();
    }

    private void addActionListeners() {
        kof.kreiraj(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Osoba o = new Osoba();
                o.setGrad(cordinator.Cordinator.getInstance().getNepoznatGrad());
                Grad g = new Grad();
                komunikacija.Komunikacija.getInstance().kreirajOsobu(o);
            }
        });
        kof.zapamti(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ime = kof.getjTextFieldIme().getText().trim();
                String prezime = kof.getjTextFieldPrezime().getText().trim();
                String email = kof.getjTextFieldEmail().getText().trim();
                String telefon = kof.getjTextFieldTelefon().getText().trim();
                Grad grad = (Grad) kof.getjComboBoxGrad().getSelectedItem();
                if (grad == null || ime.isEmpty() || prezime.isEmpty() || email.isEmpty() || telefon.isEmpty()) {
                    JOptionPane.showMessageDialog(kof, "Sistem ne moze da zapamti osobu.", "Greska", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                o.setIme(ime);
                o.setPrezime(prezime);
                o.setEmail(email);
                o.setGrad(grad);
                o.setBrTelefona(telefon);
                komunikacija.Komunikacija.getInstance().zapamtiOsobu(o);
                JOptionPane.showMessageDialog(kof, "Sistem je zapamtio osobu.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                if (pregled) {
                    cordinator.Cordinator.getInstance().osveziTabeluOsobeZbogIzmene(o);
                }else{
                    cordinator.Cordinator.getInstance().getOsobe().add(o);
                }
                kof.dispose();

            }
        });
        kof.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (o != null && !pregled) {
                    komunikacija.Komunikacija.getInstance().izbrisiOsobuZbogIksa(o);
                }
            }
        });
        kof.omoguciIzmenu(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kof.getjTextFieldEmail().setEnabled(true);
                kof.getjComboBoxGrad().setEnabled(true);
                kof.setTitle("Izmena osobe");
                kof.getjLabelNaslov().setText("Izmena osobe");
                kof.getjButtonOmoguciIzmenu().setVisible(false);
                kof.getjButtonZapamti().setVisible(true);
                kof.getjTextFieldTelefon().setEnabled(true);
            }
        });
        kof.obrisi(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                komunikacija.Komunikacija.getInstance().izbrisiOsobu(o);

            }
        });
    }

    public void otvoriFormu() {
        kof.setVisible(true);
    }

    public void kreiranOsoba(int idOsoba) {
        if (idOsoba == -1) {
            JOptionPane.showMessageDialog(kof, "Sistem ne moze da kreira osobu.", "Greska", JOptionPane.ERROR_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(kof, "Sistem je kreirao osobu.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
        o = new Osoba();
        o.setIdOsoba(idOsoba);
        kof.getjButtonKreiraj().setVisible(false);
        kof.getjButtonZapamti().setVisible(true);
        kof.getjTextFieldEmail().setEnabled(true);
        kof.getjComboBoxGrad().setEnabled(true);
        kof.getjTextFieldIme().setEnabled(true);
        kof.getjTextFieldPrezime().setEnabled(true);
        kof.getjTextFieldTelefon().setEnabled(true);
    }

    public void brisanjeUspesno(boolean uspeh) {
        if (uspeh) {
            JOptionPane.showMessageDialog(kof, "Sistem je obrisao osobu.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
            cordinator.Cordinator.getInstance().osveziTabeluPrikazOsobaZbogBrisanja();
        } else {
            JOptionPane.showMessageDialog(kof, "Sistem ne moze da obrise osobu.", "Greska", JOptionPane.ERROR_MESSAGE);

        }
        kof.dispose();
    }

}
