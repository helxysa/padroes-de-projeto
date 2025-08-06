package facade;

public class ExemploFacade {
    public static void main(String[] args) {
        HomeTheaterFacade homeTheater = new HomeTheaterFacade();
        
        homeTheater.assistirFilme("Vingadores");
        
        homeTheater.desligarTudo();
    }
}