/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form_controllers;

import domen.Zaposleni;
import forms.GlavnaForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.SwingConstants;

public class GlavnaFormaController {

    private final GlavnaForma gf;
    private Zaposleni ulogovani = cordinator.Cordinator.getInstance().getUlogovani();

    public GlavnaFormaController(GlavnaForma gf) {
        this.gf = gf;
        this.gf.setLocationRelativeTo(null);
        gf.setTitle("Dobrodosli, " + ulogovani);
        addActionListeners();
    }

    private void addActionListeners() {
        gf.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                komunikacija.Komunikacija.getInstance().logout(ulogovani);
                System.exit(0);
            }

        });
        gf.otvoriPrikazOsoba(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cordinator.Cordinator.getInstance().otvoriPrikazOsobaFormu();
            }
        });
        gf.otvoriKreirajOsobu(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cordinator.Cordinator.getInstance().otvoriKreirajOsobaFormu();
            }
        });
        gf.odjava(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                komunikacija.Komunikacija.getInstance().logout(ulogovani);
                cordinator.Cordinator.getInstance().otvoriLoginFormu();
                gf.dispose();
            }

        });
        gf.otvoriPrikazZaposlenih(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cordinator.Cordinator.getInstance().otvoriPrikazZaposleni();
            }
        });
        gf.otvoriUbaciTerminDezurstvaFormu(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cordinator.Cordinator.getInstance().otvoriUbaciFormu();
            }
        });
        gf.otvoriPrikazUgovor(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cordinator.Cordinator.getInstance().otvoriPrikazUgovorFormu();
            }
        });
        gf.otvoriKreirajUgovor(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cordinator.Cordinator.getInstance().otvoriKreirajUgovorFormu();
            }
        });
    }

    public void otvoriFormu() {
        gf.setVisible(true);
    }

}
