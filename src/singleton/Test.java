package singleton;

public class Test {
    public static void main(String[] args) {
        SingletonEager eager1 = SingletonEager.getInstance();
        SingletonEager eager2 = SingletonEager.getInstance();
        System.out.println("SingletonEager: " + (eager1 == eager2));
        eager1.mostrarMensagem();

        SingletonLazy lazy1 = SingletonLazy.getInstance();
        SingletonLazy lazy2 = SingletonLazy.getInstance();
        System.out.println("SingletonLazy: " + (lazy1 == lazy2));
        lazy1.mostrarMensagem();

        SingletonLazyHolder holder1 = SingletonLazyHolder.getInstance();
        SingletonLazyHolder holder2 = SingletonLazyHolder.getInstance();
        System.out.println("SingletonLazyHolder: " + (holder1 == holder2));
        holder1.mostrarMensagem();
    }
}
