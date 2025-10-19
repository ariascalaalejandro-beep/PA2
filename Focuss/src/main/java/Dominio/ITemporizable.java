/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dominio;

/**
 *
 * @author Drakyc AlarkaSG
 */
public interface ITemporizable {
    void iniciar();
    void pausar();
    void detener();
    void reiniciar();
    boolean estaCorriendo();
    boolean estaPausado();
}
