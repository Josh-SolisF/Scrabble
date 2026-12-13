import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AtrilGui extends JPanel {
    private JPanel panelTablero;
    private List<Ficha> fichasJugador;
    private List<Guificha> gMano;
    private List<Ficha> copia;

    public AtrilGui(List<Ficha> fichasJugador) {
        this.fichasJugador = fichasJugador;
        this.copia = fichasJugador;                         //Se guarda la lista en caso de que la jugada sea inválida

        JPanel atrilBackground = new JPanel();
        atrilBackground.setBackground(new Color(56, 66, 57)); 

        setLayout(new BorderLayout());

        panelTablero = new JPanel();
        panelTablero.setLayout(new GridLayout(14, 2, 7, 7)); 

        List<Guificha> gMano = new ArrayList<>();  //Se crean las Guifichas que se verán en el atril
        for (Ficha ficha : fichasJugador) {
            ficha.setNueva(true);
            Guificha guificha = new Guificha(ficha, true, false);
            guificha.setPreferredSize(new Dimension(50, 50)); 
            panelTablero.add(guificha);
            gMano.add(guificha);
        }
        this.gMano = gMano;

        JScrollPane scrollPane = new JScrollPane(panelTablero); //Se planeaba hacer un scroll para facilitar la vista
        atrilBackground.add(scrollPane);                           //pero se descartó y ahora se ve como una matriz
        add(atrilBackground, BorderLayout.CENTER);                   //pero se sigue viendo en un JScroll
        
    }

    public List<Ficha> getgMano() {                                             
        List<Ficha> ManoJugador = new ArrayList<>();
        for (Guificha GFicha : gMano) {
            if (!GFicha.getFicha().getVacia()) {
                ManoJugador.add(GFicha.getFicha());
            }
        }
        return ManoJugador;
    }
    public List<Guificha> recuperar(){
        return this.gMano;
    }

    public List<Ficha> repaldo() {                      //Se recupera la lista
        return copia;
    }

    public boolean comparar(){                            //Se asegura de que el jugador haya hecho una jugada
        List<Ficha> Final = getgMano();
        List<Ficha> Inicial = repaldo();
        if(Final.size() != Inicial.size()) { return false;}
        
        for(Ficha Fichas : Inicial){
            if(!Final.contains(Fichas)) {return false;}
        }

        for(Ficha fichas : Final){
            if(!Inicial.contains(fichas)) {return false;}
        }
        return true;

    }

    

    


}
