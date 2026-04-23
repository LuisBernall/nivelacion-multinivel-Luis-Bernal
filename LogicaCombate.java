public class LogicaCombate {

    public static void main(String[] args) {

        // ---------------- ESTADO DEL JUGADOR ----------------
        double vida = 25.0;
        double vidaMax = 100.0;
        String estado;

        double pct = (vida / vidaMax) * 100;

        if (pct <= 0) {
            estado = "MUERTO";
        } else if (pct <= 25) {
            estado = "CRITICO";
        } else if (pct <= 50) {
            estado = "HERIDO";
        } else if (pct <= 75) {
            estado = "ESTABLE";
        } else {
            estado = "SALUDABLE";
        }

        System.out.println("Estado: " + estado);

        // TIPO DE ATAQUE 
        String clase = "Mago";
        int nivelHabilidad = 3;

        String tipoAtaque = switch (clase) {
            case "Guerrero" -> "Espada";
            case "Mago" -> "Hechizo";
            case "Arquero" -> "Flecha";
            default -> "Puño";
        };

        boolean puedeUsarMagia = clase.equals("Mago") && nivelHabilidad >= 3;

        if (puedeUsarMagia) {
            System.out.println("Bola de fuego!");
        } else {
            System.out.println(tipoAtaque + " basico");
        }

        // 2A - LOGICA DE COMBATE 
        int vida_enemigo = 40;
        int ataque = 35;
        int nivel_jugador = 6;

        int bonificacion = (nivel_jugador >= 5) ? 10 : 0;

        // daño total
        int dano_total = ataque + bonificacion;

        // vida restante
        int vida_restante = vida_enemigo - dano_total;

        System.out.println("Daño total: " + dano_total);
        System.out.println("Vida restante enemigo: " + vida_restante);

        // estado del enemigo
        if (vida_restante <= 0) {
            System.out.println("Enemigo derrotado! +50 XP");
        } else if (vida_restante <= 20) {
            System.out.println("Enemigo en estado critico");
        } else {
            System.out.println("Enemigo resiste. Vida restante: " + vida_restante);
        }
    }
}


