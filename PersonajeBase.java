

//Leer del ususario (scanner)
import java.util.Scanner;

Scanner sc = new Scanner (System.in);
System.out.println("Nombre: ");
String nom = sc.nextLine();
System.out.println("Nivel: ");
int niv = sc.nextInt();
System.out.println(nom + "Nv. " + niv);

//Conversiones de tipo
int ataque = 15;
double dano = (double) ataque * 1.5; //cast
String msg = "Dano: " + dano; //auto

public class PersonajeBase {
    // Atributos del personaje
    String nombre = "Gandalf";
    int nivel = 5;
    double vida = 80.00;
    double vidaMaxima = 80.00;
    boolean estaVivo = true;
    String clase = "Mago";
    int Mana = 120;


    public static void main(String[] args) {
        PersonajeBase p = new PersonajeBase();
        System.out.println(p.nombre);
        System.out.println(p.nivel);
        System.out.println(p.vida);
        System.out.println(p.Mana);
    }  

};




