import java.util.Random;

public class Personaje {
    private String nom;
    private int dinero;

    public Personaje(String nom, int dinero) {
        this.nom = nom;
        this.dinero = dinero;
    }

    public void mostrarInfo() {
        System.out.println(nom + " tiene " + dinero + "$.");
    }
    
    public void randomMission() {
        String[] misiones = {
            "Entregar paquetes",
            "Robar un banco",
            "Rescatar a alguien",
            "Huir de la policía",
            "Vender mercancía"
        };
        Random rand = new Random();
        int index = rand.nextInt(misiones.length);
        System.out.println(nom + " recibe una misión aleatoria: \"" + misiones[index] + "\".");
    }

    public static void main(String[] args) {
        Personaje jugador = new Personaje("Trevor", 500);
        jugador.mostrarInfo();
        jugador.randomMission();
    }
}
