import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Bolsa extends JPanel {
    private JPanel panelTablero;
    private Tablero tablero;
    private List<Ficha> respaldo;
    private AtrilGui atrilGui;

    private List<Guificha> gMano;

    public Bolsa(Tablero tableroU,AtrilGui atrilGuiU) {
        this.tablero = tableroU;                    
        this.atrilGui = atrilGuiU;
        JPanel atrilBackground = new JPanel();
        atrilBackground.setBackground(new Color(56, 66, 57)); 

        setLayout(new BorderLayout());

        panelTablero = new JPanel();
        panelTablero.setLayout(new GridLayout(1, 30, 5, 10)); 

        List<Guificha> guMano = new ArrayList<>();  //Se crean las Guifichas vacías que se verán en la "bolsa"
        List<Ficha> respaldoU = new ArrayList<>();
        for (int i = 0; i<7 ; i++) {
            Ficha ficha = new Ficha(' ', 0, false);
            ficha.setVaciedad(true);
            respaldoU.add(ficha);
            Guificha guificha = new Guificha(ficha, true, false);
            guificha.setPreferredSize(new Dimension(50, 50)); 
            panelTablero.add(guificha);
            guMano.add(guificha);
        }
        this.respaldo = respaldoU;
        this.gMano = guMano;

        JScrollPane scrollPane = new JScrollPane(panelTablero); //Se planeaba hacer un scroll para facilitar la vista
        atrilBackground.add(scrollPane);                           //pero se descartó y ahora se ve como una matriz
        add(atrilBackground, BorderLayout.CENTER);                   //pero se sigue viendo en un JScroll
        
    }

    public List<Ficha> getgMano() {                                //Obtener las guifichas actuales             
        List<Ficha> ManoJugador = new ArrayList<>();
        for (Guificha GFicha : gMano) {
            if (!GFicha.getFicha().getVacia()) {
                ManoJugador.add(GFicha.getFicha());
            }
        }
        return ManoJugador;
    }

    public List<Ficha> repaldo(){
        return this.respaldo;
    }

    public boolean comparar(){                            //Se asegura de que el jugador haya hecho una jugada
        for(Guificha vacias : gMano){
            if(!vacias.getFicha().getVacia()) return false;
        }
        return true;
    }

    public void cambiar() {                               //quita las guifichas vacias y dejas las que el usuario eligió
    List<Guificha> fichasEnMano = gMano.stream()
            .filter(gui -> !gui.getFicha().getVacia())
            .collect(Collectors.toList());
    for (Guificha guiF : fichasEnMano) {
        Ficha ficha = tablero.reemplazar();
        tablero.meter(guiF.getFicha()); // Devolver la ficha original al tablero antes de intercambiar
        guiF.intercambiarFichas(guiF, new Guificha(ficha, true, false));
    }
    this.gMano = fichasEnMano;
}

    public List<Ficha> completar() {             //intercambia las fichas elegidas del usaurio desde el tablero
    List<Guificha> fichasEnAtril = atrilGui.recuperar();
    int i = 0;

    for (Guificha gui : fichasEnAtril) {
        if (gui.getFicha().getVacia()) {
            gui.intercambiarFichas(gui, gMano.get(i));
            i++;
        }
    }
    List<Ficha> definitiva = new ArrayList<>();
    for(Guificha temp : fichasEnAtril){
        definitiva.add(temp.getFicha());
    }
    return definitiva;
}



    

    

    


}
