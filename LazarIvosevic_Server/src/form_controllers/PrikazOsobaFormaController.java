/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form_controllers;

import domen.Grad;
import domen.Osoba;
import forms.PrikazOsobaForma;
import forms.models.ModelOsoba;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;

/**
 *
 * @author lazza
 */
public class PrikazOsobaFormaController {

    private final PrikazOsobaForma pof;
    private ModelOsoba model;
    private List<Osoba> lista = new ArrayList<>();
    private List<Grad> gradovi;
    private Osoba o;
    private List<Osoba> trenutnaLista;
    int red = -1;

    public PrikazOsobaFormaController(PrikazOsobaForma pkf) {
        this.pof = pkf;
        pkf.setLocationRelativeTo(null);
        pkf.setTitle("Prikaz osoba");
        gradovi = cordinator.Cordinator.getInstance().getGradovi();
        pkf.getjComboBoxGrad().addItem(null);
        for (Grad grad : gradovi) {
            pkf.getjComboBoxGrad().addItem(grad);
        }
        lista = cordinator.Cordinator.getInstance().getOsobe();
        trenutnaLista = lista;
        popuniTabelu(lista);
        addActionListeners();
    }

    private void addActionListeners() {
        pof.ponisti(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ponisti();
            }

        });
        pof.pretrazi(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ime = pof.getjTextFieldIme().getText().trim();
                String prezime = pof.getjTextFieldPrezime().getText().trim();
                Grad grad = (Grad) pof.getjComboBoxGrad().getSelectedItem();
                String gr = "";
                if (grad != null) {
                    gr = grad.toString();
                }
                Map<String, Object> mapa = new HashMap<>();
                mapa.put("ime", ime);
                mapa.put("prezime", prezime);
                mapa.put("mesto", gr);
                if (ime.isEmpty() && prezime.isEmpty() && grad == null) {
                    JOptionPane.showMessageDialog(pof, "Niste uneli kriterijum pretrage!","Greska",JOptionPane.ERROR_MESSAGE);
                    return;
                }

                komunikacija.Komunikacija.getInstance().pretraziOsobe(mapa);

            }
        });
        pof.klikTabela(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                trenutnaLista = model.getLista();
                red = pof.getjTableKupac().getSelectedRow();
                if (red != -1) {
                    o = trenutnaLista.get(red);
                    JOptionPane.showMessageDialog(pof, "Sistem je nasao osobu.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    cordinator.Cordinator.getInstance().otvoriPregledOsoba(o);
                }
            }

        });
    }

    public void otvoriFormu() {
        pof.setVisible(true);
    }

    public void popuniTabelu(List<Osoba> lista) {
        model = new ModelOsoba(lista);
        pof.getjTableKupac().setModel(model);
    }

    public void sviOsobe(List<Osoba> sviOsobe) {
        lista = sviOsobe;
    }

    public void ponisti() {
        pof.getjTextFieldIme().setText("");
        pof.getjTextFieldPrezime().setText("");
        pof.getjComboBoxGrad().setSelectedItem(null);
        popuniTabelu(lista);
    }

    public void osveziTabeluPrikazOsobaZbogBrisanja() {
        Osoba brisanje = trenutnaLista.get(red);
        lista.remove(brisanje);
        trenutnaLista.remove(o);
        popuniTabelu(trenutnaLista);
    }

    public void osveziTabeluPrikazOsobaZbogIzmene(Osoba c) {
        Osoba stara = trenutnaLista.get(red);
        trenutnaLista.set(red, c);

        int id = lista.indexOf(stara);
        lista.set(id, c);
        popuniTabelu(trenutnaLista);
    }

    public void pretrazeniOsobe(List<Osoba> pretrazeniOsobe) {
        if (pretrazeniOsobe.size() == 0) {
            JOptionPane.showMessageDialog(pof, "Sistem ne moze da nadje osobe po zadatom kriterijumima.", "Greska", JOptionPane.ERROR_MESSAGE);
            JOptionPane.showMessageDialog(pof, "Sistem ne moze da nadje osobu.", "Greska", JOptionPane.ERROR_MESSAGE);

            return;
        }
        trenutnaLista = pretrazeniOsobe;
        popuniTabelu(trenutnaLista);
        JOptionPane.showMessageDialog(pof, "Sistem je nasao osobe po zadatim kriterijumima.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);

    }
}
