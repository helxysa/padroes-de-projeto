package singleton;

/**
 * @author heloysa
 */
public class SingletonEager {
    private static final SingletonEager instance = new SingletonEager();
    
    private SingletonEager() {
        super();
    }
    
    public static SingletonEager getInstance() {
        return instance;
    }
    
    public void mostrarMensagem() {
        System.out.println("Singleton Eager carregado com sucesso!");
    }
}
