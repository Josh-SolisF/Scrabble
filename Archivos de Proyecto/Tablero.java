import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.JOptionPane;

public class Tablero {
    private List<Ficha> mazo;
    private List<Jugador> jugadores;
    private int jugadoractual;
    private int cant;

    public Tablero(int cantJugadores) {
        this.cant = cantJugadores;
        setJugadorActual(0);
        List<Jugador> jugadoresU = new ArrayList<>();
        List<Ficha> fichas = new ArrayList<>();
        Object[][] valores = {                                                             //Se crean todas las letras-fichas
                {'A', 1, 12}, {'E', 1, 12}, {'O', 1, 9}, {'I', 1, 6}, {'S', 1, 6},   //45
                {'N', 1, 5 }, {'L', 1, 4 }, {'R', 1, 5}, {'U', 1, 5}, {'T', 1, 4},   //23
                {'D', 2, 5 }, {'G', 2, 2 }, {'C', 3, 4}, {'B', 3, 2}, {'M', 3, 2},   //15
                {'P', 3, 2 }, {'H', 4, 2 }, {'F', 4, 1}, {'V', 4, 1}, {'Y', 4, 1},   //7
                {'Q', 5, 2 }, {'J', 8, 1 }, {'K', 8, 1}, {'Ñ', 8, 1}, {'W', 8, 1},   //6
                {'X', 8, 1 }, {'Z', 10, 1}                                           //2
        };
        for (int i = 0; i < 27; i++) {
            char letra = (char) valores[i][0];
            int puntos = (int) valores[i][1];
            int cantidad = (int) valores[i][2];
            for (int o = 0; o < cantidad; o++) {
                fichas.add(new Ficha(letra, puntos, false));
            }
        }

        fichas.add(new Ficha('2', 0, true));
        fichas.add(new Ficha('2', 0, true));
        Collections.shuffle(fichas);
        Collections.shuffle(fichas);
        Collections.shuffle(fichas);
        Collections.shuffle(fichas);
        Collections.shuffle(fichas);
        this.mazo = fichas;

        for (int i = 1; i <= cantJugadores; i++) {
            String nombre = (String) JOptionPane.showInputDialog(       ///Ventana para poner el nombre del jugador
                    null,
                    "Introduzca el nombre del jugador " + i + ":",
                    "Nombre del Jugador",
                    JOptionPane.PLAIN_MESSAGE,
                    null, 
                    null,
                    ""
            );

            Jugador Temp = new Jugador(nombre, i);
            Temp.generarMazo(fichas);
            jugadoresU.add(Temp);
        }
        this.jugadores = jugadoresU;
    }
    public int getCant(){
        return cant;
    }
    public List<Ficha> getMazo(){
        return mazo;
    }
    public void setJugadores(List<Jugador> Ordenando){
        this.jugadores = Ordenando;
    }
    public void setMazo(List<Ficha> Actu){
        this.mazo = Actu;
    }
    public List<Jugador> getP(){return jugadores;}

    public void setJugadorActual(int N){
        this.jugadoractual = N%(cant);
    }
    public int actual(){
        return this.jugadoractual;
    }

    public void comer(){                //El jugador come una carta
        int N = jugadoractual;
        Ficha temp = this.mazo.get(0);
        this.mazo.remove(0);
        this.jugadores.get(N).comer(temp);
    }
 
     public Ficha reemplazar(){              //Metodo para intercambiar las fichas al comer
        Ficha temp = this.mazo.get(0);
        this.mazo.remove(0);
        return temp;
    }

    public void agregar(Ficha ficha){        //Insertar al inicio al mazo las fichas que el jugador intercambió
        this.mazo.add(0,ficha);
        return;
    }
    public void meter(Ficha ficha){          //Insertar al final al mazo las fichas que el jugador intercambió
        this.mazo.add(ficha);
        return;
    }

    public void desordenar(){
        Collections.shuffle(this.mazo);
        Collections.shuffle(this.mazo);
        Collections.shuffle(this.mazo);
        Collections.shuffle(this.mazo);
        Collections.shuffle(this.mazo);
    }
    public void imprimirFichas() {
        for (Ficha ficha : mazo) {
            if (ficha.comodin()) {
                System.out.println("Comodin");
            } else {
                System.out.println("Letra: " + ficha.getLetra() + ", Puntos: " + ficha.getPts());
            }
        }
    }

    public void ImprimeJugadores(){
        List<Ficha> temporal = new ArrayList<>();
        for(Jugador player : jugadores){
            System.out.println(player.getNombre() + "\n");
            temporal = player.getMano();
            for(Ficha pieza : temporal){
                if (pieza.comodin()) {
                System.out.println("Comodin");
            } else {
                System.out.println("Letra: " + pieza.getLetra() + ", Puntos: " + pieza.getPts());
            }
            }
        }
    }
    
    
    
    
    
    
    
}
