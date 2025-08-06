package facade;

public class HomeTheaterFacade {
    private Televisao tv;
    private SistemaAudio audio;
    private PlayerDVD dvd;
    
    public HomeTheaterFacade() {
        this.tv = new Televisao();
        this.audio = new SistemaAudio();
        this.dvd = new PlayerDVD();
    }
    
    public void assistirFilme(String filme) {
        System.out.println("Preparando para assistir filme...");
        tv.ligar();
        audio.ligar();
        dvd.ligar();
        audio.ajustarVolume(50);
        tv.mudarCanal(3);
        dvd.reproduzir(filme);
        System.out.println("Tudo pronto! Aproveite o filme!\n");
    }
    
    public void desligarTudo() {
        System.out.println("Desligando home theater...");
        dvd.parar();
        dvd.desligar();
        audio.desligar();
        tv.desligar();
        System.out.println("Sistema desligado!\n");
    }
}