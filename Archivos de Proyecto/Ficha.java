public class Ficha{
    private char letra;             //letra de la ficha
    private int pts;                //pts de cada ficha
    private boolean comodin;       //true si es comodin
    private boolean vacia;         //Sirve para establecer los espacios vacios de la matriz
    private String bonus;
    private boolean nueva;
    

    public Ficha(char letraU, int ptsU, boolean comodinU){       //Crea la ficha
        this.letra = letraU;
        this.pts = ptsU;
        this.comodin = comodinU;
        this.bonus = "";
    }
    public char getLetra(){
        return letra;
    }
    public int getPts(){
        return pts;
    }
    public void setLetra(char letraU){
        this.letra = letraU;
    }

    public void setpts(int ptsU){
        this.pts = ptsU;
    }

    public String getBonus(){
        return bonus;
    }
    public void bonusPts(String multiplicador){                   
        this.bonus = multiplicador;
    }
    public boolean comodin(){                                            // Se comprueba si es comodin
        return comodin;
    }

    public void setVaciedad(boolean vacio){this.vacia = vacio;}
    public boolean getVacia(){return this.vacia;}
    public void setNueva(boolean nuevo){this.nueva = nuevo;}       //método para verificar si contarla para los puntos de la jugada del jugador
    public boolean getNueva(){return this.nueva;}

}
