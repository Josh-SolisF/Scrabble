import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Guificha extends JLabel {
    private JButton botonInvisibleG;  // Botón invisible para cada ficha
    private Ficha ficha;
    private static Guificha fichaSeleccionada = null; // Almacena la ficha seleccionada
    private boolean enAtril;                          //Booleano para determinar la ubicación ficha
    private boolean enMatriz;
    private JLabel ptsLabel; // JLabel para mostrar los puntos

    public Guificha(Ficha ficha,boolean enAtril, boolean enMatriz) {
        this.enAtril = enAtril;
        this.enMatriz = enMatriz;
        this.ficha = ficha;
        if(!ficha.getVacia()){setText("");}

        if(ficha.comodin()){setText("");} 

        else{setText(String.valueOf(ficha.getLetra()));}

        Font largeFont = new Font(getFont().getName(), Font.PLAIN, 30);

        setFont(largeFont);

        setPreferredSize(new Dimension(42, 42));

        setHorizontalAlignment(JLabel.CENTER);

        setBackground(new Color(203, 200, 24));   //Fondo de color de la ficha

        setForeground(Color.WHITE);

        setBorder(BorderFactory.createLineBorder(Color.BLACK));   //Borde de color negro

        setOpaque(true);

       valor(Guificha.this);

        
        setOpaque(true);
        JButton botonInvisible = new JButton();
        botonInvisible.setContentAreaFilled(false);  
        botonInvisible.setBorderPainted(false);    
        botonInvisible.setEnabled(true);  
        this.botonInvisibleG = botonInvisible;


    
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (botonInvisibleG.isEnabled()) {
                if (fichaSeleccionada == null) {
                    // No hay ficha seleccionada, seleccionar esta
                    setBorder(BorderFactory.createLineBorder(Color.WHITE)); //Borde blanco para identificar la 
                    fichaSeleccionada = Guificha.this;                                            //ficha seleccionada
                } else {
                    // Hay una ficha seleccionada previamente, intercambiar valores
                    if(fichaSeleccionada != Guificha.this){
                        if((fichaSeleccionada.enMano() && Guificha.this.enMesa()) ||  (fichaSeleccionada.enMano() && Guificha.this.enMano())){ //Se asegura que no se meta fichas
                                                                              // de la matriz al atril
                                intercambiarFichas(Guificha.this, fichaSeleccionada);
                                
                            }
                        else{  //Caso en que se intenta meter fichas de la matriz al atril
                            fichaSeleccionada.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                            setBorder(BorderFactory.createLineBorder(Color.BLACK));
                            fichaSeleccionada = null;
                            }
                        }
                    else{ //Caso en que se seleccione la misma ficha
                        setBorder(BorderFactory.createLineBorder(Color.BLACK));
                        fichaSeleccionada = null;
                    }
                }
            }}
        });

    
    }
    public void getBoton(boolean estado){               //Sirve para no seleccionar las fichas del tablero al comer
         botonInvisibleG.setEnabled(estado);
    }

    public Ficha getFicha() {
        return ficha;
    }
    
    public void apagar(){
        this.fichaSeleccionada = null;   //Quita la ficha de selección(Se usa en otra clase)
    }
    public boolean presionada(){         //booleano para determinar si hay una ficha en selección
        return (fichaSeleccionada != null);
    }
    public boolean enMesa(){
        return enMatriz;
    }

    public boolean enMano(){
        return enAtril;
    }
    public void cambiar(){
        if(enMatriz) {this.enMatriz = false; this.enAtril = true;}
        else {this.enMatriz = true; this.enAtril = false;}
    }




    public void intercambiarFichas(Guificha ficha1, Guificha ficha2) {
        Ficha tempFicha = ficha1.ficha;
        String bonus = ficha1.ficha.getBonus();
        ficha1.ficha = ficha2.ficha;
    
        ficha2.ficha = tempFicha;
        ficha1.ficha.bonusPts(bonus);
        // Actualizar el texto y los colores de fondo en las etiquetas
        actualizarGuificha(ficha1);
        actualizarGuificha(ficha2);
    
        // Restaurar bordes y estado de selección
        ficha1.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        ficha2.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        
        fichaSeleccionada = null;
    }
    
    // Método para actualizar el texto y los colores de fondo de la Guificha
    public void actualizarGuificha(Guificha guificha) {
        guificha.setText(guificha.ficha.comodin() ? "" : String.valueOf(guificha.ficha.getLetra()));
        
        // Actualizar el fondo de acuerdo al estado de la ficha
        if (guificha.ficha.getVacia()) {
            guificha.setBackground(new Color(20, 90, 50));
        } else {
            guificha.setBackground(new Color(203, 200, 24));
        }
    
        // Actualiza la etiqueta de puntos
        String puntos = String.valueOf(guificha.ficha.getPts());
        if (guificha.ficha.getPts() == 0) {
            puntos = "";
        }
        
        guificha.ptsLabel.setText(puntos);
    }
    
    public void valor(Guificha guificha){                              //mostrar cuanto en la guificha cuanto vale cada palabra
        Font largeFont = new Font(getFont().getName(), Font.PLAIN, 15);
        String puntos = String.valueOf(guificha.ficha.getPts());
        if(guificha.ficha.getPts() == 0) puntos = "";

        guificha.ptsLabel = new JLabel(String.valueOf(puntos));
        guificha.ptsLabel.setFont(largeFont);
        guificha.ptsLabel.setForeground(Color.BLACK);
        guificha.ptsLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        guificha.ptsLabel.setVerticalAlignment(SwingConstants.BOTTOM);

            // Configurar el layout y agregar los componentes
        guificha.setLayout(new BorderLayout());
        guificha.add(ptsLabel, BorderLayout.SOUTH);
        
        
    }
}
