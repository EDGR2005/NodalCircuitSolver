/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simulacioncircuito;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.*;
import static java.lang.Math.abs;
import java.util.*;



/**
 *
 * @author Admin
 */


public class SimulacionCircuito {

    /**
     * @param args the command line arguments
     */
    
    
    public static void main(String[] args) throws FileNotFoundException, IOException {
        
        //Definimos ruta del archivo donde tenemos guradada la tabla de COmponenetes
        //String ruta = "C:\\Users\\Admin\\Documents\\NetBeansProjects\\simulacionCircuito\\src\\txtTabla\\entrada.txt";
        String ruta = "C:\\Users\\Admin\\Desktop\\simulacionCircuito\\simulacionCircuito\\src\\txtTabla\\entrada.txt";

        
        //Definimos una lista ligada de componentes
        List<Componente> componentes = new ArrayList();
        int resistencias=0;
        
        try(BufferedReader br = new BufferedReader(new FileReader (ruta))){
            String linea;
            boolean primeraLinea = true;
            
            while((linea = br.readLine()) != null){
                if(primeraLinea){
                    primeraLinea = false;
                    continue;
                }
                
                //Dividimos por bloques, son dos tabulaciones
                String[] partes = linea.trim().split("\\t\\t");
                if(partes.length>=5){
                    String nombre = partes[0];
                    int nodo1 = Integer.parseInt(partes[1]);
                    int nodo2 = Integer.parseInt(partes[2]);
                    double valor = Double.parseDouble(partes[3]);
                    String prefijo = partes[4];
                    
                    
                    if(nombre.charAt(0)== 'R'){
                        
                            //Si su nombre empieza con R, e suna resistencia
                         Resistencia currentResistencia = new Resistencia(nombre, nodo1, nodo2, valor, prefijo);
                         
                         //Añadimos el componente a la linked list
                         componentes.add(currentResistencia);
                         
                         resistencias++;
                         
                        }
                         
                         
                        
                    
                    
                    if(nombre.charAt(0)=='V'){                                                
                        //Si no, entonces es una fuente
                        FuenteVoltaje currentFuente = new FuenteVoltaje(nombre, nodo1, nodo2, valor, prefijo);
                        //Añadios la fuente a la lista
                        componentes.add(currentFuente);
                        
                    }
                    if(nombre.charAt(0)=='I'){
                        FuenteCorriente currentFuenteI = new FuenteCorriente(nombre, nodo1, nodo2, valor, prefijo);
                        componentes.add(currentFuenteI);
                    }
                    
                    
                }                       
            }
            
            
            // Mostrar resultados
            for (Componente c : componentes) {
                System.out.println(c.mostrarInfo());
               
            }
            
        }catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
        
        //Encontramos el nodo mayor para saber el tamaño de la matriz, + el numero de fuentes de voltaje
        int maxNodo = 0;
        int numFuentes = 0; //solo es fuentes voltaje

        for (Componente c : componentes) {
            maxNodo = Math.max(maxNodo, Math.max(c.getNodo1(), c.getNodo2()));
            if (c instanceof FuenteVoltaje) {
                numFuentes++;
            }
        }
        
        
        
        
        /*Iterator<Componente> iter = componentes.iterator();
        while (iter.hasNext()) {
            Componente c = iter.next();
            if (c instanceof Resistencia) {
                if (c.getValorReal() == 0.0) {
                    iter.remove(); // ✅ Esto no lanza excepción
                    resistencias--;
                    maxNodo--;
                }
            }
        }*/
        int N = maxNodo; // nodos sin contar tierra
        int M = numFuentes;
        //System.out.println(maxNodo);
        double[][] matrizEntrada = new double[N+M][N+M+1];
        
        //Rellenamos matriz
        
    boolean resistenciasListas = false;
  
     for (Componente c : componentes) {
                if (c instanceof Resistencia) {
                    int nodo1 = c.getNodo1();
                    int nodo2 = c.getNodo2();
                    double g = 1.000 / c.getValorReal(); // conductancia (1/R)
                    

                    for (int i = 0; i < matrizEntrada.length; i++) {
                        int ni = i + 1;

                        // Diagonal: si el nodo está en la resistencia, sumamos g
                        if (nodo1 == ni || nodo2 == ni) {
                            matrizEntrada[i][i] += g;

                        }

                        for (int j = 0; j < matrizEntrada[i].length; j++) {
                            int nj = j + 1;

                            // Fuera de la diagonal: si la resistencia conecta los dos nodos
                            if (i != j && (
                                (nodo1 == ni && nodo2 == nj) ||
                                (nodo1 == nj && nodo2 == ni)
                            )) {
                                matrizEntrada[i][j] += -g;
                            }
                        }
                    }
                }          
    }
    
   
     
     int fuenteIndex = 0; // contador para saber en qué columna poner la fuente

     
    //agregamos fuentes de voltaje
    for (Componente c : componentes) {
        if (c instanceof FuenteVoltaje) {
            for (int i = 0; i < N; i++) { // solo hasta N, porque son nodos
                if (c.getNodo1() == i + 1) {
                    matrizEntrada[i][N + fuenteIndex] = -1; //
                    matrizEntrada[N + fuenteIndex][i] = 1;
                } else if (c.getNodo2() == i + 1) {
                    matrizEntrada[i][N + fuenteIndex] = 1;
                    matrizEntrada[N + fuenteIndex][i] = -1;
                }
                
                
            }
            fuenteIndex++; // Pasamos a la siguiente columna para la próxima fuente
            
        }
    }


    
    // Vector de resultados (última columna de la matriz)
        int a = N + M; // índice de la última columna (término independiente)
        fuenteIndex = 0;

        for (int i = 0; i < matrizEntrada.length; i++) {
            // Para todas las filas (nodos y fuentes)

            if (i < N) {
                // Para los nodos: asumimos que no hay fuente de corriente,
                // así que el valor del vector de resultados es cero
                for(Componente c : componentes){
                    if(c instanceof FuenteCorriente){
                        if(c.getNodo1()==i+1){
                            matrizEntrada[i][a] += c.getValorReal();
                        }
                        if(c.getNodo2()==i+1){
                            matrizEntrada[i][a] -= c.getValorReal();
                        }
                    }else{
                        matrizEntrada[i][a] = 0;
                    }
                }
                

            } else {
                // Para las fuentes de voltaje:
                // buscamos la fuente correspondiente al índice (i - N)
                int indiceFuente = i - N;
                int contador = 0;//1

                for (Componente c : componentes) {
                    if (c instanceof FuenteVoltaje) {
                        if (contador == indiceFuente) {
                            matrizEntrada[i][a] = c.getValorReal();
                            break; // ya encontramos la fuente correspondiente
                        }
                        contador++;
                    }
                }
            }
        }


    

    
    

        
        //Moestramos la matriz
        System.out.println("\n\nMatriz resultante:");
        for (int i = 0; i < matrizEntrada.length; i++) {
            for (int j = 0; j < matrizEntrada[i].length; j++) {
                System.out.printf("[%10.10f] ", matrizEntrada[i][j],"\t"); // ajusta el formato si quieres
            }
            System.out.println(); // Salto de línea al terminar cada fila
        }
        
        
       //LA MATRIZ QUE VAS A USAR PARA EL GAUSS JORDAN, es matrizEntrada

        // Escribimos la matriz en un archivo de texto
    String rutaMatriz = "C:\\Users\\Admin\\Desktop\\simulacionCircuito\\simulacionCircuito\\src\\txtTabla\\Matriz.txt"; //Ruta del archivo creado con la matriz aumentada
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaMatriz))) {
        bw.write(matrizEntrada.length + "\n");
        for (int i = 0; i < matrizEntrada.length; i++) {
            for (int j = 0; j < matrizEntrada[i].length; j++) {
                bw.write(String.format("%10.10f ", matrizEntrada[i][j]));
            }
            //System.out.println();
            bw.newLine(); 
        }
        System.out.println("Matriz reescrita en: " + rutaMatriz);
    } catch (IOException e) {
        System.out.println("Error al escribir el archivo " + e.getMessage());
    }
    
    
    
    //EJECUTAMOS EN PROGRAMA DE C++ QUE CALCULA LA SUMATORIA
        try {
            // Ruta completa del ejecutable
            String rutaCpp = "C:\\Users\\Admin\\Desktop\\simulacionCircuito\\simulacionCircuito\\src\\GaussC\\resolverMatriz.exe";

            // Puedes pasar argumentos también si es necesario
            ProcessBuilder builder = new ProcessBuilder(rutaCpp);

            // Para redirigir errores también a la salida estándar (opcional)
            builder.redirectErrorStream(true);

            // Inicia el proceso
            Process proceso = builder.start();

            // Lee la salida del proceso
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(proceso.getInputStream())
            );

            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println("Salida C++: " + linea);
            }

            int exitCode = proceso.waitFor(); // Espera a que termine
            System.out.println("Código de salida: " + exitCode);

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    
    
    
    
    //Ahora retomammos el vector de solucion del sistema de ecuacione spara determinar el voltaje de cada resistencia
    
    String archivo = "C:\\Users\\Admin\\Desktop\\simulacionCircuito\\simulacionCircuito\\src\\GaussC\\VectorS.txt";
    double[] resultados = new double[N+M];//arreglo de tamaño == total de componentes - fuentes corriente
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            int noLinea=0;
            while ((linea = br.readLine()) != null) {
                // Convertimos la línea a double
                double valor = Double.parseDouble(linea);
                
                resultados[noLinea] = valor;
                noLinea++;
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        
        //Imprimimos vector de solucion
        //Vector de resultados
        System.out.println("Vector de resultados:");
        System.out.println(Arrays.toString(resultados)+"\n");
        
        for(Componente c : componentes){
            for(int i=0; i<resultados.length; i++){
                if(c instanceof Resistencia){
                    if(c.getNodo1()==i+1 && c.getNodo2()==i+2){
                        //Se añadio abs para obtener el valor al voltear el voltimetro, pero el valor real es sin abs
                        c.setVoltaje(abs(resultados[i]-resultados[i+1]));
                    }else{
                        if(c.getNodo1()==i+1 && c.getNodo2()==0){
                            c.setVoltaje(resultados[i]);
                        }
                    }
                }
            }
        }
        
        
        //Mostrar resltados resistencias
        System.out.println("Valores de resistencias");
        for(Componente c : componentes){
            if(c instanceof Resistencia){
                ((Resistencia) c).setCorriente();
                System.out.printf("Voltaje %s: %.4f Volts     con corriente %.6f Amperes%n",
                                c.getNombre(),
                                c.getVoltaje(),
                                ((Resistencia) c).getCorriente());

            }
        }
        
        
 /*       for (Componente c : componentes) {
            if (c instanceof Resistencia) {
                Resistencia r = (Resistencia) c;
                r.setCorriente(); // Calcula la corriente
                String voltajeFormateado = c.formatearConPrefijo(r.getVoltaje(), "V");
                String corrienteFormateada = c.formatearConPrefijo(r.getCorriente(), "A");
                System.out.printf(
                    "Voltaje %s: %s     con corriente %s%n",
                    c.getNombre(),
                    voltajeFormateado,
                    corrienteFormateada
                );
       }
}*/
        
        
        
        
            

   
    }
    
    
     
    
}


