import java.util.*;

class Personaje {
    String nombre;
    double vida;
    double vidaMax;
    int ataque;
    int defensa;

    public Personaje(String nombre, double vida, double vidaMax, int ataque, int defensa) {
        this.nombre = nombre;
        this.vida = vida;
        this.vidaMax = vidaMax;
        this.ataque = ataque;
        this.defensa = defensa;
    }
}

class Enemigo {
    String nombre;
    int vida;
    int ataque;

    public Enemigo(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
    }
}

public class Juego {

    public static boolean combatir(Personaje h, Enemigo enemigo) {
        System.out.println("\n--- " + h.nombre + " vs " + enemigo.nombre + " ---");
        int vEnemigo = enemigo.vida;

        while (h.vida > 0 && vEnemigo > 0) {
            // Héroe ataca
            vEnemigo -= h.ataque;
            if (vEnemigo <= 0) {
                System.out.println("¡" + enemigo.nombre + " derrotado!");
                return true;
            }

            // Enemigo contraataca
            int danoRecibido = Math.max(1, enemigo.ataque - h.defensa);
            h.vida -= danoRecibido;

            System.out.println("HP " + h.nombre + ": " + (int)h.vida +
                               " | HP Enemigo: " + vEnemigo);
        }

        return false;
    }

    public static void main(String[] args) {
        // Datos del héroe
        Personaje heroe = new Personaje("Aragorn", 80.0, 80.0, 18, 8);

        // Lista de enemigos
        List<Enemigo> enemigos = Arrays.asList(
            new Enemigo("Goblin", 40, 8),
            new Enemigo("Orco", 70, 14),
            new Enemigo("Dragon", 120, 22)
        );

        int derrotados = 0;

        for (Enemigo e : enemigos) {
            boolean victoria = combatir(heroe, e);

            if (victoria) {
                derrotados++;

                // Curación post-combate
                heroe.vida = Math.min(heroe.vidaMax, heroe.vida + 20);
                System.out.println("Curación: +20 HP. Vida actual: " + (int)heroe.vida);
            } else {
                System.out.println("¡Has sido derrotado! FIN DEL JUEGO.");
                break;
            }
        }

        if (derrotados == enemigos.size()) {
            System.out.println("\n¡VICTORIA TOTAL! El reino está a salvo.");
        }

        System.out.println("\nRESUMEN: Enemigos derrotados: " + derrotados +
                           " | Vida restante: " + (int)heroe.vida);
    }
}