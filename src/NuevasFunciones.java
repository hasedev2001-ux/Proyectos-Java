import java.util.Scanner;
public class NuevasFunciones {

    // Función para mostrar el menú de opciones
    public static void menu(){
        System.out.println("***Menú-de-opciones***");
        System.out.println("1. Agregar tareas ");
        System.out.println("2. Ver Tareas (pendiente)");
        System.out.println("3. Salir ");
    }
    public static void AgregarTarea(){
        Scanner leer = new Scanner(System.in);
        // solicitar al usuario el nombre de la tarea que va a agregar.
        System.out.println("Ingrese el nombre de la tarea: ");
        String nombreTarea = leer.nextLine();
        // Solicitar al usuario la prioridad de la terea que agregó
        System.out.println("Ingrese la prioridad de la tarea (1-5): ");
        int prioridadTarea = leer.nextInt();

        // verificar que el valor de la prioridad sea correcto.
        if (prioridadTarea>=1 && prioridadTarea<=5){

            System.out.println("valor ingresado: "+ prioridadTarea);
            System.out.println("***Tarea-agregada***");

        }
        else {
            System.out.println("valor ingresado: "+ prioridadTarea);
            System.out.println("***Prioridad-no-válida-la-tarea-no-fué-agregada***");
        }

    }
    public static void VerTareas(){
        System.out.println("La funcion solicitada, aún no está disponible.");
    }
}


