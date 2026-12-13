import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Font;


public class VentanaGanador extends JPanel {
    public VentanaGanador(Jugador ganador, Tablero TableroU, VentanaPuntaje Principal) {
        String mensajeGanador = "El jugador " + ganador.getNombre() + " ha ganado";
        Font fuente = new Font("Arial", Font.PLAIN, 20);
        JLabel Ganador = new JLabel(mensajeGanador);
        Ganador.setFont(fuente);
        JButton Terminar = new JButton("Terminar");
        Terminar.setFont(fuente);


        Terminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0); // Cerrar todo
            }
        });

        this.add(Ganador);
        this.add(Terminar);
    }
}