import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ListaDoble<Integer> lista = new ListaDoble<>();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ LISTA DOBLEMENTE LIGADA ---");
            System.out.println("1. Adicionar");
            System.out.println("2. Mostrar hacia adelante");
            System.out.println("3. Mostrar hacia atrás");
            System.out.println("4. Ordenar descendentemente");
            System.out.println("5. Mostrar moda(s)");
            System.out.println("6. Mostrar gráfico");
            System.out.println("7. Existe");
            System.out.println("8. Eliminar una ocurrencia");
            System.out.println("9. Eliminar todas las ocurrencias");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese número: ");
                    int num = sc.nextInt();
                    lista.adicionar(num);
                    break;
                case 2:
                    lista.mostrarAdelante();
                    break;
                case 3:
                    lista.mostrarAtras();
                    break;
                case 4:
                    lista.ordenarDescendente();
                    System.out.println("Lista ordenada descendentemente.");
                    break;
                case 5:
                    lista.mostrarModas();
                    break;
                case 6:
                    lista.mostrarGrafico();
                    break;
                case 7:
                    System.out.print("Número a buscar: ");
                    int buscar = sc.nextInt();
                    System.out.println(lista.existe(buscar) ? "Sí existe." : "No existe.");
                    break;
                case 8:
                    System.out.print("Número a eliminar: ");
                    lista.eliminarUna(sc.nextInt());
                    break;
                case 9:
                    System.out.print("Número a eliminar (todas las ocurrencias): ");
                    lista.eliminarTodas(sc.nextInt());
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
