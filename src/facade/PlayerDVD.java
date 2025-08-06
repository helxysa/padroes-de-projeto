package facade;

public class PlayerDVD {
    
    public void ligar() {
        System.out.println("Player DVD ligado");
    }
    
    public void desligar() {
        System.out.println("Player DVD desligado");
    }
    
    public void reproduzir(String filme) {
        System.out.println("Reproduzindo filme: " + filme);
    }
    
    public void parar() {
        System.out.println("Filme pausado");
    }
}