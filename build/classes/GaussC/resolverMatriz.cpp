#include <stdio.h>
#include <stdlib.h>
#include <math.h>

#define TAM 10

void imprimirMatriz(double matriz[TAM][TAM+1], int n) {
    for(int i = 0; i < n; i++) {
        for(int j = 0; j <= n; j++)
            printf("%10.5f ", matriz[i][j]);
        printf("\n");
    }
    printf("\n");
}

int gaussJordan(double matriz[TAM][TAM+1], double VSolucion[TAM], int n) {
    for (int i = 0; i < n; i++) {
        // Uso de un pivote
        double ElementoM = fabs(matriz[i][i]);
        int FilaM = i;
        for (int k = i+1; k < n; k++) {
            if (fabs(matriz[k][i]) > ElementoM) {
                ElementoM = fabs(matriz[k][i]);
                FilaM = k;
            }
        }
        // Intercambiamos filas
        for (int k = i; k <= n; k++) {
            double temp = matriz[FilaM][k];
            matriz[FilaM][k] = matriz[i][k];
            matriz[i][k] = temp;
        }

        // Si el pivote es cero, el sistema puede no tener solución única
        if (fabs(matriz[i][i]) < 1e-8) {
            printf("No se puede resolver ya que el pivote es cero.\n");
            return 0;
        }

        // Se hace 1 el pivote
        double pivote = matriz[i][i];
        for (int j = 0; j <= n; j++)
            matriz[i][j] /= pivote;

        // Hacer ceros en la columna actual
        for (int k = 0; k < n; k++) {
            if (k != i) {
                double factor = matriz[k][i];
                for (int j = 0; j <= n; j++)
                    matriz[k][j] -= factor * matriz[i][j];
            }
        }
		/*
        // Muestra el resultado en cada paso
        imprimirMatriz(matriz, n);
		*/  
    }

    // Obtenemos las soluciones
    for (int i = 0; i < n; i++)
        VSolucion[i] = matriz[i][n];

    return 1;
}

int main() {
    int n, i, j;
    double matriz[TAM][TAM+1], VSolucion[TAM];
    //ruta de la matriz a resolver
    FILE *archivo = fopen("C:\\Users\\Admin\\Desktop\\simulacionCircuito\\simulacionCircuito\\src\\txtTabla\\Matriz.txt", "r");;


    if (!archivo) {
        printf("No se pudo abrir el archivo \n");
        return 1;
    }

    if (fscanf(archivo, "%d", &n) != 1 || n < 1 || n > TAM) {
        printf("Num de ecuaciones invalido \n");
        fclose(archivo);
        return 1;
    }

    for (i = 0; i < n; i++) {
        for (j = 0; j <= n; j++) {
            if (fscanf(archivo, "%lf", &matriz[i][j]) != 1) {
                printf("No se pudo leer la matriz del archivo \n");
                fclose(archivo);
                return 1;
            }
        }
    }
    fclose(archivo);
	//Mostramos la matriz aumentada
    printf("Matriz aumentada\n");
    imprimirMatriz(matriz, n);

    if (gaussJordan(matriz, VSolucion, n)) {
        printf("Vector solucion:\n");
        for (i = 0; i < n; i++)
            printf("s%d = %.6f\n", i+1, VSolucion[i]);
    } else {
        printf("El sistema no tiene solucion unica.\n");
    }
    //Escribir los resultados en otro archivio txt
    FILE *archivo2 = fopen("C:\\Users\\Admin\\Desktop\\simulacionCircuito\\simulacionCircuito\\src\\GaussC\\VectorS.txt", "w");
	if (!archivo2) {
        printf("No se pudo abrir el archivo.\n");
        return 1;
    }
    int tam = 0;
    while (tam < n){
    	fprintf(archivo2, "%.6f\n", VSolucion[tam]);
    	tam++;	
	}
	fclose(archivo2);
    return 0;
}