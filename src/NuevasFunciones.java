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
        if (1>prioridadTarea && prioridadTarea>5){
            System.out.println("***Prioridad-no-válida-la-tarea-no-fué-agregada***");
        }
        else {
            System.out.println("***Tarea-agregada***");
        }

    }

    // Función para elegir una opción
    public static void Opciones(){
        Scanner leer = new Scanner(System.in);
        int opcion = leer.nextInt();

        switch (opcion){
            case 1:
                //llamar funcion para agregar tareas.
                AgregarTarea();
                break;
            case 2:
                // llamar funcion para ver las tareas.
                break;
            case 3:
                System.out.println("...Saliendo del programa...");
                System.out.println("***Gracias por utilizarlo***");
                break;
        }

    }

}


