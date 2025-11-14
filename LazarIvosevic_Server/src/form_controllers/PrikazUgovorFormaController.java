/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form_controllers;

import domen.Ugovor;
import domen.Osoba;
import domen.StavkaUgovora;
import domen.PoslovniProstor;
import domen.Zaposleni;
import forms.PrikazUgovorForma;
import forms.models.ModelStavkaUgovor;
import forms.models.ModelUgovor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;

/**
 *
 * @author lazza
 */
public class PrikazUgovorFormaController {

    private final PrikazUgovorForma puf;
    private List<Ugovor> lista = new ArrayList<>();
    private List<Ugovor> trenutna = new ArrayList<>();
    private List<StavkaUgovora> stavke = new ArrayList<>();
    private int red = -1;

    private ModelUgovor modelUgovor;
    private ModelStavkaUgovor modelStavke;

    public PrikazUgovorFormaController(PrikazUgovorForma puf) {
        this.puf = puf;
        puf.setTitle("Prikaz ugovora");
        ucitajCombo();
        puf.setLocationRelativeTo(null);
        lista = cordinator.Cordinator.getInstance().getUgovori();
        trenutna = lista;
        popuniTabelu(lista, stavke);
        addActionListeners();
    }

    private void addActionListeners() {
        puf.ponisti(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                puf.getjComboBoxOsoba().setSelectedItem(null);
                puf.getjComboBoxPoslovniProstor().setSelectedItem(null);
                puf.getjComboBoxZaposleni().setSelectedItem(null);
                popuniTabelu(lista, new ArrayList<>());
            }
        });
        puf.klikNaTabelu(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                red = puf.getjTableUgovor().getSelectedRow();
                if (red == -1) {
                    return;
                }
                Ugovor u = modelUgovor.getLista().get(red);
                if (e.getClickCount() == 2 && puf.getjTableUgovor().getSelectedRow() != -1) {

                    JOptionPane.showMessageDialog(puf, "Sistem je nasao ugovor.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    cordinator.Cordinator.getInstance().otvoriPromeniUgovor(u);
                }
                stavke = u.getStavke();
                modelStavke = new ModelStavkaUgovor(stavke);
                puf.getjTableStavkeUgovora().setModel(modelStavke);
            }

        });
        puf.pretrazi(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Zaposleni zaposleni = (Zaposleni) puf.getjComboBoxZaposleni().getSelectedItem();
                Osoba osoba = (Osoba) puf.getjComboBoxOsoba().getSelectedItem();
                PoslovniProstor poslovniProstor = (PoslovniProstor) puf.getjComboBoxPoslovniProstor().getSelectedItem();
                SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy");
                String datumString = puf.getjTextFieldDatum().getText().trim();
                format.setLenient(false);
                Date datum = null;
                try {
                    datum = format.parse(datumString);
                } catch (ParseException ee) {
                    if (!datumString.isEmpty()) {
                        JOptionPane.showMessageDialog(puf, "Niste uneli ispravan format datuma!", "Greska", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
                Map<String, Object> mapa = new HashMap<>();
                mapa.put("zaposleni", zaposleni);
                mapa.put("osoba", osoba);
                mapa.put("datum", datum);
                mapa.put("poslovniProstor", poslovniProstor);
                komunikacija.Komunikacija.getInstance().pretraziUgovore(mapa);

            }
        });
    }

    public void otvoriFormu() {
        puf.setVisible(true);
    }

    private void popuniTabelu(List<Ugovor> lista, List<StavkaUgovora> stavke) {
        modelUgovor = new ModelUgovor(lista);
        puf.getjTableUgovor().setModel(modelUgovor);
        modelStavke = new ModelStavkaUgovor(stavke);
        puf.getjTableStavkeUgovora().setModel(modelStavke);

    }

    public void pretragaUgovor(List<Ugovor> pretragaUgovor) {
        if (pretragaUgovor.size() == 0) {
            JOptionPane.showMessageDialog(puf, "Sistem ne moze da nadje ugovore po zadatim kriterijumima!", "Greska", JOptionPane.ERROR_MESSAGE);
            JOptionPane.showMessageDialog(puf, "Sistem ne moze da nadje ugovor!", "Greska", JOptionPane.ERROR_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(puf, "Sistem je nasao ugovore po zadatim kriterijumima.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);

        popuniTabelu(pretragaUgovor, new ArrayList<>());
    }

    private void ucitajCombo() {
        List<Zaposleni> zaposleni = cordinator.Cordinator.getInstance().getZaposleni();
        List<Osoba> osobe = cordinator.Cordinator.getInstance().getOsobe();
        List<PoslovniProstor> poslovniProstori = cordinator.Cordinator.getInstance().getPoslovniProstori();
        puf.getjComboBoxOsoba().addItem(null);
        puf.getjComboBoxPoslovniProstor().addItem(null);
        puf.getjComboBoxZaposleni().addItem(null);
        for (Zaposleni zaposleni1 : zaposleni) {
            puf.getjComboBoxZaposleni().addItem(zaposleni1);
        }
        for (PoslovniProstor pp : poslovniProstori) {
            puf.getjComboBoxPoslovniProstor().addItem(pp);
        }
        for (Osoba o : osobe) {
            puf.getjComboBoxOsoba().addItem(o);
        }

    }

    public void osveziTabelu(Ugovor u) {
        popuniTabelu(trenutna, new ArrayList<>());
    }

}
