import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


public class ScrabbleGUI extends JFrame {
    private Tablero tablero;
    private AtrilGui atrilGui;
    private JugadasGUI jugadasGui;
    private Jugador jAct;
    private List<Ficha> respaldoAtril;
    private List<Ficha> respaldoMatriz;
    private int turno;
    private List<Jugador> listaJuga;
    private int cant;
    private Trie trie;
    private int cantidadSaltos;
    private Bolsa bolsa;


    public ScrabbleGUI(Tablero tableroU, List<Ficha> Matriz, Trie trieU) {
        this.trie = trieU;
        listaJuga = tableroU.getP(); // Obtiene la lista de jugadores
        this.cant = listaJuga.size(); // Obtiene la cantidad de jugadores
    
        this.tablero = tableroU;
    
        Jugador act = tableroU.getP().get(turno);
        this.jAct = act;
        this.listaJuga = tableroU.getP();

        List<Ficha> fichasJugador = act.getMano();
        setTitle("Scrabble");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();                                            // Hace que la ventana se ajuste automáticamente al contenido
        setMinimumSize(new Dimension(1000, 600));
        atrilGui = new AtrilGui(fichasJugador);
                                                                                                 //la primer jugada
        this.respaldoMatriz = Matriz;         //respaldos en caso de que la jugada no sea valida
        this.respaldoAtril = act.getMano();
    
        jugadasGui = new JugadasGUI(Matriz);
    
        JPanel cuadro = new JPanel(new BorderLayout());
        
        JButton Comer = new JButton("Comer");          //El jugador come una ficha y cambia turno
        JButton Deshacer = new JButton("Deshacer");    //Regresa las fichas jugadas en esta ronda
        JButton Terminar = new JButton("Listo");       //Valida la jugada
        JButton Saltar = new JButton("Saltar");  
        JButton Acabar = new JButton("Listo");
        JButton Saltar2 = new JButton("Listo");                                                               
        
        Comer.setBackground(Color.green);
        Deshacer.setBackground(Color.green);
        Terminar.setBackground(Color.green);
        Saltar.setBackground(Color.green);
        
        
        Dimension Tam = new Dimension(200, 40);
        Comer.setPreferredSize(Tam);
        Deshacer.setPreferredSize(Tam);
        Terminar.setPreferredSize(Tam);
        Saltar.setPreferredSize(Tam);


        Font fuente = new Font("Arial", Font.PLAIN, 20); 
        Comer.setFont(fuente);
        Deshacer.setFont(fuente);
        Terminar.setFont(fuente);
        Saltar.setFont(fuente);
    
        JTextField etiqueta = new JTextField("");
        etiqueta.setHorizontalAlignment(JTextField.CENTER);
        cuadro.add(etiqueta, BorderLayout.SOUTH);
        etiqueta.setText(jAct.getNombre() +   "   " +jAct.getPuntaje() + "pts"); 
        etiqueta.setEditable(false);

    
        etiqueta.setFont(fuente);
        etiqueta.setPreferredSize(new Dimension(50, 50));
    
        JPanel temporal = new JPanel(new FlowLayout());
        JPanel Botonoes = new JPanel(new FlowLayout());
        Botonoes.add(Deshacer, BorderLayout.CENTER);
        Botonoes.add(Terminar, BorderLayout.CENTER);
        Botonoes.add(Saltar, BorderLayout.CENTER);
        Botonoes.add(Comer, BorderLayout.CENTER);
        Botonoes.setBackground(Color.BLUE);
        
        
        cuadro.add(Botonoes, BorderLayout.CENTER);
        cuadro.setBackground(Color.BLUE);
        
         setLayout(new BorderLayout());
        add(cuadro, BorderLayout.NORTH);
        add(atrilGui, BorderLayout.WEST);
        add(jugadasGui, BorderLayout.CENTER);
        
        setLocationRelativeTo(null);
    
        Deshacer.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                reiniciar();
            }
        });
        Saltar.addMouseListener(new MouseAdapter() {  //Es el salto normal, pasa al siguiente jugador
            @Override
            public void mouseClicked(MouseEvent e) {
                cantidadSaltos++;                    //se aumenta el contador de saltos
                    if(cantidadSaltos == cant){       //se comprueba si coincide con la cantidad de jugadores para acabar el juego
                        fin();}                       
                tablero.setJugadorActual(turno);
                Botonoes.remove(Comer);
                Botonoes.add(Comer, BorderLayout.CENTER);
                Botonoes.revalidate();
                Botonoes.repaint();
                revalidate();
                repaint();
                reiniciar();
                siguiente();
                etiqueta.setText(jAct.getNombre() +   "   " +jAct.getPuntaje() + "pts");
                List<Guificha> temp = jugadasGui.getLista();
                if(temp.get(0).presionada()){ temp.get(0).apagar();}
            }
        });

        Saltar2.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                
                getContentPane().remove(cuadro);
                cuadro.remove(Botonoes);
                Botonoes.remove(Acabar);
                Botonoes.remove(Saltar2);
                Botonoes.remove(Saltar);

                Botonoes.add(Comer, BorderLayout.CENTER);
                Botonoes.add(Deshacer, BorderLayout.CENTER);
                Botonoes.add(Terminar, BorderLayout.CENTER);
                Botonoes.add(Saltar, BorderLayout.CENTER);

                cuadro.add(Botonoes, BorderLayout.CENTER);
                getContentPane().add(cuadro, BorderLayout.NORTH);



                tablero.setJugadorActual(turno);
                reiniciar();
                siguiente();
                jugadasGui.interruptor(true);
                etiqueta.setText(jAct.getNombre() +   "   " +jAct.getPuntaje() + "pts");
                List<Guificha> temp = jugadasGui.getLista();
                if(temp.get(0).presionada()){ temp.get(0).apagar();}
            }
        });

        Comer.addMouseListener(new MouseAdapter() {           //boton para comer
            @Override
            public void mouseClicked(MouseEvent e) {
                reiniciar();
                cantidadSaltos++;                          //se aumenta el contador de saltos
                    if(cantidadSaltos == cant){     //se comprueba si coincide con la cantidad de jugadores para acabar el juego
                        fin();}
                int mazoSize = tablero.getMazo().size();
                if (mazoSize == 0) {              //se deshabilida el boton si no quedan fichas

                    reiniciar();
                    Botonoes.remove(Comer); 
                    Botonoes.revalidate();
                    Botonoes.repaint();

                } else {                                           //Se usa la clase bolsa para elegir las fichas que el jugador quiera cambiar
                    List<Guificha> temp = jugadasGui.getLista();    //Se puede hacer cuantas veces el jugador quiera
                    if (temp.get(0).presionada()) {
                        temp.get(0).apagar();}
                        
                    tablero.setJugadorActual(turno);
                    jugadasGui.interruptor(false);
                    getContentPane().remove(cuadro);
                    
                    Bolsa bolsaU = new Bolsa(tableroU, atrilGui);
                    bolsa = bolsaU;

                    temporal.add(bolsa, BorderLayout.CENTER);
                    temporal.add(Acabar, BorderLayout.CENTER);

                    getContentPane().add(temporal,BorderLayout.NORTH );
                    revalidate();            //Estas dos permiten actualizar los páneles
                    repaint();
                    Comer.setText(String.format("Comer (%d restantes)", mazoSize));  
                    if(temp.get(0).presionada()){ temp.get(0).apagar();}
                }                                                                      
            }                                                     
        });

        Acabar.addMouseListener(new MouseAdapter() {   //Sirve para confirmar el cambio de fichas
            @Override
            public void mouseClicked(MouseEvent e) {
                jugadasGui.interruptor(false);
                List<Ficha> Mano = atrilGui.getgMano();
                if(!bolsa.comparar()){                //Se asegura que haya cambios
                getContentPane().remove(atrilGui);
                bolsa.cambiar();                  
                atrilGui = new AtrilGui(bolsa.completar()); //Se actualiza el atril con las nuevas fichas

                jAct.setMano(Mano);
                getContentPane().add(atrilGui, BorderLayout.WEST);
                getContentPane().remove(temporal);
                cuadro.remove(Botonoes);
                Botonoes.remove(Terminar);                    //Quita los otros botones
                Botonoes.remove(Deshacer);
                Botonoes.remove(Saltar);
                Botonoes.add(Saltar2, BorderLayout.CENTER);       //Se agrtegan botones relacionadas al uso del "comer"
                cuadro.add(Botonoes, BorderLayout.CENTER);

                getContentPane().add(cuadro, BorderLayout.NORTH);

                
                

                tablero.desordenar();    //Revuelva el mazo

                revalidate();            //Estas dos permiten actualizar los páneles
                repaint();
                temporal.remove(bolsa); //Se borra la bolsa
                
                List<Guificha> temp = jugadasGui.getLista();
                if(temp.get(0).presionada()){ temp.get(0).apagar();}

                List<List<Ficha>> temp2 = new ArrayList<>();       
                List<Ficha> ListaFicha = new ArrayList<>();

                for (int z = 0; z < temp.size(); z++) {       //se rehace el tablero para usar el método componer() que guarda todo
                     Guificha GUI = temp.get(z);
                    ListaFicha.add(GUI.getFicha());

                    if ((z + 1) % 15 == 0) {  // Agrega cada 15 fichas
                        temp2.add(new ArrayList<>(ListaFicha));  // Agrega la ListaFicha actual a temp2
                        ListaFicha.clear();  // Limpia la ListaFicha para la siguiente iteración
                    }
                    
                }
                List<Ficha> Manita = atrilGui.getgMano();
                componer(temp2, Manita);
                if(temp.get(0).presionada()){ temp.get(0).apagar();}
            }}
        });

        Terminar.addMouseListener(new MouseAdapter() {      //Confirma la jugada y empieza la validación
            @Override
            public void mouseClicked(MouseEvent e) {
                List<Guificha> temp = jugadasGui.getLista();
                if(temp.get(0).presionada()){ temp.get(0).apagar();}

                List<List<Ficha>> temp2 = new ArrayList<>();
                List<Ficha> ListaFicha = new ArrayList<>();

                for (int z = 0; z < temp.size(); z++) {
                     Guificha GUI = temp.get(z);
                    ListaFicha.add(GUI.getFicha());

                    if ((z + 1) % 15 == 0) {  // Agrega cada 15 fichas
                        temp2.add(new ArrayList<>(ListaFicha));  // Agrega la ListaFicha actual a temp2
                        ListaFicha.clear();  // Limpia la ListaFicha para la siguiente iteración
                    }
                    
                }
                List<Ficha> Manita = atrilGui.getgMano();
                Revision Validar = new Revision(temp2);
                
                
                boolean validacion = Validar.Reglas(temp2);  //Valida las reglas generales del tablero, si estan conectadas 
                                                                         //y busca las palabras
                boolean diccionario = false;
                if(validacion) {
                    diccionario = Validar.validarPalbras(trie);        //Validas si las palabras están el el diccionario
                    System.out.println("En diccionario: "+ diccionario);
                }
                boolean diferente = true;
                diferente = !atrilGui.comparar();               //se asegura que se hizo alguna jugada
                if(diccionario && diferente){
                    int puntosA = Validar.contar();             //Se cuentan los puntos
                    jAct.setPuntaje(puntosA);                   //Se le suman los puntos al jugador
                    componer(temp2, Manita);
                    int usadas = Manita.size();
                    rellenar(usadas);                           //se rellena el atril hasta 7 fichas, además valida si el jugador ya ganó
                    siguiente();
                    etiqueta.setText(jAct.getNombre() +   "   " +jAct.getPuntaje() + "pts");
                    int mazoSize = tablero.getMazo().size();
                    Comer.setText(String.format("Comer (%d restantes)", mazoSize)); 
                    cantidadSaltos = 0;                        //Se restablecen el contador de saltos
                    if(temp.get(0).presionada()){ temp.get(0).apagar();}

                    }
                
                else {int mazoSize = tablero.getMazo().size();Comer.setText(String.format("Comer (%d restantes)", mazoSize)); reiniciar();}
                System.out.println("------------Turno terminado------------");
            }
        });
    }

    public void reiniciar() {
        getContentPane().remove(jugadasGui);
        getContentPane().remove(atrilGui);
        jugadasGui = new JugadasGUI(respaldoMatriz);
        atrilGui = new AtrilGui(respaldoAtril);
        getContentPane().add(jugadasGui, BorderLayout.CENTER);
        getContentPane().add(atrilGui, BorderLayout.WEST);
        revalidate();            //Estas dos permiten actualizar los páneles
        repaint();
    }

    

    public void componer(List<List<Ficha> > temp2, List<Ficha> Mano) {  //actualiza tanto el atril como la mesa
        List<Ficha> NuevasJugadas = new ArrayList<>();
        for (List<Ficha> Lista : temp2) {
            Ficha Vacia = new Ficha(' ', 0, false);

            if (Lista.size() == 0) {
                Vacia.setVaciedad(true);
                NuevasJugadas.add(Vacia);
            } else {
                for (Ficha fichitita : Lista) {
                    NuevasJugadas.add(fichitita);
                }
            }
        }
        this.respaldoMatriz = NuevasJugadas;
        getContentPane().remove(atrilGui);
        getContentPane().remove(jugadasGui);
        jugadasGui = new JugadasGUI(NuevasJugadas);
        atrilGui = new AtrilGui(Mano);
        this.respaldoAtril = Mano;
        jAct.setMano(Mano);
        getContentPane().add(jugadasGui, BorderLayout.CENTER);
        getContentPane().add(atrilGui, BorderLayout.WEST);
        revalidate();
        repaint();
    }

    public void prox() {                 //cambia el turno
        this.turno = (turno + 1) % cant;
    }

    public void ganador(Jugador gana){    //Metodo de terminar la partida con un ganador
        int acumulado = 0;
        for(Jugador persona : listaJuga){
            int suma = persona.getPuntaje();
            for(Ficha fichas : persona.getMano()){
                if(persona == gana){break;}
                acumulado +=  fichas.getPts();
                suma -= fichas.getPts();
            }
            persona.puntajeFinal(suma);
        }

        gana.setPuntaje(acumulado);

        Collections.sort(listaJuga, Comparator.comparingInt(Jugador::getPuntaje).reversed());
        dispose();
        VentanaPuntaje ventanaPuntaje = new VentanaPuntaje(listaJuga, tablero);
        ventanaPuntaje.setVisible(true);


    }

    public void fin(){                  //Metodo de terminar la partida sin un ganador
        for(Jugador persona : listaJuga){
            int suma = persona.getPuntaje();
            for(Ficha fichas : persona.getMano()){
                suma -= fichas.getPts();
            }
            persona.puntajeFinal(suma);
        }


        Collections.sort(listaJuga, Comparator.comparingInt(Jugador::getPuntaje).reversed());   //ordena la lista
        dispose();
        VentanaPuntaje ventanaPuntaje = new VentanaPuntaje(listaJuga, tablero);
        ventanaPuntaje.setVisible(true);


    }



    
    


    public void siguiente() {                    //pasa al siguientre jugador
        prox();
        this.jAct = listaJuga.get(turno);
        List<Ficha> Mano = jAct.getMano();
        getContentPane().remove(atrilGui);
        atrilGui = new AtrilGui(Mano);
        this.respaldoAtril = Mano;
        getContentPane().add(atrilGui, BorderLayout.WEST);
        
        revalidate();
        repaint();
    }

    public void rellenar(int usadas){              //se rellena el atril
        int llenar = 7 - usadas;
        tablero.setJugadorActual(turno);

        for(int i = 0; i<llenar; i++){ 
            if(tablero.getMazo().size() == 0){           //verifica si el jugador ganó
                if(i==0 && jAct.getMano().size() == 0) ganador(jAct);
                break;}
            tablero.comer();
        }
    }

 
    
    
    

    

    


}
