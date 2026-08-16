/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simulacioncircuito;

/**
 *
 * @author Admin
 */
public class Resistencia extends Componente {
    // Atributos   
    protected double corriente;
    //public double valorRealOhms;
    

    // Constructor
    public Resistencia(String nombreIngresado,int nodo1, int nodo2, double valor, String prefijo) {
        super(nombreIngresado, nodo1, nodo2, valor, prefijo);                       
        //this.valorRealOhms = this.valor*(super.obtenerMultiplicador(prefijo));
    }
    
    

    
    // Método para mostrar info de la resistencia
    public double getCorriente(){
        return this.corriente;
    }
    
    public void setCorriente(){
        this.corriente=this.voltaje/this.valorReal;//Por ley de ohm
    }
    
    
    
    
    
    

}
