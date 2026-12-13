import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Lectura {
    static public void inicializar(Trie trie) {
        String nombreArchivo = "Diccionario.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {         //Lee el archivo "Diccionario.txt" 
            String line;                                                                                    //y insertas las palabras en un trie
            while ((line = br.readLine()) != null) {
                String palabra = line.trim();
                if(palabra.length() > 1){
                trie.insertar(palabra);}
            }
        } 
        catch (IOException e) {e.printStackTrace();}}
}