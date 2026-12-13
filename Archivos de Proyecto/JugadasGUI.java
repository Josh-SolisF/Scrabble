import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class JugadasGUI extends JPanel {
    private JPanel jugadas;
    private List<Ficha> vacias;
    private List<Guificha> gJugadas;

    public JugadasGUI(List<Ficha> fichasVacias) {
        setLayout(new BorderLayout());  //Ajustar la matriz

        jugadas = new JPanel(new GridLayout(15,15,5,5));
        List<Guificha> gVacias = new ArrayList<>();
    
        this.vacias = fichasVacias;
        for (int i = 0; i < 225; i++) {
            JPanel panel = new JPanel();
            panel.setLayout(new BorderLayout());  //Ajusta el panel de la GuiFicha
            fichasVacias.get(i).setNueva(false);
            Guificha guificha = new Guificha(fichasVacias.get(i), false, true);
            guificha.setPreferredSize(new Dimension(50, 50));
            

            Object[][] especiales = {                                    //Se asegura que las casilla de bonus sigan existiendo si no se han utilizado
            {"3P", new int[]{0, 7, 14, 105, 119, 210, 217, 224}},
            {"2P", new int[]{16,28,32,42,48,56,64,70,112,154,160,168,176,182,192, 196, 208}},
            {"3L", new int[]{20,24,76,80,84,88,136,140,144,148,200,204}},
            {"2L", new int[]{3,11,36,38,45,52,59,92,96,98,102,108,116,122,126,128,132,165,172,179,186,188,213,221}}
            };
    
            for (int e = 0; e < 4; e++) {
                String mult = (String) especiales[e][0];
                int[] pos = (int[]) especiales[e][1];
                for(int posicion : pos){
                    if(fichasVacias.get(posicion).getVacia()){
                    fichasVacias.get(posicion).bonusPts(mult);
                }
                }
            }


            if(fichasVacias.get(i).getVacia()){ 
                Fondo(guificha);
                }  //Si es vacia, se hace blanca para dejar un espacio para mover fichas
            else{
                guificha.getBoton(false);
            }
            gVacias.add(guificha);                                             
            panel.add(guificha, BorderLayout.CENTER);
            jugadas.add(panel);
        }
        
        this.gJugadas = gVacias;

        add(jugadas, BorderLayout.CENTER);
        //MATRIZ();
    }
    public List<Guificha> getLista(){
        return gJugadas;
    }

    public void Fondo(Guificha guificha){
        String color = guificha.getFicha().getBonus();
        
        switch (color) {
            case "3P":
                guificha.setBackground(new Color(209, 42, 76));
                guificha.setText("3P");
                return;
            case "2P":
                guificha.setBackground(new Color(241, 185, 158));
                guificha.setText("2P");
                return;
            case "3L":
                guificha.setBackground(new Color(55, 120, 214));
                guificha.setText("3L");
                return;
            case "2L":
                guificha.setBackground(new Color(146, 196, 217 ));
                guificha.setText("2L");
                return;

            default:
                guificha.setBackground(new Color(20, 90, 50));
                return;
        }
    }

    public void MATRIZ(){                                    //Solo se hizo para combrobar el estado del tablero
        List<List<Character>> matriz = new ArrayList<>();
        List<Character> filas = new ArrayList<>();
        int o = 0;
        for(Guificha fich : gJugadas){
            if(o%15 == 0) {matriz.add(filas);  filas = new ArrayList<>();}
            Ficha f = fich.getFicha();
            if(f.getVacia()){filas.add('0');}
            else filas.add(f.getLetra());
            o++;
        }
        matriz.add(filas);
        ImpMatriz(matriz);
    }

    public void ImpMatriz(List<List<Character>> matriz){
        for(List<Character> Listas : matriz){
            for(Character Letra : Listas){
                System.out.print(Letra + "    ");
            }
            System.out.println("\n");
        }
    }


    public void interruptor(boolean estado){                  //Se usa para evitar intercambiar fichas del tablero mientras se come
        for(Guificha gui : gJugadas){
            gui.getBoton(estado);
        }
    }




}


