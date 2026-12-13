
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main extends JFrame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {          //Invaca a las selección de jugadores
            new Selector().setVisible(true);
        });
}   
}