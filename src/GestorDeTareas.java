import java.util.Scanner;

    public class GestorDeTareas {
        public static void main(String[] args){
            Scanner teclado= new Scanner(System.in);
            int prioridadTotal= 0;
            boolean salir = false;
            do {
                //boolean opcionValida= false;
                // Crear menu de opciones
                System.out.println("1- Agregar tarea ");
                System.out.println("2- Ver tareas (pendiente) ");
                System.out.println("3- Salir ");

                // Pedir al usuario que ingrese una opción
                System.out.println("-- Seleccione una  opción --");
                int opcion = teclado.nextInt();
                //teclado.nextLine();

                // opcionValida= (1<=opcion && opcion<=3) ? true : false;
                // implementando switch para la elección de opciones.
                switch (opcion) {
                    // Opción 1 - pedir nombre de la tarea
                    case 1:
                        System.out.println("*** Opción " + opcion + " elegida ***");
                        System.out.println("Ingrese el nombre de la tarea: ");
                        String tareaNombre = teclado.nextLine();
                        teclado.nextLine();

                        //  Indicar la prioridad de la tarea
                        System.out.println("Cuál es la prioridad de la tarea? (1-5): ");
                        int prioridad = teclado.nextInt();

                        // verificar que la prioridad sea valida y sumarla al total de prioridades.
                        if (1<=prioridad && prioridad<=5){
                            System.out.println("***Prioridad-válida***");
                            prioridadTotal += prioridad;
                        }
                        else{
                            System.out.println("***Prioridad-no-válida***");
                        }
                        //romper el case
                        break;
                    case 2:
                        System.out.println("Función del programa pendiente de hacer! Sea paciente por favor");
                        break;
                    case 3:
                        System.out.println("***Saliendo-del-programa***");
                        salir = true;
                        break;

                }
            }while (salir != true);
        }
    }

