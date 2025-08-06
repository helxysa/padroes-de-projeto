package facade;

public class Televisao {
    
    public void ligar() {
        System.out.println("TV ligada");
    }
    
    public void desligar() {
        System.out.println("TV desligada");
    }
    
    public void mudarCanal(int canal) {
        System.out.println("Canal alterado para: " + canal);
    }
}