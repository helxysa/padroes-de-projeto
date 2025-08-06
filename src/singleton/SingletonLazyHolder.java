package singleton;

/**
 * @author heloysa
 */
public class SingletonLazyHolder {

    private static class Holder {
        private static final SingletonLazyHolder instancia = new SingletonLazyHolder();
    }

    private SingletonLazyHolder() {
        super();
    }

    public static SingletonLazyHolder getInstance() {
        return Holder.instancia;
    }

    public void mostrarMensagem() {
        System.out.println("Singleton LazyHolder carregado com sucesso!");
    }
}
