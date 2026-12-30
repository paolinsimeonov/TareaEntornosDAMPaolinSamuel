import java.util.Scanner;

public class rodriguez_sanchez_samuel_tarea2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int nivel = 1;
        int experiencia = 0;
        int vida = 50;
        int vidaMaxima = 50;
        int monedas = 0;
        int pociones = 0;
        int opcion = 0;

        final int EXPERIENCIA_POR_NIVEL = 100;
        final int PRECIO_POCION = 10;
        final int CURACION_POCION = 15;
        final int DANIO_ENEMIGO = 10;

        System.out.println("BIENVENIDO AL VIDEOJUEGO");
        System.out.print("Introduce tu nombre: ");
        String nombre = sc.nextLine();

        while (opcion != 6 && vida > 0) {
            System.out.println("===== MENU PRINCIPAL =====");
            System.out.println("1. Ver estadisticas");
            System.out.println("2. Entrenar");
            System.out.println("3. Comprar pociones");
            System.out.println("4. Usar pociones");
            System.out.println("5. Explorar mazmorra");
            System.out.println("6. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("ESTADISTICAS DEL JUGADOR");
                    System.out.println("Nombre: " + nombre);
                    System.out.println("Nivel: " + nivel);
                    System.out.println("Experiencia: " + experiencia);
                    System.out.println("Vida: " + vida);
                    System.out.println("Vida maxima: " + vidaMaxima);
                    System.out.println("Monedas: " + monedas);
                    System.out.println("Pociones: " + pociones);
                    break;

                case 2:
                    if (vida <= 5) {
                        System.out.println("No puedes entrenar con 5 puntos de vida o menos.");
                    } else {
                        System.out.print("Cuantos combates quieres entrenar? ");
                        int combates = sc.nextInt();
                        if (combates <= 0) {
                            System.out.println("Debes elegir una cantidad positiva.");
                        } else {
                            int entrenados = 0;
                            // Comprobamos la vida antes de cada combate.
                            while (entrenados < combates && vida > 5) {
                                experiencia += 10;
                                vida -= 5;
                                entrenados++;

                                while (experiencia >= EXPERIENCIA_POR_NIVEL) {
                                    experiencia -= EXPERIENCIA_POR_NIVEL;
                                    nivel++;
                                    vidaMaxima += 2;
                                    System.out.println("Has subido al nivel " + nivel);
                                    System.out.println("Vida maxima: " + vidaMaxima);
                                }
                            }
                            System.out.println("Combates realizados: " + entrenados);
                            if (entrenados < combates) {
                                System.out.println("No tienes vida suficiente para seguir entrenando.");
                            }
                            System.out.println("Vida: " + vida);
                            System.out.println("Experiencia: " + experiencia);
                        }
                    }
                    break;

                case 3:
                    if (monedas < PRECIO_POCION) {
                        System.out.println("No tienes monedas suficientes.");
                    } else {
                        System.out.print("Cuantas pociones quieres comprar? ");
                        int cantidad = sc.nextInt();
                        if (cantidad <= 0) {
                            System.out.println("Debes elegir una cantidad positiva.");
                        } else if (cantidad > monedas / PRECIO_POCION) {
                            System.out.println("No tienes monedas para comprar esa cantidad.");
                        } else {
                            monedas -= cantidad * PRECIO_POCION;
                            pociones += cantidad;
                            System.out.println("Pociones disponibles: " + pociones);
                            System.out.println("Monedas restantes: " + monedas);
                        }
                    }
                    break;

                case 4:
                    if (pociones == 0) {
                        System.out.println("No tienes pociones.");
                    } else if (vida == vidaMaxima) {
                        System.out.println("Ya tienes la vida al maximo.");
                    } else {
                        System.out.println("Pociones disponibles: " + pociones);
                        System.out.print("Cuantas pociones quieres usar? ");
                        int cantidad = sc.nextInt();
                        if (cantidad <= 0) {
                            System.out.println("Debes elegir una cantidad positiva.");
                        } else if (cantidad > pociones) {
                            System.out.println("No tienes tantas pociones.");
                        } else {
                            // Validamos antes de descontar y curamos sin superar el maximo.
                            pociones -= cantidad;
                            int usadas = 0;
                            while (usadas < cantidad && vida < vidaMaxima) {
                                vida += CURACION_POCION;
                                if (vida > vidaMaxima) {
                                    vida = vidaMaxima;
                                }
                                usadas++;
                            }
                            System.out.println("Vida: " + vida);
                            System.out.println("Pociones restantes: " + pociones);
                        }
                    }
                    break;

                case 5:
                    // Cada exploracion empieza de nuevo en la sala 1.
                    int salas = 1;
                    while (salas <= 10 && vida > 0) {
                        int suceso = (int) (Math.random() * 4) + 1;
                        System.out.println("Sala " + salas + " de 10");
                        switch (suceso) {
                            case 1:
                                int encontradas = (int) (Math.random() * 5) + 1;
                                monedas += encontradas;
                                System.out.println("Has encontrado " + encontradas + " monedas. Total: " + monedas);
                                break;
                            case 2:
                                pociones++;
                                System.out.println("Has encontrado una pocion.");
                                break;
                            case 3:
                                vida -= DANIO_ENEMIGO;
                                if (vida < 0) {
                                    vida = 0;
                                }
                                System.out.println("Un enemigo te hace 10 de danio. Vida: " + vida);
                                break;
                            case 4:
                                System.out.println("La sala esta vacia.");
                                break;
                        }
                        salas++;
                    }
                    if (vida > 0) {
                        System.out.println("Has sobrevivido a las 10 salas.");
                    } else {
                        System.out.println("YOU ARE DEAD");
                    }
                    break;

                case 6:
                    System.out.println("Gracias por jugar.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
                    break;
            }
        }
        sc.close();
    }
}

