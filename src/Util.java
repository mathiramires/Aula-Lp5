
import javax.swing.JTextField;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author u13197823966
 */
public class Util {
    public void habilitar(JTextField... components) {
        for (int i = 0; i < components.length; i++) {
            components[i].setEnabled(false);
        }
    }
}
