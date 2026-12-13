import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Orden extends JFrame {
    private int cant;
    private boolean repetida;
    private List<Character> salidas;

    public Orden(Tablero miTablero, List<Ficha> vacias, Trie arbol) {
        List<Character> salidasU = new ArrayList<>();
        salidas = salidasU;                             //Mete en una lista de objetos una dupla de jugador y el valor ascii de la letra de 
        repetida = false;                                                                                          //una ficha del tablero
        this.cant = miTablero.getCant();
        Object[][] aOrdenar = new Object[cant][2];

        for (int i = 0; i < cant; i++) {
            aOrdenar[i][0] = miTablero.getP().get(i);

            if(yaEn(miTablero.getMazo().get(i).getLetra())){ repetida = true;};
            salidas.add(miTablero.getMazo().get(i).getLetra());

            int ascii = (int) miTablero.getMazo().get(i).getLetra();
            aOrdenar[i][1] = ascii;
        }

        Arrays.sort(aOrdenar, Comparator.comparingInt(o -> (int) o[1]));                    //Ordena lal ista según el valor ascii de la letra

        

        setTitle("Posiciones");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        JPanel Tabla = new JPanel(new GridLayout(cant,3));
        Font fuente = new Font("Arial", Font.PLAIN, 20);


        JButton Listo = new JButton("Jugar");
        JButton Reiniciar = new JButton("Otra vez");               //Este botn se usará si alguna ficha se repite a la hora de elegir posiciones

        Dimension Tam = new Dimension(200, 40);
        Listo.setPreferredSize(Tam);
        Reiniciar.setPreferredSize(Tam);                    


        Listo.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> {
                new Thread(() -> {
                    new ScrabbleGUI(miTablero, vacias, arbol).setVisible(true);
                }).start();
            });
            remove(Listo);

        });
        Reiniciar.addActionListener(e -> {
            miTablero.desordenar();                          //Se desordena el mazo para que no salgan mismos resultados
            new Orden(miTablero, vacias, arbol);              //Se inicia la clase otra vez 
            dispose();                                     //Se cierra la vantana actual
        });




        for (int i = 0; i < cant; i++) {                                   //Se crea la interfaz donde se veran las letras y el jugador correspondiente
            JLabel pos = new JLabel(String.valueOf("         " + (i + 1)));
            pos.setFont(fuente);
            Tabla.add(pos);

            JLabel persona = new JLabel(((Jugador) aOrdenar[i][0]).getNombre());
            persona.setFont(fuente);
            Tabla.add(persona);

            JButton mostrar = new JButton("Mostrar Letra");
            int temp = i;  // Necesario para hacer la variable final
            mostrar.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int ascii2 = (int) aOrdenar[temp][1];
                    char letra = (char) ascii2;
                    mostrar.setText(String.valueOf(letra));
                }
            });
            Tabla.add(mostrar);
        }
        add(Tabla, BorderLayout.CENTER);

        

        // Crear la lista definitiva y asignarla a miTablero
        List<Jugador> definitiva = new ArrayList<>();
        for (int j = 0; j < cant; j++) {
            definitiva.add((Jugador) aOrdenar[j][0]);
        }
        miTablero.setJugadores(definitiva);

        setVisible(true);
        if(repetida){add(Reiniciar, BorderLayout.SOUTH);}
        else{add(Listo, BorderLayout.SOUTH);}
        
    }



    public boolean yaEn(char letra){               //metodo para ver si alguna ficha está repetida
        for(char ltra : salidas){
            if(letra == ltra) return true;
        }
        
        return false;
    }
}
