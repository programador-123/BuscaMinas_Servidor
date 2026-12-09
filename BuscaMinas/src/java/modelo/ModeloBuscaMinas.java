/*
 * Clase BuscaMinas
 * Contiene el modelo para el juego del buscaminas
 */
package modelo;

import java.util.Random;

/**
 *
 * @author jose
 */
public class ModeloBuscaMinas {
    public static final int MINA = 100,
                            EXPLOSION = 200;
    
    /**********************************************
    * El contenido de cada casilla se representa con un número de la siguiente forma:
    * 0 - 8 : nº de minas alrededor de la casilla, visible
    * 10 - 18 : nº de minas alrededor de la casilla + 10, no visible (sin levantar aún)
    * 1000 - : Bandera puesta por el jugador para indicar que ahí puede haber una mina
    * 100 : Mina oculta
    * 200 : Explosión, es decir, una mina que ha sido levantada
    ***********************************************/
    private int[][] tablero;
    private int numeroMinas;
    private int numeroMinasEncontradas;
    private int numeroCasillasLevantadas = 0;
    private boolean haExplotado;
    private long milisegundos;
    
    // Constructor
    public ModeloBuscaMinas(int filas, int columnas, int numeroMinas) {
        tablero = new int[filas][columnas];
        this.numeroMinas = numeroMinas;
        numeroMinasEncontradas = 0;
        haExplotado = false;
        milisegundos = System.currentTimeMillis();
        // Colocar minas de forma aleatoria
        Random rand = new Random();
        for (int i = 0; i < numeroMinas; i++) {
            boolean colocada = false;
            while (!colocada) {
                // Intentamos colocarla si no hay ya una mina en esa casilla
                int f = rand.nextInt(tablero.length);
                int c = rand.nextInt(tablero[0].length);
                if (tablero[f][c] != MINA) {
                    tablero[f][c] = MINA;
                    colocada = true;
                }
            }
        }
        

        // Ponemos los números que indican cuántas minas hay alrededor:
        for (int f = 0; f < tablero.length; f++) {
            for (int c = 0; c < tablero[f].length; c++) {
                int numero = 0;
                if (tablero[f][c] != MINA) {
                    // Recorremos las casillas de alrededor:
                    for (int ff = f - 1; ff <= f + 1; ff++) {
                        for (int cc = c - 1; cc <= c + 1; cc++) {
                            if (ff >= 0 && ff < tablero.length &&
                                    cc >= 0 && cc < tablero[f].length && 
                                    tablero[ff][cc] == MINA) {
                                numero++;
                            }
                        }
                    }
                    System.out.println("f " + f + ", c " + c + " -> " + numero);
                    tablero[f][c] = 10 + numero; // Número oculto
                }
            }
        } 
    }
    
    // Para poder pasarle el tablero a la vista
    public int[][] getTablero() {
        return tablero;
    }
    
    // Método para levantar una casilla. Se usará cuando se reciba una pulsación en esas coordenadas
    public void levantar(int fila, int columna) {
        // Por hacer
        if (!haExplotado) {
            
        }
    }
    
    // Método para poner una bandera en esa casilla, si se puede
    public void ponerBandera(int fila, int columna) {
        if (tablero[fila][columna] > 8) {
            tablero[fila][columna] += 1000;
            numeroMinasEncontradas++;
        }        
    }
    
    // Método para quitar una bandera
    public void quitarBandera(int fila, int columna) {
        if (tablero[fila][columna] >= 1000) {
            tablero[fila][columna] -= 1000;
            numeroMinasEncontradas--;
        }
    }
    
    // Consultar si el jugador ha ganado
    public boolean haGanado() {
        return numeroMinasEncontradas == numeroMinas && 
                numeroCasillasLevantadas == tablero.length * tablero[0].length - numeroMinas;
    }
    
    // Consultar si el jugador ha perdido
    public boolean haPerdido() {
        return haExplotado;
    }
    
    // Consultar el número total de minas
    public int getNumeroMinas() {
        return numeroMinas;
    }
    
    // Devuelve el número de casillas marcadas con bandera
    public int getNumeroMinasEncontradas() {
        return numeroMinasEncontradas;
    }
    
    public int getSegundos() {
        return (int)((System.currentTimeMillis() - milisegundos) / 1000);
    }
    
    // Para depuración
    @Override
    public String toString() {
        String res = "";
        for (int i = 0; i < tablero[0].length + 2; i++) {
            res += '-';
        }
        res += '\n';
        for (int f = 0; f < tablero.length; f++) {
            res += '|';
            for (int c = 0; c < tablero[f].length; c++) {
                int n = tablero[f][c];
                if (n == MINA || n == EXPLOSION) {
                    res += "*";
                } else if (n > 1000) {
                    res += 'B';
                } else if (n > 8) {
                    if (n == 10) {
                        res += ' ';
                    } else {
                        res += n - 10;
                    }
                } else if (n == 0) {
                    res += ' ';
                } else {
                    res += n;
                }
            }
            res += '|';
            res += '\n';
        }
        for (int i = 0; i < tablero[0].length + 2; i++) {
            res += '-';
        }
        res += '\n';
        return res;
    }
}
