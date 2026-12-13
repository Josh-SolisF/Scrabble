import java.util.ArrayList;
import java.util.List;

public class Revision {
    public char[][] matrizPalabras;
    public List<List<Ficha>> jugadasFichasV;
     public List<List<Ficha>> jugadasFichasH;
    private List<String> palabrasVs;
    private List<String> palabrasHs;

    public Revision(List<List<Ficha>> matrizRevisar){
            char[][] matriz = new char[15][15];
            int i = 0;
            for(List<Ficha> fich : matrizRevisar){
                int o = 0;
                for(Ficha f : fich){
                    matriz[i][o] = f.getLetra();
                    o++;
                }
                i++;
            }
            this.matrizPalabras = matriz;
    }

    public void leerMatriz() { //Pone las palabras encontradas en listas
        palabrasH();
        palabrasV();

        
    }

    public void ImprimePalabra(char[][] matriz) {        //Se creó para verificar la matriz
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("{ ");
            for (int o = 0; o < matriz[i].length; o++) {
                System.out.print(matriz[i][o] + " , ");
            }
            System.out.print(" }" + "\n");
        }
    }

    public boolean Reglas(List<List<Ficha>> temp2){    

        if(matrizPalabras[7][7] == ' ') return false;
        boolean conectados = conectada(matrizPalabras); //Verifica que todas las palabras esten conectadas
        
        if (conectados) {
            System.out.println();
            System.out.println("Todos los elementos están conectados.");
            System.out.println();

            encontrarPalabrasEnColumnas(temp2);  //busca las palabras verticales
            encontrarPalabrasEnFilas(temp2);     //busca las palabras horizontales
            leerMatriz();
            
            return true;
        } else {
            System.out.println();
            System.out.println("No todos los elementos están conectados.");
            System.out.println();
            return false;
        }
    }

    public boolean conectada(char[][] matriz) { //Verifica que todas las palabras esten conectadas
        int filas = matriz.length;
        int columnas = matriz[0].length;
        boolean[][] visitado = new boolean[filas][columnas];

        // Encuentra la posición del primer elemento no vacío
        int inicioFila = -1;
        int inicioColumna = -1;
        outerloop:
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matriz[i][j] != ' ') {
                    inicioFila = i;
                    inicioColumna = j;
                    break outerloop;
                }
            }
        }

        // Si la matriz está vacía, se considera conectada
        if (inicioFila == -1 || inicioColumna == -1) {
            return true;
        }

        // Realiza una búsqueda en profundidad desde la posición inicial
        dfs(matriz, visitado, inicioFila, inicioColumna);

        // Verifica si todos los elementos no vacíos fueron visitados
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (matriz[i][j] != ' ' && !visitado[i][j]) {
                    return false;
                }
            }
        }

        return true;
    }

    public void dfs(char[][] matriz, boolean[][] visitado, int fila, int columna) {  //busqueda de profundidad
        int filas = matriz.length;
        int columnas = matriz[0].length;

        // Marca la posición actual como visitada
        visitado[fila][columna] = true;

        // Explora horizontal y verticalmente (no diagonal)
        int[] dx = {1, -1, 0, 0};  // Movimientos horizontales
        int[] dy = {0, 0, 1, -1};  // Movimientos verticales

        for (int k = 0; k < 4; k++) {
            int nuevaFila = fila + dx[k];
            int nuevaColumna = columna + dy[k];

            // Verifica si la nueva posición está dentro de los límites y si no ha sido visitada
            if (nuevaFila >= 0 && nuevaFila < filas && nuevaColumna >= 0 && nuevaColumna < columnas
                    && matriz[nuevaFila][nuevaColumna] != ' ' && !visitado[nuevaFila][nuevaColumna]) {
                // Llama recursivamente a dfs para la nueva posición
                dfs(matriz, visitado, nuevaFila, nuevaColumna);
            }
        }
    }


    public void encontrarPalabrasEnColumnas(List<List<Ficha>> matrizRevisar) { //busca las palabras verticales
        List<List<Ficha>> jugadas = new ArrayList<>();
    
        for (int columna = 0; columna < matrizRevisar.get(0).size(); columna++) {
            List<Ficha> jugadaActual = new ArrayList<>();
    
            for (int fila = 0; fila < matrizRevisar.size(); fila++) {
                Ficha ficha = matrizRevisar.get(fila).get(columna);
    
                if (!ficha.getVacia()) {
                    // Si hay una ficha, añádela a la palabra actual
                    jugadaActual.add(ficha);
                } else {
                    // Si la casilla está vacía y ya hay fichas, agrega la ficha a la lista
                    if (jugadaActual.size() > 1) {
                        jugadas.add(new ArrayList<>(jugadaActual));
                        jugadaActual = new ArrayList<>();
                    }
                    jugadaActual = new ArrayList<>();
                }
            }
    
            // Si hay una ficha en la última columna, agrégala a la lista
            if (jugadaActual.size() > 1) {
                jugadas.add(new ArrayList<>(jugadaActual));
            }
        }
        this.jugadasFichasV = jugadas;
    }


    public void encontrarPalabrasEnFilas(List<List<Ficha>> matrizRevisar) { //busca las palabras horizontales
        List<List<Ficha>> jugadas = new ArrayList<>();
    
        for (int fila = 0; fila < matrizRevisar.size(); fila++) {
            List<Ficha> jugadaActual = new ArrayList<>();
    
            for (int columna = 0; columna < matrizRevisar.get(fila).size(); columna++) {
                Ficha ficha = matrizRevisar.get(fila).get(columna);
    
                if (!ficha.getVacia()) {
                    // Si hay una ficha, añádela a la palabra actual
                    jugadaActual.add(ficha);
                } else {
                    // Si la casilla está vacía y ya hay fichas, agrega la ficha a la lista
                    if (jugadaActual.size() > 1) {
                        jugadas.add(new ArrayList<>(jugadaActual));
                        jugadaActual = new ArrayList<>();
                    }
                    jugadaActual = new ArrayList<>();
                }
            }
    
            // Si hay una ficha en la última fila, agrégala a la lista
            if (jugadaActual.size() > 1) {
                jugadas.add(new ArrayList<>(jugadaActual));
            }
        }
        this.jugadasFichasH = jugadas;
    }
 
    public int contar(){          //puntos obtenidos por el jugador en este turno
        int multiPalabra = 1;
        int puntos = 0;
        List<List<Ficha>> nuevasPalabras = new ArrayList<>();
        for(List<Ficha> lst : jugadasFichasV){
            for(Ficha fch : lst){
                if(lst.size()<2) break;
                if(fch.getNueva()){ 
                    nuevasPalabras.add(lst);
                    break;}
            }
        }
        for(List<Ficha> lst2 : jugadasFichasH){
            for(Ficha fch2 : lst2){
                if(lst2.size()<2) break;
                if(fch2.getNueva()){ 
                    nuevasPalabras.add(lst2);
                    break;}
            }
        }
        for(List<Ficha> lista : nuevasPalabras){
            imprimePb(lista);
            for(Ficha ficha : lista){
                int bonus = multiplicador(ficha.getBonus());
                if(ficha.getBonus() == "2P"){ multiPalabra *= 2; }
                if(ficha.getBonus() == "3P"){ multiPalabra *= 3; }
                

                int fin = ficha.getPts() * bonus;
                puntos += fin;
            }
            puntos*=multiPalabra;

        }
        apagar(nuevasPalabras);        //Se le quita el bonus a la casilla
        System.out.println("Puntos Ganados: " + puntos);
        return puntos;
    }

    public int multiplicador(String bonus){
        switch (bonus) {
            case "3L":
                return 3;
            case "2L":
                return 2;

            default:
                return 1;
        }
    }


    public void palabrasV() {  //Pone en una lista de strings las palabras verticales

        List<String> palabrasVerticalesTemp = new ArrayList<>();
    
        for (List<Ficha> palabra : jugadasFichasV) {
            StringBuilder palabraActual = new StringBuilder();
            for (Ficha letra : palabra) {
                char caracter = letra.getLetra();
                palabraActual.append(caracter);
            }
            palabrasVerticalesTemp.add(palabraActual.toString());
        }
    
        this.palabrasVs = palabrasVerticalesTemp;
    
        // Imprimir las palabras verticales encontradas
        System.out.println();
        System.out.println("Palabras Verticales encontradas:");
        System.out.println();
        for (String palabra : palabrasVerticalesTemp) {
            System.out.println(palabra);
        }
    }

    public void palabrasH(){   //Pone en una lista de strings las palabras horizontales
    List<String> palabrasHorizontalesTemp = new ArrayList<>();

    for (List<Ficha> palabra : jugadasFichasH) {
        StringBuilder palabraActual = new StringBuilder();
        for (Ficha letra : palabra) {
            char caracter = letra.getLetra();
            palabraActual.append(caracter);
        }
        palabrasHorizontalesTemp.add(palabraActual.toString());
    }

    this.palabrasHs = palabrasHorizontalesTemp;

    // Imprimir las palabras verticales encontradas
    System.out.println();
    System.out.println("Palabras Horizontales encontradas:");
    System.out.println();
    for (String palabra : palabrasHorizontalesTemp) {
        System.out.println(palabra);
    }
}

    public boolean validarPalbras(Trie trie) {            //Se asegura que la palabra esté en el diccionario
        boolean validoVs = true;                           //y que su longitud sea mayor a 1
        if(palabrasVs.size() == 0 && palabrasHs.size() == 0) return false;
        for (String Palabra : palabrasVs) {
            validoVs = trie.buscar(Palabra);
            if (!validoVs){
                System.out.println();
                System.out.println("No valida " + Palabra);break;}
                System.out.println();
        }
        if (validoVs) {
            System.out.println("Palabras Verticales válidas");
            System.out.println();
        } else {
            System.out.println("Palabras Verticales no válidas");
            System.out.println();
        }
    
        boolean validoHs = true;
        for (String Palabra : palabrasHs) {
            validoHs = trie.buscar(Palabra);
            if (!validoHs){
                System.out.println();
                System.out.println("No valida " + Palabra);break;}
                System.out.println();
        }
        if (validoHs) {
            System.out.println();
            System.out.println("Palabras Horizontales válidas");
            System.out.println();
        } else {
            System.out.println("Palabras Horizontales no válidas");
            System.out.println();
        }
        return (validoHs && validoVs);
    }
    
    
    
    public void imprimePb(List<Ficha> Palabra){
        StringBuilder palabra = new StringBuilder();
        for(Ficha letra : Palabra){
            System.out.print(letra.getLetra() + "( " + letra.getNueva() +  " , " + letra.getPts() + " , " + letra.getBonus() + " )" + " ");
            palabra.append(letra.getLetra());
        }
        System.out.println(palabra);
    }

    public void apagar(List<List<Ficha>> listas){  //Quita el bonus
        for(List<Ficha> lista : listas){
            for(Ficha letra : lista){
                letra.bonusPts("");}
        }
    }

    

}
