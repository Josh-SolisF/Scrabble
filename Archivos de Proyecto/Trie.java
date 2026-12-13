

public class Trie {

    static final int cantidadAlfabeto = 27;

    static class Nodo {
        Nodo[] hijos = new Nodo[cantidadAlfabeto];
        boolean finalPalabra;
        Nodo() {finalPalabra = false;
            for (int i = 0; i < cantidadAlfabeto; i++)
                hijos[i] = null;}
    }

    private Nodo raiz;

    public Trie() {raiz = new Nodo();}

    public void insertar(String insercion) {
        int nivel, indice;
        int longitud = insercion.length();
        Nodo actual = raiz;
        for (nivel = 0; nivel < longitud; nivel++) {
            char caracter = insercion.charAt(nivel);
            indice = getIndice(caracter);
            if (actual.hijos[indice] == null)
                actual.hijos[indice] = new Nodo();
            actual = actual.hijos[indice];}
        actual.finalPalabra = true;
    }

    public boolean buscar(String insercion) {
        int nivel, indice;
        int longitud = insercion.length();
        Nodo actual = raiz;
        for (nivel = 0; nivel < longitud; nivel++) {
            char caracter = insercion.charAt(nivel);
            if (caracter == '2') {// Si encontramos un comodín, continuamos buscando
                boolean encontrado = false;
                for (int i = 0; i < cantidadAlfabeto; i++) {if (actual.hijos[i] != null) {encontrado = buscarDesde(actual.hijos[i], insercion, nivel + 1);
                        if (encontrado) {return true;}}}
                return false; // No se encontró comodín
            } 
            else {indice = getIndice(caracter);
                if (actual.hijos[indice] == null)return false;
                actual = actual.hijos[indice];}}
        return actual.finalPalabra;
    }
    
    private boolean buscarDesde(Nodo nodo, String insercion, int nivel) {
        int longitud = insercion.length();
        for (; nivel < longitud; nivel++) {
            char caracter = insercion.charAt(nivel);
            int indice = getIndice(caracter);
            if (nodo.hijos[indice] == null)return false;
            nodo = nodo.hijos[indice];}
        return nodo.finalPalabra;
    }
    

    static int getIndice(char caracter) {
        if (caracter == 'ñ') {return 26;} 
        else if (caracter >= 'á' && caracter <= 'ú') {return caracter - 'á';} 
        else if (Character.isUpperCase(caracter)) {int indice = Character.toLowerCase(caracter) - 'a';
            return (indice >= 0 && indice < 26) ? indice : 1;} 
        else {int indice = caracter - 'a';
            return (indice >= 0 && indice < 26) ? indice : 1;}
    }
    
    
    
}