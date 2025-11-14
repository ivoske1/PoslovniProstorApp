/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Grad;
import domen.Osoba;
import domen.PoslovniProstor;
import domen.TerminDezurstva;
import domen.Ugovor;
import domen.Zaposleni;
import domen.ZaposleniTermin;
import forme.ServerskaForma;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import operacija.grad.VratiGradSO;
import operacija.osoba.KreirajOsobaSO;
import operacija.osoba.ObrisiOsobaSO;
import operacija.osoba.PretraziOsobaSO;
import operacija.osoba.VratiOsobeSO;
import operacija.osoba.ZapamtiOsobaSO;
import operacija.poslovniprostor.VratiPoslovneProstoreSO;
import operacija.termindezurstva.VratiTerminDezurstvaSO;
import operacija.ugovor.KreirajUgovorSO;
import operacija.ugovor.ObrisiUgovorSO;
import operacija.ugovor.PretraziUgovoreSO;
import operacija.ugovor.VratiUgovorSO;
import operacija.ugovor.ZapamtiUgovorSO;
import operacija.zaposlenitermin.UbaciZaposleniTerminSO;
import operacija.zaposlenitermin.VratiZaposleniTerminSO;
import operacije.zaposleni.PrijaviZaposleniSO;
import operacije.zaposleni.VratiZaposleniSO;

import server.ObradaKlijentskihZahteva;

/**
 *
 * @author lazza
 */
public class Controller {

    private static Controller instance;

    private List<ObradaKlijentskihZahteva> klijenti = new ArrayList<>();
    private List<Zaposleni> onlineZaposleni = new ArrayList<>();
    private ServerskaForma sf;

    private Controller() {
    }

    public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }

    public List<ObradaKlijentskihZahteva> getKlijenti() {
        return klijenti;
    }

    public List<Zaposleni> getOnlineZaposleni() {
        return onlineZaposleni;
    }

    public void osveziOnline() {
        onlineZaposleni = new ArrayList<>();
        sf.setujModel(onlineZaposleni);
    }

    public Zaposleni login(Zaposleni zaposleni) throws Exception {
        if (onlineZaposleni.contains(zaposleni)) {
            return zaposleni;
        }
        PrijaviZaposleniSO loginSO = new PrijaviZaposleniSO();
        loginSO.izvrsi(zaposleni, null);
        return loginSO.getZaposleni();
    }

    public void osveziTabelu(Zaposleni zaposleni) {
        onlineZaposleni.add(zaposleni);
        sf.setujModel(onlineZaposleni);
    }

    public void setSf(ServerskaForma sf) {
        this.sf = sf;
    }

    public void logout(Zaposleni odjavljeni) {
        onlineZaposleni.remove(odjavljeni);
        sf.setujModel(onlineZaposleni);
    }

    public List<Grad> vratiGradove() throws Exception {
        VratiGradSO operacija = new VratiGradSO();
        operacija.izvrsi(null, null);
        return operacija.getGradovi();
    }

    public List<Osoba> vratiOsobe() throws Exception {
        VratiOsobeSO operacija = new VratiOsobeSO();
        operacija.izvrsi(null, null);
        return operacija.getOsobe();
    }

    public int kreirajOsobu(Object kreirajOsobu) throws Exception {
        KreirajOsobaSO operacija = new KreirajOsobaSO();
        operacija.izvrsi(kreirajOsobu, null);
        return operacija.getId();
    }

    public void obrisiOsoba(Osoba brisanjeOsoba) throws Exception {
        ObrisiOsobaSO operacija = new ObrisiOsobaSO();
        operacija.izvrsi(brisanjeOsoba, null);
    }

    public void zapamtiOsoba(Osoba zapamtiOsoba) throws Exception {
        ZapamtiOsobaSO operacija = new ZapamtiOsobaSO();
        operacija.izvrsi(zapamtiOsoba, null);
    }

    public List<Osoba> pretraziOsobe(Map<String, Object> mapaOsobe) throws Exception {
        PretraziOsobaSO operacija = new PretraziOsobaSO();
        operacija.izvrsi(mapaOsobe, null);
        return operacija.getLista();
    }

    public List<Zaposleni> vratiZaposlene() throws Exception {
        VratiZaposleniSO operacija = new VratiZaposleniSO();
        operacija.izvrsi(null, null);
        return operacija.getZaposleni();
    }

    public List<PoslovniProstor> vratiPoslovneProstore() throws Exception {
        VratiPoslovneProstoreSO operacija = new VratiPoslovneProstoreSO();
        operacija.izvrsi(null, null);
        return operacija.getPoslovniProstori();
    }
    public List<ZaposleniTermin> vratiZapTerm() throws Exception {
        VratiZaposleniTerminSO operacija = new VratiZaposleniTerminSO();
        operacija.izvrsi(null, null);
        return operacija.getLista();
    }

    public List<TerminDezurstva> vratiTermine() throws Exception {
        VratiTerminDezurstvaSO operacija = new VratiTerminDezurstvaSO();
        operacija.izvrsi(null, null);
        return operacija.getLista();
    }
    public void ubaciTermin(ZaposleniTermin ubaciZapTerm) throws Exception {
        UbaciZaposleniTerminSO operacija = new UbaciZaposleniTerminSO();
        operacija.izvrsi(ubaciZapTerm, null);
    }

    public List<Ugovor> vratiUgovore() throws Exception{
        VratiUgovorSO operacija = new VratiUgovorSO();
        operacija.izvrsi(null, null);
        return operacija.getLista();
    }

    public List<Ugovor> pretraziUgovore(Map<String, Object> mapa) throws Exception {
        PretraziUgovoreSO operacija = new PretraziUgovoreSO();
        operacija.izvrsi(mapa, null);
        return operacija.getLista();
    }

    public int kreirajUgovor(Object kreirajUg) throws Exception {
        KreirajUgovorSO operacija = new KreirajUgovorSO();
        operacija.izvrsi(kreirajUg, null);
        return operacija.getId();
    }

    public void obrisiUgovor(Ugovor brisanjeUgovor) throws Exception {
        ObrisiUgovorSO operacija = new ObrisiUgovorSO();
        operacija.izvrsi(brisanjeUgovor, null);
    }

    public Ugovor zapamtiUgovor(Map<String, Object> zapamtiUgovor) throws Exception {
        ZapamtiUgovorSO operacija = new ZapamtiUgovorSO();
        operacija.izvrsi(zapamtiUgovor, null);
        return operacija.getU();
    }

}
