import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;


public class Selector extends JFrame {
    private int jugadores;
    private List<Ficha> vacias;
    private Trie arbol;
    private Tablero miTablero;

    public Selector() { 
        Trie trie = new Trie();
        Lectura.inicializar(trie);
        arbol = trie;

        // Imprimir las fichas
        //System.out.println("Fichas en el tablero:" + "\n");
        //miTablero.imprimirFichas();
        //miTablero.ImprimeJugadores();
        
        
        List<Ficha> fichasVacias = new ArrayList<>();
        for (int i = 0; i < 225; i++) {
            Ficha fichaparameter = new Ficha(' ', 0, false);
            fichaparameter.setVaciedad(true);
            fichasVacias.add(fichaparameter);
        }

        Object[][] especiales = {                                           //se crean las casillas con bonus
        {"3P", new int[]{0, 7, 14, 105, 119, 210, 217, 224}},
        {"2P", new int[]{16,28,32,42,48,56,64,70,112,154,160,168,176,182,192, 196, 208}},
        {"3L", new int[]{20,24,76,80,84,88,136,140,144,148,200,204}},
        {"2L", new int[]{3,11,36,38,45,52,59,92,96,98,102,108,116,122,126,128,132,165,172,179,186,188,213,221}}
        };

        for (int i = 0; i < 4; i++) {
            String mult = (String) especiales[i][0];
            int[] pos = (int[]) especiales[i][1];
            for(int posicion : pos){
                fichasVacias.get(posicion).bonusPts(mult);
            }
        }
        vacias = fichasVacias;


        setTitle("");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();                                            // Hace que la ventana se ajuste automáticamente al contenido
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);

        Font fuente = new Font("Arial", Font.PLAIN, 30);

        
        

        JTextField etiqueta = new JTextField("Seleccione la cantidad de jugadores");
        JTextField confirmar = new JTextField("");
        JButton Dos = new JButton("2");
        JButton Tres = new JButton("3");
        JButton Cuatro = new JButton("4");
        JButton Aceptar = new JButton("Aceptar");
        Aceptar.setEnabled(false);
        etiqueta.setEditable(false);
        confirmar.setEditable(false);
        etiqueta.setHorizontalAlignment(JTextField.CENTER);
        confirmar.setHorizontalAlignment(JTextField.CENTER);

        Dimension Tam = new Dimension(200, 40);
        etiqueta.setPreferredSize(Tam);
        confirmar.setPreferredSize(Tam);
        Dos.setPreferredSize(Tam);
        Tres.setPreferredSize(Tam);
        Cuatro.setPreferredSize(Tam);
        Aceptar.setPreferredSize(Tam);
        
        confirmar.setFont(fuente);
        etiqueta.setFont(fuente);
        Dos.setFont(fuente);
        Tres.setFont(fuente);
        Cuatro.setFont(fuente);
        Aceptar.setFont(fuente);

        JPanel Botonoes = new JPanel(new GridLayout(6,1));
        Botonoes.add(etiqueta, BorderLayout.CENTER);
        Botonoes.add(Dos, BorderLayout.CENTER);
        Botonoes.add(Tres, BorderLayout.CENTER);
        Botonoes.add(Cuatro, BorderLayout.CENTER);
        Botonoes.add(confirmar, BorderLayout.CENTER);
        Botonoes.add(Aceptar, BorderLayout.CENTER);
        Botonoes.setBackground(Color.BLUE);

        add(Botonoes, BorderLayout.CENTER);

        Dos.addActionListener(e -> {
            jugadores = 2;
            confirmar.setText("Jugar con 2 personas?"); 
            Aceptar.setEnabled(true);
        });

        Tres.addActionListener(e -> {
            jugadores = 3;
            confirmar.setText("Jugar con 3 personas?"); 
            Aceptar.setEnabled(true);
        });

        Cuatro.addActionListener(e -> {
            jugadores = 4;
            confirmar.setText("Jugar con 4 personas?"); 
            Aceptar.setEnabled(true);
        });

        Aceptar.addActionListener(e -> {
            miTablero = new Tablero(jugadores);
            jugar();
            dispose();
        });
    }

    public void jugar() {
        new Orden(miTablero, vacias, arbol);
        
    }
     
}