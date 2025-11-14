/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form_controllers;

import domen.ZaposleniTermin;
import forms.PrikazZaposleniForma;
import forms.models.ModelZaposleniTermin;
import java.util.List;

public class PrikazZaposleniFormaController {
    private final PrikazZaposleniForma pzf;
    private List<ZaposleniTermin> zaposleniTermini = cordinator.Cordinator.getInstance().getZaposleniTermini();
    private ModelZaposleniTermin model;

    public PrikazZaposleniFormaController(PrikazZaposleniForma pzf) {
        this.pzf = pzf;
        pzf.setLocationRelativeTo(null);
        pzf.setTitle("Prikaz zaposleni");
        popuniTabelu(zaposleniTermini);
        
    }

    public void otvoriFormu() {
        pzf.setVisible(true);
    }

    private void popuniTabelu(List<ZaposleniTermin> zaposleniTermini) {
        model = new ModelZaposleniTermin(zaposleniTermini);
        pzf.getjTableZaposleni().setModel(model);
    }
    
}
