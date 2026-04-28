import java.util.Scanner;

public class PersonajeBase {
    // Atributos del personaje
    String nombre = "Gandalf";
    int nivel = 5;
    double vida = 80.00;
    double vidaMaxima = 80.00;
    boolean estaVivo = true;
    String clase = "Mago";
    int mana = 120;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leer del usuario
        System.out.println("Nombre: ");
        String nom = sc.nextLine();

        System.out.println("Nivel: ");
        int niv = sc.nextInt();

        System.out.println(nom + " Nv. " + niv);

        // Conversiones de tipo
        int ataque = 15;
        double dano = (double) ataque * 1.5; // cast
        String msg = "Daño: " + dano; // conversión automática

        System.out.println(msg);

        // Crear objeto
        PersonajeBase p = new PersonajeBase();
        System.out.println(p.nombre);
        System.out.println(p.nivel);
        System.out.println(p.vida);
        System.out.println(p.mana);

        sc.close();
    }
}




