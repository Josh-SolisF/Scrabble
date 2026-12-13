import javax.swing.*;
import java.awt.*;
import java.util.List;
import javax.swing.border.LineBorder;


public class VentanaPuntaje extends JFrame {

    public VentanaPuntaje(List<Jugador> listaJuga,  Tablero TableroU) { 
        setTitle("Puntaje");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();                                            // Hace que la ventana se ajuste automáticamente al contenido
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);
        JPanel panel = new JPanel(new GridLayout(listaJuga.size(), 3));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); 
        add(panel);

        VentanaGanador ventanaGanador = new VentanaGanador(listaJuga.get(0), TableroU, VentanaPuntaje.this);

        add(ventanaGanador, BorderLayout.SOUTH);

        
        Font fuente = new Font("Arial", Font.PLAIN, 30); 

        // Muestra los nombres de los jugadores y sus puntajes
        for (int i = 0; i < listaJuga.size(); i++) {
            Jugador jugador = listaJuga.get(i);
            JLabel PanelNombres = new JLabel(jugador.getNombre());
            PanelNombres.setFont(fuente);
            PanelNombres.setHorizontalAlignment(SwingConstants.CENTER);
            JLabel PanelPuntajes = new JLabel("Puntos Totales: " + Integer.toString(jugador.getPuntaje()));

            PanelPuntajes.setFont(fuente);
            PanelPuntajes.setHorizontalAlignment(SwingConstants.CENTER);

            JPanel Tabla = new JPanel(new GridLayout(3, 1));

            Tabla.add(PanelNombres);
            Tabla.add(PanelPuntajes);
            Tabla.setBorder(new LineBorder(Color.BLACK));

            panel.add(Tabla);
        }
    }
}