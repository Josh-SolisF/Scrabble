import java.util.ArrayList;
import java.util.List;

public class Jugador{                                   //Se crea el jugador
    private String nombre;
    private int numero;        //Posicion de jugadores
    private List<Ficha> mano;  //Fichas actuales del jugador
    private int puntuacion;    //Puntuación que el jugador va obteniendo
    private boolean vacio;

    public Jugador(String nombreU, int numeroU){
        List<Ficha> fichas = new ArrayList<>();
        this.mano = fichas;
        this.nombre = nombreU;
        this.numero = numeroU;
    }

    public List<Ficha> generarMazo(List<Ficha> temp){
        for(int i = 0; i<7; i++){
            Ficha ficha = temp.get(0);
            mano.add(ficha);
            temp.remove(0);
        }
        return temp;
    }
    public void setVacia(boolean bol){this.vacio = bol;} 
    public boolean vaciedad(){return vacio;} 
    
    public void reiniciarMano(){
        List<Ficha> Nueva = new ArrayList<>();
        this.mano = Nueva;
    }
    public List<Ficha> getMano(){return mano;} //Obtiene la mano actual del jugador
    public int getNum(){return numero;}        //Se obtiene que numero de jugador es 
    public String getNombre(){return nombre;}  //Se obtiene el nombre
    public void setNombre(String nombreset){this.nombre = nombreset;}

    public void comer(Ficha temp){             //Se utiliza desde tablero despues de presionar el botón "comer"
        this.mano.add(temp);
    }

    public void setMano(List<Ficha> Manu){
        this.mano = Manu;
    }

    public void setPuntaje(int puntos){    //Suma puntos obtenido sal puntaje total del jugador
        this.puntuacion+=puntos;
    }
    public int getPuntaje(){               
        return this.puntuacion;
    }
    public void puntajeFinal(int puntos){  //Puntaje final, sobrescribe el actual para establecer los puntos negativos del atril
        this.puntuacion = puntos;
    }


}
