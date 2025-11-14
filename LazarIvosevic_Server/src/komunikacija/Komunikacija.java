/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import domen.Grad;
import domen.Osoba;
import domen.TerminDezurstva;
import domen.PoslovniProstor;
import domen.Ugovor;
import domen.Zaposleni;
import domen.ZaposleniTermin;
import java.io.IOException;
import java.net.Socket;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import transfer.Odgovor;
import transfer.Operacija;
import transfer.Posiljalac;
import transfer.Primalac;
import transfer.Zahtev;

public class Komunikacija extends Thread {

    Socket soket;
    private static Komunikacija instance;
    Posiljalac posiljalac;
    Primalac primalac;

    private Komunikacija() {

    }

    public void konekcija() throws IOException {
        soket = new Socket("localhost", 9000);
        posiljalac = new Posiljalac(soket);
        primalac = new Primalac(soket);
        instance.start();

    }

    public static Komunikacija getInstance() {
        if (instance == null) {
            instance = new Komunikacija();

        }
        return instance;
    }

    @Override
    public void run() {
        try {
            while (true) {

                Odgovor so = (Odgovor) primalac.primi();

                if (so == null) {
                    break;
                }
                switch (so.getOperacija()) {
                    case LOGIN:
                        Zaposleni zaposleni = (Zaposleni) so.getOdgovor();
                        cordinator.Cordinator.getInstance().login(zaposleni);
                        break;
                    case GASENJE_SERVERA:
                        cordinator.Cordinator.getInstance().ugasiFormu();
                        break;
                    case VRATI_GRADOVE:
                        List<Grad> sviGradovi = (List<Grad>) so.getOdgovor();
                        cordinator.Cordinator.getInstance().setGradovi(sviGradovi);
                        break;
                    case VRATI_OSOBE:
                        List<Osoba> sviOsobe = (List<Osoba>) so.getOdgovor();
                        cordinator.Cordinator.getInstance().setOsobe(sviOsobe);
                        break;
                    case KREIRAJ_OSOBU:
                        int idOsoba = (int) so.getOdgovor();
                        cordinator.Cordinator.getInstance().kreiranOsoba(idOsoba);
                        break;
                    case OBRISI_OSOBU:
                        boolean uspehBrisanje = (boolean) so.getOdgovor();
                        cordinator.Cordinator.getInstance().uspehBrisanje(uspehBrisanje);
                        break;
                    case PRETRAZI_OSOBE:
                        List<Osoba> pretrazeniOsobe = (List<Osoba>) so.getOdgovor();
                        cordinator.Cordinator.getInstance().pretrazeniOsobe(pretrazeniOsobe);
                        break;
                    case VRATI_ZAPOSLENI:
                        List<Zaposleni> zaposleniSvi = (List<Zaposleni>) so.getOdgovor();
                        cordinator.Cordinator.getInstance().setZaposleni(zaposleniSvi);
                        break;
                    case VRATI_POSLOVNEPROSTORE:
                        List<PoslovniProstor> poslovniProstori = (List<PoslovniProstor>) so.getOdgovor();
                        cordinator.Cordinator.getInstance().setPoslovniProstori(poslovniProstori);
                        break;
                    case VRATI_ZAPOSLENITERMIN:
                        List<ZaposleniTermin> zapTerm = (List<ZaposleniTermin>) so.getOdgovor();
                        cordinator.Cordinator.getInstance().setZaposleniTermini(zapTerm);
                        break;
                    case VRATI_TERMINDEZURSTVA:
                        List<TerminDezurstva> termini = (List<TerminDezurstva>) so.getOdgovor();
                        cordinator.Cordinator.getInstance().setTermini(termini);
                        break;
                    case VRATI_UGOVORE:
                        List<Ugovor> sviUgovori = (List<Ugovor>) so.getOdgovor();
                        cordinator.Cordinator.getInstance().sviUgovori(sviUgovori);
                        break;
                    case PRETRAZI_UGOVORE:
                        List<Ugovor> pretragaUgovor = (List<Ugovor>) so.getOdgovor();
                        cordinator.Cordinator.getInstance().pretragaUgovor(pretragaUgovor);
                        break;
                    case KREIRAJ_UGOVOR:
                        int id = (int) so.getOdgovor();
                        cordinator.Cordinator.getInstance().kreirajUgovor(id);
                        break;
                    case ZAPAMTI_UGOVOR:
                        Ugovor zapamcenUgovor = (Ugovor) so.getOdgovor();
                        cordinator.Cordinator.getInstance().zapamcenUgovor(zapamcenUgovor);
                        break;
                    default:
                        System.out.println("Nepostojeca operacija");
                }
            }
        } catch (Exception e) {
            System.out.println("Giga greska neka");
        }
    }

    public void login(Zaposleni zaposleni) {
        Zahtev z = new Zahtev(Operacija.LOGIN, zaposleni);
        posiljalac.posalji(z);
    }

    public void logout(Zaposleni ulogovani) {
        Zahtev z = new Zahtev(Operacija.LOGOUT, ulogovani);
        posiljalac.posalji(z);
    }

    public void vratiGradove() {
        Zahtev z = new Zahtev(Operacija.VRATI_GRADOVE, null);
        posiljalac.posalji(z);
    }

    public void vratiOsobe() {
        Zahtev z = new Zahtev(Operacija.VRATI_OSOBE, null);
        posiljalac.posalji(z);
    }

    public void kreirajOsobu(Object o) {
        Zahtev z = new Zahtev(Operacija.KREIRAJ_OSOBU, o);
        posiljalac.posalji(z);
    }

    public void izbrisiOsobu(Osoba o) {
        Zahtev z = new Zahtev(Operacija.OBRISI_OSOBU, o);
        posiljalac.posalji(z);
    }

    public void izbrisiOsobuZbogIksa(Osoba o) {
        Zahtev z = new Zahtev(Operacija.OBRISI_OSOBU_IKS, o);
        posiljalac.posalji(z);
    }

    public void zapamtiOsobu(Osoba o) {
        Zahtev z = new Zahtev(Operacija.ZAPAMTI_OSOBU, o);
        posiljalac.posalji(z);
    }

    public void pretraziOsobe(Map<String, Object> mapa) {
        Zahtev z = new Zahtev(Operacija.PRETRAZI_OSOBE, mapa);
        posiljalac.posalji(z);
    }

    public void vratiZaposlene() {
        Zahtev z = new Zahtev(Operacija.VRATI_ZAPOSLENI, null);
        posiljalac.posalji(z);
    }

    public void vratiPoslovneProstore() {
        Zahtev z = new Zahtev(Operacija.VRATI_POSLOVNEPROSTORE, null);
        posiljalac.posalji(z);
    }

    public void vratiZaposleniTermin() {
        Zahtev z = new Zahtev(Operacija.VRATI_ZAPOSLENITERMIN, null);
        posiljalac.posalji(z);
    }

    public void vratiTerminDezurstva() {
        Zahtev z = new Zahtev(Operacija.VRATI_TERMINDEZURSTVA, null);
        posiljalac.posalji(z);
    }

    public void ubaciTermin(ZaposleniTermin zt) {
        Zahtev z = new Zahtev(Operacija.UBACI_TERMIN, zt);
        posiljalac.posalji(z);
    }

    public void vratiUgovore() {
        Zahtev z = new Zahtev(Operacija.VRATI_UGOVORE, null);
        posiljalac.posalji(z);
    }

    public void pretraziUgovore(Map<String, Object> mapa) {
        Zahtev z = new Zahtev(Operacija.PRETRAZI_UGOVORE, mapa);
        posiljalac.posalji(z);
    }

    public void kreirajUgovor(Ugovor kreiranUgovor) {
        Zahtev z = new Zahtev(Operacija.KREIRAJ_UGOVOR, kreiranUgovor);
        posiljalac.posalji(z);
    }

    public void izbrisiUgovor(Ugovor kreiranUgovor) {
        Zahtev z = new Zahtev(Operacija.OBRISI_UGOVOR, kreiranUgovor);
        posiljalac.posalji(z);
    }

    public void zapamtiUgovor(Map<String, Object> mapa) {
        Zahtev z = new Zahtev(Operacija.ZAPAMTI_UGOVOR, mapa);
        posiljalac.posalji(z);
    }
}
