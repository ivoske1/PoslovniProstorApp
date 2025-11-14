/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package transfer;

import java.io.Serializable;


public class Odgovor implements Serializable{
   private Object odgovor;
    private Operacija operacija;

    public Odgovor() {
    }

    public Odgovor(Operacija operacija, Object odgovor) {
        this.operacija = operacija;
        this.odgovor = odgovor;
    }


    public Object getOdgovor() {
        return odgovor;
    }

    public void setOdgovor(Object odgovor) {
        this.odgovor = odgovor;
    }

    public Operacija getOperacija() {
        return operacija;
    }

    public void setOperacija(Operacija operacija) {
        this.operacija = operacija;
    }
    
}
