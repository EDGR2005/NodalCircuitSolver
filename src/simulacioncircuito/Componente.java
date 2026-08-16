/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simulacioncircuito;

/**
 *
 * @author Admin
 */
public class Componente {
    // Atributos
    protected String nombre;
    protected double valor;
    protected int nodo1;
    protected int nodo2;
    protected String prefijo;
    protected double valorReal;
    
    protected double voltaje;
    
    
    public Componente(String nombreIngresado,int nodo1, int nodo2, double valor, String prefijo){
        this.nombre = nombreIngresado;
        this.valor = valor;
        this.nodo1 = nodo1;
        this.nodo2 = nodo2;
        this.prefijo = prefijo;
        this.valorReal = valor*this.obtenerMultiplicador(prefijo);
    }
    
    
    
     // Getters
    public String getNombre() {
        return nombre;
    }

    public double getValor() {
        return valor;
    }
    
    public double getValorReal() {
        return valorReal;
    }

    public int getNodo1() {
        return nodo1;
    }

    public int getNodo2() {
        return nodo2;
    }

    public String getPrefijo() {
        return prefijo;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setNodo1(int nodo1) {
        this.nodo1 = nodo1;
    }

    public void setNodo2(int nodo2) {
        this.nodo2 = nodo2;
    }

    public void setPrefijo(String prefijo) {
        this.prefijo = prefijo;
    }
    
    public void setVoltaje(double difVoltaje) {
        this.voltaje = difVoltaje;
    }
    
    public double getVoltaje() {
        return this.voltaje;
    }
    

    // Método para mostrar datos
    public String mostrarInfo() {
        return "Componente{" +
                "nombre='" + nombre + '\'' +
                ", valor=" + valor +
                ", prefijo='" + prefijo + '\'' +
                ", nodo1=" + nodo1 +
                ", nodo2=" + nodo2 +
                '}';
    }
    
    
    
    
    
    
    public double obtenerMultiplicador(String prefijo) {
        switch (prefijo) {
            case "T": return 1e12;
            case "G": return 1e9;
            case "M": return 1e6;
            case "k": return 1e3;
            case "h": return 1e2;
            case "da": return 1e1;
            case "1":  return 1;     // unidad base (sin prefijo)
            case "d": return 1e-1;
            case "c": return 1e-2;
            case "m": return 1e-3;
            case "u": // o "µ"
            case "µ": return 1e-6;
            case "n": return 1e-9;
            case "p": return 1e-12;
            default:
                System.out.println("Prefijo no reconocido: " + prefijo);
                return 1; // valor por defecto
        }
    }
    
    public static String formatearConPrefijo(double valor, String unidad) {
        String[] prefijos = {"p", "n", "u", "m", "", "k", "M", "G"};
        double[] factores = {1e-12, 1e-9, 1e-6, 1e-3, 1, 1e3, 1e6, 1e9};
        int index = 4; // "" (sin prefijo)
        double absValor = Math.abs(valor);
        if (absValor == 0) return "0 " + unidad;

        for (int i = factores.length - 1; i >= 0; i--) {
            if (absValor >= factores[i]) {
                index = i;
                break;
            }
        }
        double valorAjustado = valor / factores[index];
        return String.format("%.3f %s%s", valorAjustado, prefijos[index], unidad);
    }
    
    
    
}
