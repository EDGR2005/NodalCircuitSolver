/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simulacioncircuito;

/**
 *
 * @author Admin
 */
public class matrizCircuito {
    private double[][] matriz;

    public matrizCircuito(int n) {
        matriz = new double[n][n];
        // Java ya inicializa en 0.0, así que no necesitas hacerlo manualmente
    }

    public void setValor(int fila, int columna, double valor) {
        matriz[fila][columna] = valor;
    }

    public double getValor(int fila, int columna) {
        return matriz[fila][columna];
    }

    public void imprimirMatriz() {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public int getTamaño() {
        return matriz.length;
    }
    
    public void gaussJordan(matrizCircuito currentMatriz){
        
        
        //Ahora aplicamos Gauss Jordan

    }
}