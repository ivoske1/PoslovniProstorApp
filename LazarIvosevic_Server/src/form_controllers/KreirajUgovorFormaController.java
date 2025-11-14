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
import forms.KreirajUgovorForma;
import forms.models.ModelStavkaUgovor;
import forms.models.ModelPoslovniProstor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.TableColumnModel;

public class KreirajUgovorFormaController {

    private final KreirajUgovorForma kuf;
    private Ugovor u = null;
    private List<Zaposleni> zaposleni = cordinator.Cordinator.getInstance().getZaposleni();
    private List<Osoba> osobe = cordinator.Cordinator.getInstance().getOsobe();
    private Ugovor kreiranUgovor;
    private List<PoslovniProstor> poslovniProstori = cordinator.Cordinator.getInstance().getPoslovniProstori();
    private ModelPoslovniProstor modelPoslovniProstor;
    private ModelStavkaUgovor modelStavke;
    private List<StavkaUgovora> stavke = new ArrayList<>();
    private List<StavkaUgovora> stavkeZaUklanjanje = new ArrayList<>();

    private int redUsluga = -1;
    private int redStavka = -1;
    private double ukupanIznos = 0;
    private int ukupnaMinutaza = 0;

    public KreirajUgovorFormaController(KreirajUgovorForma kuf, Ugovor u) {
        this.kuf = kuf;
        kuf.setTitle("Kreiraj ugovor");
        kuf.setLocationRelativeTo(null);
        this.u = u;
        popuniCombo();
        iskljuciSve();
        if (u != null) {
            kuf.getjButtonKreiraj().setVisible(false);
            kuf.getjButtonOmoguciIzmenu().setVisible(true);
            kuf.setTitle("Pregled ugovora");
            kuf.getjLabelNaslov().setText("Pregled ugovora");
            kuf.getjLabelDatumvreme().setVisible(true);
            kuf.getjLabelDatumVremeNaslov().setVisible(true);
            SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy.");
            String formatiranoVreme = format.format(u.getVremeIzdavanja());
            kuf.getjLabelDatumvreme().setText(formatiranoVreme);
            popuniPregledIznajmljivanje();
            stavke = u.getStavke();
            ukupanIznos = u.getUkupnaCena();
        }

        addActionListeners();

    }

    private void addActionListeners() {
        kuf.kreirajUgovor(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kreiranUgovor = new Ugovor(-1, new Date(), 0, cordinator.Cordinator.getInstance().getNepoznatiZaposleni(), cordinator.Cordinator.getInstance().getNepoznataOsoba());
//                Osoba o = new Osoba();
                komunikacija.Komunikacija.getInstance().kreirajUgovor(kreiranUgovor);
            }
        });
        kuf.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (kreiranUgovor != null && kreiranUgovor.getUkupnaCena() <= 0 && u == null) {
                    komunikacija.Komunikacija.getInstance().izbrisiUgovor(kreiranUgovor);

                }

            }

        });
        kuf.omoguciIzmenu(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kuf.getjLabelNaslov().setText("Promeni ugovor");
                kuf.getjButtonOmoguciIzmenu().setVisible(false);
                kuf.setTitle("Promeni ugovor");

                kuf.getjComboBoxOsoba().setEnabled(true);
                kuf.getjButtonDodajUslugu().setEnabled(true);
                kuf.getjButtonIzbaciStavku().setEnabled(true);
                kuf.getjButtonZapamti().setVisible(true);
                kuf.getjTableUsluge().setEnabled(true);
                kuf.getjTableStavke().setEnabled(true);
                kuf.getjButtonKreiraj().setVisible(false);
                kuf.getjTextFieldDatumDo().setEnabled(true);
                kuf.getjTextFieldDatumOd().setEnabled(true);

            }
        });
        kuf.zapamtiIznajmljivanje(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Zaposleni zaposleni = (Zaposleni) kuf.getjComboBoxZaposleni().getSelectedItem();
                Osoba osoba = (Osoba) kuf.getjComboBoxOsoba().getSelectedItem();
                if (stavke.size() == 0 || zaposleni == null || osoba == null) {
                    JOptionPane.showMessageDialog(kuf, "Sistem ne moze da zapamti ugovor!", "Greska", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Map<String, Object> mapa = new HashMap<>();
                if (u == null) {
                    kreiranUgovor.setZaposleni(zaposleni);
                    kreiranUgovor.setOsoba(osoba);
                    kreiranUgovor.setUkupnaCena(ukupanIznos);
                    kreiranUgovor.setStavke(stavke);
                    mapa.put("ugovor", kreiranUgovor);
                    mapa.put("stavke", stavke);
                    mapa.put("zaBrisanje", stavkeZaUklanjanje);
                } else {
                    u.setOsoba(osoba);
                    u.setUkupnaCena(ukupanIznos);
                    u.setStavke(stavke);

                    mapa.put("ugovor", u);
                    mapa.put("stavke", stavke);
                    mapa.put("zaBrisanje", stavkeZaUklanjanje);
                    cordinator.Cordinator.getInstance().osveziPrikazUgovora(u);
                }
                komunikacija.Komunikacija.getInstance().zapamtiUgovor(mapa);
                JOptionPane.showMessageDialog(kuf, "Sistem je zapamtio ugovor.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                kuf.dispose();
            }
        });
        kuf.dodajStavku(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = kuf.getjTableUsluge().getSelectedRow();
                if (red == -1) {
                    return;
                }

                PoslovniProstor selektovanPoslovniProstor = poslovniProstori.get(red);
                String datumOdString = kuf.getjTextFieldDatumOd().getText().trim();
                String datumDoString = kuf.getjTextFieldDatumDo().getText().trim();
                Date datumOd = null;
                Date datumDo = null;

                SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
                sdf.setLenient(false);
                try {
                    datumOd = sdf.parse(datumOdString);
                    datumDo = sdf.parse(datumDoString);
                } catch (ParseException ee) {
                    JOptionPane.showMessageDialog(kuf, "Neispravno uneti datum/i!", "Greska", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (datumDo.before(datumOd)) {
                    JOptionPane.showMessageDialog(kuf, "Datum do je pre datuma od!", "Greska", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                long diffInMillies = datumDo.getTime() - datumOd.getTime();
                int dani = (int) (diffInMillies / (1000 * 60 * 60 * 24));
                double cenaPoDanu = selektovanPoslovniProstor.getCena();
//                StavkaUgovora postojeca = null;
//                for (StavkaIznajmljivanja s : stavke) {
//                    if (s.getTrotinet().equals(selektovanPoslovniProstor)) {
//                        postojeca = s;
//                        break;
//                    }
//                }
                double cenaStavke = cenaPoDanu * dani;

                StavkaUgovora su = null;
                if (u == null) {
                    su = new StavkaUgovora(-1, datumOd, datumDo, cenaPoDanu, cenaStavke, selektovanPoslovniProstor, kreiranUgovor);
                } else {
                    su = new StavkaUgovora(-1, datumOd, datumDo, cenaPoDanu, cenaStavke, selektovanPoslovniProstor, u);

                }
                stavke.add(su);

                ukupanIznos += cenaStavke;
                kuf.getjLabelUkupanIznos().setText(ukupanIznos + "");

                osveziTabelu(stavke);

            }

        });
        kuf.izbaciStavku(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = kuf.getjTableStavke().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(kuf, "Morate selektovati stavku!", "Greska", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                StavkaUgovora selektovana = stavke.get(red);
                double pamti = selektovana.getCena();
                ukupanIznos -= pamti;

                stavke.remove(red);
                stavkeZaUklanjanje.add(selektovana);

                kuf.getjLabelUkupanIznos().setText(ukupanIznos + "");

                osveziTabelu(stavke);
            }
        });
    }

    public void otvoriFormu() {
        kuf.setVisible(true);
    }

    private void popuniCombo() {
        kuf.getjComboBoxZaposleni().addItem(null);
        for (Zaposleni zaposleni : zaposleni) {
            kuf.getjComboBoxZaposleni().addItem(zaposleni);
        }
        kuf.getjComboBoxOsoba().addItem(null);

        for (Osoba osoba : osobe) {
            kuf.getjComboBoxOsoba().addItem(osoba);
        }
        modelPoslovniProstor = new ModelPoslovniProstor(poslovniProstori);
        kuf.getjTableUsluge().setModel(modelPoslovniProstor);
        modelStavke = new ModelStavkaUgovor(stavke);
        kuf.getjTableStavke().setModel(modelStavke);

    }

    private void iskljuciSve() {
        kuf.getjButtonOmoguciIzmenu().setVisible(false);
        kuf.getjLabelDatumvreme().setVisible(false);
        kuf.getjLabelDatumVremeNaslov().setVisible(false);
        //
        kuf.getjComboBoxOsoba().setEnabled(false);
        kuf.getjComboBoxZaposleni().setEnabled(false);
        kuf.getjButtonDodajUslugu().setEnabled(false);
        kuf.getjButtonIzbaciStavku().setEnabled(false);
        kuf.getjButtonZapamti().setVisible(false);
        kuf.getjTableUsluge().setEnabled(false);
        kuf.getjTableStavke().setEnabled(false);
        kuf.getjTextFieldDatumDo().setEnabled(false);
        kuf.getjTextFieldDatumOd().setEnabled(false);

    }

    public void kreiranUgovor(int idUgovor) {
        if (idUgovor == -1) {
            JOptionPane.showMessageDialog(kuf, "Sistem ne moze da kreira ugovor.", "Greska", JOptionPane.ERROR_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(kuf, "Sistem je kreirao ugovor.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
        kreiranUgovor.setIdUgovor(idUgovor);
        ukljuciSve();
    }

    private void ukljuciSve() {
        kuf.getjLabelDatumvreme().setVisible(true);
        Date trenutno = new Date();
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy.");
        String formatiranoVreme = format.format(trenutno);

        kuf.getjLabelDatumvreme().setText(formatiranoVreme);
        kreiranUgovor.setVremeIzdavanja(trenutno);
        kuf.getjLabelDatumVremeNaslov().setVisible(true);

        kuf.getjComboBoxOsoba().setEnabled(true);
        kuf.getjComboBoxZaposleni().setEnabled(true);
        kuf.getjButtonDodajUslugu().setEnabled(true);
        kuf.getjButtonIzbaciStavku().setEnabled(true);
        kuf.getjButtonZapamti().setVisible(true);
        kuf.getjTableUsluge().setEnabled(true);
        kuf.getjTableStavke().setEnabled(true);
        kuf.getjButtonKreiraj().setVisible(false);
        kuf.getjTextFieldDatumDo().setEnabled(true);
        kuf.getjTextFieldDatumOd().setEnabled(true);

    }

    private void popuniPregledIznajmljivanje() {
        kuf.getjComboBoxOsoba().setSelectedItem(u.getOsoba());
        kuf.getjComboBoxZaposleni().setSelectedItem(u.getZaposleni());
        SimpleDateFormat formatter = new SimpleDateFormat("dd.MM.yyyy.");
        kuf.getjLabelUkupanIznos().setText(u.getUkupnaCena() + "");
        modelStavke = new ModelStavkaUgovor(u.getStavke());
        kuf.getjTableStavke().setModel(modelStavke);
    }

    public void osveziTabelu(List<StavkaUgovora> stavke) {
        modelStavke = new ModelStavkaUgovor(stavke);
        kuf.getjTableStavke().setModel(modelStavke);
    }
}
