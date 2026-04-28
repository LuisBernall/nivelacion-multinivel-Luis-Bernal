public class FuncionesRPG {
    //Retorna el dano real (min 1)
    public static int calcularDano (int ataque, int defensa) {
        int dano = ataque - defensa;
        return dano > 0 ? dano : 1;
    }

    //Cura sin pasar del maximo
    public static double aplicarCuracion ( double vida, double cur, double max ) {
        double nueva = vida + cur;
        return nueva > max ? max : nueva;
    }

    // Sin retorno: solo imprime
    public static void mostrarEstado (String n, double vida, int niv) {
        System.out.printf( "%s [Nv%d] HP: %.0f%n", n, niv ,vida);

    }

    public static void main(String[] args) {
        int d = calcularDano(20, 0);
        System.out.println("Dano " + d);
        double v = aplicarCuracion(40, 80, 100);
        mostrarEstado("Frodo", v, 3);

        //Ejercicio 4A
        int e = SubirNivel(110, 100, 3);

    }

    public static int SubirNivel (int xpActual, int xpNecesario, int nivelActual) {
        if (xpActual >= xpNecesario) {
            nivelActual =+ 1;
            System.out.println("Subiste de nivel" + nivelActual);
        }
        return nivelActual;
    }



}
