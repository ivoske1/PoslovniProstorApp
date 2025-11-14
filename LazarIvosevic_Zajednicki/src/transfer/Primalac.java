/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package transfer;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.Socket;
import java.net.SocketException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Primalac {
    Socket s;
    public Primalac(Socket s) {
        this.s = s;
    }
    public Object primi() {
        try {
            ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
            return ois.readObject();
        } catch (SocketException e) {
            if (e.getMessage().contains("Connection reset")) {
                return null; 
            } else {
                try {
                    throw e; 
                } catch (SocketException ex) {
                    Logger.getLogger(Primalac.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        } catch (EOFException e) {
            return null;
        } catch (IOException ex) {
            Logger.getLogger(Primalac.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Primalac.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

}
