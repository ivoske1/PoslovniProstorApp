/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cordinator;

import domen.Grad;
import domen.Osoba;
import domen.TerminDezurstva;
import domen.PoslovniProstor;
import domen.Ugovor;
import domen.Zaposleni;
import domen.ZaposleniTermin;
import form_controllers.GlavnaFormaController;
import form_controllers.KreirajOsobaFormaController;
import form_controllers.KreirajUgovorFormaController;
import form_controllers.LoginFormaController;
import form_controllers.PrikazOsobaFormaController;
import form_controllers.PrikazUgovorFormaController;
import form_controllers.PrikazZaposleniFormaController;
import form_controllers.UbaciZaposleniTerminFormaController;
import forms.GlavnaForma;
import forms.KreirajOsobaForma;
import forms.KreirajUgovorForma;
import forms.LoginForma;
import forms.PrikazOsobaForma;
import forms.PrikazUgovorForma;
import forms.PrikazZaposleniForma;
import forms.UbaciTerminDezurstvaForma;
import java.util.ArrayList;
import java.util.List;

public class Cordinator {

    private static Cordinator instance;
    private boolean konekcija = false;
    private Zaposleni ulogovani;
    private LoginFormaController lfController;
    private GlavnaFormaController gfController;
    private PrikazOsobaFormaController pofController;
    private KreirajOsobaFormaController kofController;
    private PrikazZaposleniFormaController pzfController;
    private UbaciZaposleniTerminFormaController utdfController;
    private PrikazUgovorFormaController pufController;
    private KreirajUgovorFormaController kufController;

    private List<Grad> gradovi = new ArrayList<>();
    private List<Osoba> osobe = new ArrayList<>();
    private List<Zaposleni> zaposleni = new ArrayList<>();
    private List<PoslovniProstor> poslovniProstori = new ArrayList<>();
    private List<ZaposleniTermin> zaposleniTermini = new ArrayList<>();
    private List<TerminDezurstva> termini = new ArrayList<>();
    private List<Ugovor> ugovori = new ArrayList<>();
    private Grad nepoznatGrad;
    private Zaposleni nepoznatiZaposleni;
    private Osoba nepoznataOsoba;

    private Cordinator() {
    }

    public static Cordinator getInstance() {
        if (instance == null) {
            instance = new cordinator.Cordinator();
        }
        return instance;
    }

    public void otvoriLoginFormu() {
        lfController = new LoginFormaController(new LoginForma());
        lfController.otvoriFormu();
    }

    public void login(Zaposleni zaposleni) {
        lfController.login(zaposleni);
    }

    public Zaposleni getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(Zaposleni ulogovani) {
        this.ulogovani = ulogovani;
    }

    public void otvoriGlavnuFormu() {
        gfController = new GlavnaFormaController(new GlavnaForma());
        gfController.otvoriFormu();
    }

    public void uspostavljenaKonekcija() {
        konekcija = true;
    }

    public boolean isKonekcija() {
        return konekcija;
    }

    public void setKonekcija(boolean konekcija) {
        this.konekcija = konekcija;
    }

    public void ugasiFormu() {
        lfController.ugasiFormu();
    }

    public List<Grad> getGradovi() {
        return gradovi;
    }

    public void setGradovi(List<Grad> gradovi) {

        for (Grad grad : gradovi) {
            if (grad.getNaziv().equals("Nepoznato")) {
                nepoznatGrad = grad;

                break;
            }
        }
        gradovi.remove(nepoznatGrad);
        this.gradovi = gradovi;
    }

    public List<Osoba> getOsobe() {
        return osobe;
    }

    public void setOsobe(List<Osoba> osobe) {
        for (Osoba osoba : osobe) {
            if (osoba.getIme().equals("Nepoznato")) {
                nepoznataOsoba = osoba;

                break;
            }
        }
        osobe.remove(nepoznataOsoba);
        this.osobe = osobe;
    }

    public void otvoriPrikazOsobaFormu() {
        pofController = new PrikazOsobaFormaController(new PrikazOsobaForma());
        pofController.otvoriFormu();
    }

    public void osveziTabeluPrikazOsobaZbogBrisanja() {
        pofController.osveziTabeluPrikazOsobaZbogBrisanja();
    }

    public void otvoriKreirajOsobaFormu() {
        kofController = new KreirajOsobaFormaController(new KreirajOsobaForma(), null);
        kofController.otvoriFormu();
    }

    public void kreiranOsoba(int idOsoba) {
        kofController.kreiranOsoba(idOsoba);
    }

    public void uspehBrisanje(boolean uspehBrisanje) {
        kofController.brisanjeUspesno(uspehBrisanje);
    }

    public Grad getNepoznatGrad() {
        return nepoznatGrad;
    }

    public void osveziTabeluOsobeZbogIzmene(Osoba o) {
        pofController.osveziTabeluPrikazOsobaZbogIzmene(o);
    }

    public void otvoriPregledOsoba(Osoba o) {
        kofController = new KreirajOsobaFormaController(new KreirajOsobaForma(), o);
        kofController.otvoriFormu();
    }

    public void pretrazeniOsobe(List<Osoba> pretrazeniOsobe) {
        pofController.pretrazeniOsobe(pretrazeniOsobe);
    }


    public void setZaposleni(List<Zaposleni> zaposleni) {
        for (Zaposleni zaposlen : zaposleni) {
            if (zaposlen.getIme().equals("Nepoznato")) {
                nepoznatiZaposleni = zaposlen;

                break;
            }
        }
        zaposleni.remove(nepoznatiZaposleni);
        this.zaposleni = zaposleni;
    }

    public List<Zaposleni> getZaposleni() {
        return zaposleni;
    }

    public List<PoslovniProstor> getPoslovniProstori() {
        return poslovniProstori;
    }

    public void setPoslovniProstori(List<PoslovniProstor> poslovniProstori) {
        this.poslovniProstori = poslovniProstori;
    }

    public Zaposleni getNepoznatiZaposleni() {
        return nepoznatiZaposleni;
    }

    public Osoba getNepoznataOsoba() {
        return nepoznataOsoba;
    }


    public void setZaposleniTermini(List<ZaposleniTermin> zaposleniTermini) {
        this.zaposleniTermini = zaposleniTermini;
    }

    public List<ZaposleniTermin> getZaposleniTermini() {
        return zaposleniTermini;
    }


    public List<TerminDezurstva> getTermini() {
        return termini;
    }

    public void setTermini(List<TerminDezurstva> termini) {
        this.termini = termini;
    }
    public void otvoriPrikazZaposleni() {
        pzfController = new PrikazZaposleniFormaController(new PrikazZaposleniForma());
        pzfController.otvoriFormu();
    }
    public void otvoriUbaciFormu() {
        utdfController = new UbaciZaposleniTerminFormaController(new UbaciTerminDezurstvaForma());
        utdfController.otvoriFormu();
    }
    public void otvoriPrikazUgovorFormu() {
        pufController = new PrikazUgovorFormaController(new PrikazUgovorForma());
        pufController.otvoriFormu();
    }
    public void otvoriKreirajUgovorFormu() {
        kufController = new KreirajUgovorFormaController(new KreirajUgovorForma(), null);
        kufController.otvoriFormu();
    }

    public void sviUgovori(List<Ugovor> sviUgovori) {
        ugovori = sviUgovori;
    }

    public List<Ugovor> getUgovori() {
        return ugovori;
    }

    public void otvoriPromeniUgovor(Ugovor u) {
        kufController = new KreirajUgovorFormaController(new KreirajUgovorForma(), u);
        kufController.otvoriFormu();
    }

    public void pretragaUgovor(List<Ugovor> pretragaUgovor) {
        pufController.pretragaUgovor(pretragaUgovor);
    }

    public void kreirajUgovor(int id) {
        kufController.kreiranUgovor(id);
    }

    public void osveziPrikazUgovora(Ugovor u) {
        pufController.osveziTabelu(u);
    }

    public void zapamcenUgovor(Ugovor zapamcenUgovor) {
        if (ugovori.contains(zapamcenUgovor)) {
            int id = ugovori.indexOf(zapamcenUgovor);
            ugovori.set(id, zapamcenUgovor);
        }else{
            ugovori.add(zapamcenUgovor);
        }
    }
    
}
