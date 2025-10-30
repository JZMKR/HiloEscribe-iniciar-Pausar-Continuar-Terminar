import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] info = new String[20];
        Posicion pos = new Posicion();
        HiloEscribe hilo = null;

        boolean salir = false;

        while (!salir) {
            try {
                System.out.println("\n=== MENU ===");
                System.out.println("1) Crear hilo");
                System.out.println("2) Pausar hilo");
                System.out.println("3) Continuar hilo");
                System.out.println("4) Terminar hilo");
                System.out.println("5) Mostrar arreglo");
                System.out.println("6) Mostrar estado del hilo");
                System.out.println("7) Salir");
                System.out.print("Opcion: ");

                int op = sc.nextInt();
                sc.nextLine();

                switch (op) {
                    case 1: {
                        if (hilo != null && hilo.isAlive()) {
                            System.out.println("Ya existe un hilo en ejecucion.");
                            break;
                        }
                        System.out.print("Nombre del hilo (enter para default): ");
                        String nombre = sc.nextLine().trim();
                        System.out.print("Inicio (ini): ");
                        int ini = sc.nextInt();
                        System.out.print("Sleep en ms (tmp): ");
                        int tmp = sc.nextInt();
                        sc.nextLine();

                        hilo = new HiloEscribe(pos);
                        if (!nombre.isEmpty()) hilo.setName(nombre);
                        hilo.setInfo(info);
                        hilo.setIni(ini);
                        hilo.setTmp(tmp);

                        try {
                            hilo.start();
                            System.out.println("Hilo iniciado: " + hilo.getName());
                        } catch (IllegalThreadStateException itse) {
                            System.out.println("No se pudo iniciar el hilo: " + itse.getMessage());
                        }
                        break;
                    }
                    case 2: {
                        if (hilo == null || !hilo.isAlive()) {
                            System.out.println("No hay hilo vivo para pausar.");
                        } else {
                            hilo.pausar();
                            System.out.println("Hilo pausado.");
                        }
                        break;
                    }
                    case 3: {
                        if (hilo == null || !hilo.isAlive()) {
                            System.out.println("No hay hilo vivo para continuar.");
                        } else {
                            hilo.continuar();
                            System.out.println("Hilo continuado.");
                        }
                        break;
                    }
                    case 4: {
                        if (hilo == null) {
                            System.out.println("No hay hilo creado.");
                        } else {
                            hilo.terminar();
                            System.out.println("Se solicito terminar el hilo.");
                        }
                        break;
                    }
                    case 5: {
                        System.out.println("--- Arreglo info ---");
                        for (int i = 0; i < info.length; i++) {
                            System.out.printf("[%02d] %s%n", i, info[i]);
                        }
                        break;
                    }
                    case 6: {
                        if (hilo == null) {
                            System.out.println("Hilo: null");
                        } else {
                            Thread.State st = hilo.getState();
                            System.out.println("Hilo: " + hilo.getName());
                            System.out.println("Vivo: " + hilo.isAlive());
                            System.out.println("Estado Thread: " + st);
                            System.out.println("Pausado: " + hilo.isPaused());
                            System.out.println("Terminado (flag): " + hilo.isTerminated());
                        }
                        break;
                    }
                    case 7: {
                   
                        if (hilo != null && hilo.isAlive()) {
                            System.out.println("Cerrando: se pedira terminar el hilo...");
                            hilo.terminar();
                        }
                        salir = true;
                        break;
                    }
                    default:
                        System.out.println("Opcion invalida.");
                }
            } catch (InputMismatchException ime) {
                System.out.println("Entrada invalida. Usa numeros.");
                sc.nextLine();
            } catch (Exception ex) {
                System.out.println("Error en main: " + ex.getClass().getSimpleName() + " - " + ex.getMessage());
            }
        }

        System.out.println("Fin del programa.");
        sc.close();
    }
}
