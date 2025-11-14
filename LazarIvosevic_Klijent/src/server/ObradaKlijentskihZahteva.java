/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import domen.Grad;
import domen.Osoba;
import domen.PoslovniProstor;
import domen.TerminDezurstva;
import domen.Ugovor;
import domen.Zaposleni;
import domen.ZaposleniTermin;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.SQLException;
import java.util.ArrayList;
import transfer.Odgovor;
import transfer.Operacija;
import transfer.Posiljalac;
import transfer.Primalac;
import transfer.Zahtev;

public class ObradaKlijentskihZahteva extends Thread {

    Socket klijentskiSoket;
    Server server;
    Posiljalac posiljalac;
    Primalac primalac;
    private boolean radi = true;

    public ObradaKlijentskihZahteva(Socket klijentskiSoket, Server server) {
        this.klijentskiSoket = klijentskiSoket;
        this.server = server;
        posiljalac = new Posiljalac(klijentskiSoket);
        primalac = new Primalac(klijentskiSoket);
    }

    @Override
    public void run() {
        while (radi) {
            if (klijentskiSoket.isClosed()) {
                break;
            }

            Zahtev zahtev;
            zahtev = (Zahtev) primalac.primi();

            if (zahtev == null) {
                System.out.println("Klijent se iskljucio.");
                break;
            }
            switch (zahtev.getOperacija()) {
                case LOGIN:
                    try {
                    Zaposleni zaposleni = (Zaposleni) zahtev.getParametar();
                    zaposleni = controller.Controller.getInstance().login(zaposleni);
                    if (zaposleni != null && zaposleni.getIdZaposleni() != 0) {
                        controller.Controller.getInstance().osveziTabelu(zaposleni);
                    }
                    obavestiKlijenta(Operacija.LOGIN, zaposleni);
                } catch (Exception ex) {
                    Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                }
                break;
                case LOGOUT:
                    Zaposleni odjavljeni = (Zaposleni) zahtev.getParametar();
                    controller.Controller.getInstance().logout(odjavljeni);
                    controller.Controller.getInstance().getKlijenti().remove(this);
                    break;
                case VRATI_GRADOVE:
                    List<Grad> sviGradovi = new ArrayList<>();
                    try {
                        sviGradovi = controller.Controller.getInstance().vratiGradove();
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    obavestiKlijenta(Operacija.VRATI_GRADOVE, sviGradovi);
                    break;
                case VRATI_OSOBE:
                    List<Osoba> sviOsobe = new ArrayList<>();
                    try {
                        sviOsobe = controller.Controller.getInstance().vratiOsobe();
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    obavestiKlijenta(Operacija.VRATI_OSOBE, sviOsobe);
                    break;
                case KREIRAJ_OSOBU:
                    Object kreirajOsoba = zahtev.getParametar();
                    int idOsoba = -1;
                    try {
                        idOsoba = controller.Controller.getInstance().kreirajOsobu(kreirajOsoba);
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    obavestiKlijenta(Operacija.KREIRAJ_OSOBU, idOsoba);
                    break;
                case OBRISI_OSOBU:
                    Osoba brisanjeOsoba = (Osoba) zahtev.getParametar();
                    boolean uspeh = false;
                    try {
                        controller.Controller.getInstance().obrisiOsoba(brisanjeOsoba);
                        uspeh = true;
                    } catch (Exception ex) {

                    }
                    obavestiKlijenta(Operacija.OBRISI_OSOBU, uspeh);

                    break;
                case OBRISI_OSOBU_IKS:
                    Osoba brisanjeOsobaIks = (Osoba) zahtev.getParametar();
                    try {
                        controller.Controller.getInstance().obrisiOsoba(brisanjeOsobaIks);
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    break;
                case ZAPAMTI_OSOBU:
                    Osoba zapamtiOsoba = (Osoba) zahtev.getParametar();
                    try {
                        controller.Controller.getInstance().zapamtiOsoba(zapamtiOsoba);
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    break;
                case PRETRAZI_OSOBE:
                    Map<String, Object> mapaOsoba = (Map<String, Object>) zahtev.getParametar();
                    List<Osoba> pretrazeniOsobe = new ArrayList<>();
                    try {
                        pretrazeniOsobe = controller.Controller.getInstance().pretraziOsobe(mapaOsoba);
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    obavestiKlijenta(Operacija.PRETRAZI_OSOBE, pretrazeniOsobe);
                    break;
                case VRATI_ZAPOSLENI:
                    List<Zaposleni> sviZaposleni = new ArrayList<>();
                    try {
                        sviZaposleni = controller.Controller.getInstance().vratiZaposlene();
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    obavestiKlijenta(Operacija.VRATI_ZAPOSLENI, sviZaposleni);
                    break;
                case VRATI_POSLOVNEPROSTORE:
                    List<PoslovniProstor> sviPoslovniProstori = new ArrayList<>();
                    try {
                        sviPoslovniProstori = controller.Controller.getInstance().vratiPoslovneProstore();
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    obavestiKlijenta(Operacija.VRATI_POSLOVNEPROSTORE, sviPoslovniProstori);
                    break;
                case VRATI_ZAPOSLENITERMIN:
                    List<ZaposleniTermin> sviZapTerm = new ArrayList<>();
                    try {
                        sviZapTerm = controller.Controller.getInstance().vratiZapTerm();
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    obavestiKlijenta(Operacija.VRATI_ZAPOSLENITERMIN, sviZapTerm);
                    break;
                case VRATI_TERMINDEZURSTVA:
                    List<TerminDezurstva> sviTermini = new ArrayList<>();
                    try {
                        sviTermini = controller.Controller.getInstance().vratiTermine();
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    obavestiKlijenta(Operacija.VRATI_TERMINDEZURSTVA, sviTermini);
                    break;
                case UBACI_TERMIN:
                    ZaposleniTermin ubaciZapTerm = (ZaposleniTermin) zahtev.getParametar();
                    try {
                        controller.Controller.getInstance().ubaciTermin(ubaciZapTerm);
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    break;
                case VRATI_UGOVORE:
                    List<Ugovor> ugovori = new ArrayList<>();
                    try {
                        ugovori = controller.Controller.getInstance().vratiUgovore();
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    obavestiKlijenta(Operacija.VRATI_UGOVORE, ugovori);
                    break;
                case PRETRAZI_UGOVORE:
                    List<Ugovor> pretragaUgovori = new ArrayList<>();
                    Map<String, Object> mapa = (Map<String, Object>) zahtev.getParametar();
                    try {
                        pretragaUgovori = controller.Controller.getInstance().pretraziUgovore(mapa);
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    obavestiKlijenta(Operacija.PRETRAZI_UGOVORE, pretragaUgovori);
                    break;
                case KREIRAJ_UGOVOR:
                    Object kreirajUg = zahtev.getParametar();
                    int idUgovor = -1;
                    try {
                        idUgovor = controller.Controller.getInstance().kreirajUgovor(kreirajUg);
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    obavestiKlijenta(Operacija.KREIRAJ_UGOVOR, idUgovor);
                    break;
                case OBRISI_UGOVOR:
                    Ugovor brisanjeUgovor = (Ugovor) zahtev.getParametar();
                    try {
                        controller.Controller.getInstance().obrisiUgovor(brisanjeUgovor);
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    break;
                case ZAPAMTI_UGOVOR:
                    Map<String, Object> zapamtiUgovor = (Map<String, Object>) zahtev.getParametar();
                    Ugovor promenjeno = null;
                    try {
                        promenjeno = controller.Controller.getInstance().zapamtiUgovor(zapamtiUgovor);
                    } catch (Exception ex) {
                        Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    obavestiKlijenta(Operacija.ZAPAMTI_UGOVOR, promenjeno);
                    break;
                default:
                    System.out.println("Ne postoji ta operacija!");
            }
        }
        zaustaviNit();

    }

    public void obavestiKlijenta(Operacija operacija, Object odgovor) {
        Odgovor so = new Odgovor(operacija, odgovor);
        posiljalac.posalji(so);
    }

    public void zaustaviNit() {
        radi = false;
        try {
            if (!klijentskiSoket.isClosed() && !klijentskiSoket.isClosed()) {
                klijentskiSoket.shutdownInput();
                klijentskiSoket.shutdownOutput();
                klijentskiSoket.close();

            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

}
