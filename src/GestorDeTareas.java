import java.util.Scanner;

    public class GestorDeTareas {
        public static void main(String[] args){
            Scanner teclado= new Scanner(System.in);
            int prioridadTotal= 0;
            boolean salir = false;
            do {
                // Crear menu de opciones
                NuevasFunciones.menu();
                // Pedir al usuario que ingrese una opción
                System.out.println("-- Seleccione una  opción --");
                int opcion = NuevasFunciones.ingresarDatoInt();
                // implementando switch para la elección de opciones.
                switch (opcion) {
                    // Opción 1 - pedir nombre de la tarea
                    case 1:
                        NuevasFunciones.AgregarTarea();
                        break;
                    case 2:
                        NuevasFunciones.VerTareas();
                        break;
                    case 3:
                        System.out.println("***Saliendo-del-programa***");
                        salir = true;
                        break;
                }
            }while (!salir);
        }
    }

