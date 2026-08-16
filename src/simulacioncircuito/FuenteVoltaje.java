/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simulacioncircuito;

/**
 *
 * @author Admin
 */
public class FuenteVoltaje extends Componente{
   //private double valorRealVolts ;
    public FuenteVoltaje(String nombreIngresado,int nodo1, int nodo2, double valor, String prefijo){
        super(nombreIngresado, nodo1, nodo2, valor, prefijo);         
        //this.valorRealVolts = this.valor*(this.obtenerMultiplicador(prefijo));
    }
    
    
}
