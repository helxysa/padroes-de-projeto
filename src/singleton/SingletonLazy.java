package singleton;

/**
 * @author heloysa
 */
public class SingletonLazy {
    private static SingletonLazy instance;
    
    private SingletonLazy() {
        super();
    }
    
    public static SingletonLazy getInstance() {
        if (instance == null) {
            instance = new SingletonLazy();
        }
        return instance;
    }
    
    public void mostrarMensagem() {
        System.out.println("Singleton Lazy carregado com sucesso!");
    }
}
