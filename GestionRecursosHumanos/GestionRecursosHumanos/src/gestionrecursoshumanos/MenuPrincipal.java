package gestionrecursoshumanos;

import java.util.ArrayList;
import java.util.Scanner;

public class MenuPrincipal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Listas que utilizaran los diferentes modulos
        ArrayList<Empleado> empleados = new ArrayList<>();
        ArrayList<AccionCorrectiva> acciones = new ArrayList<>();

        GestionPersonal personal = new GestionPersonal();
        GestionAcciones gestionAcciones = new GestionAcciones();

        String opcion;

        do {
            System.out.println("\n===== SISTEMA DE GESTION DE RECURSOS HUMANOS =====");
            System.out.println("1. Gestion de personal");
            System.out.println("2. Registrar accion correctiva");
            System.out.println("3. Consultar historial de acciones");
            System.out.println("4. Gestion de presupuesto");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextLine();

            switch (opcion) {

                case "1":
                    menuPersonal(personal, empleados, entrada);
                    break;

                case "2":
                    gestionAcciones.registrarAccion(
                            empleados, acciones, entrada);
                    break;

                case "3":
                    gestionAcciones.consultarHistorial(empleados, acciones);
                    break;

                case "4":
                    System.out.println(
                            "Modulo pendiente de integrar con Ricardo.");
                    break;

                case "0":
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

        } while (!opcion.equals("0"));

        entrada.close();
    }

    // Menu para administrar empleados
    public static void menuPersonal(GestionPersonal personal,
            ArrayList<Empleado> empleados, Scanner entrada) {

        String opcion;

        do {
            System.out.println("1. Registrar empleado");
            System.out.println("2. Eliminar empleado");
            System.out.println("3. Consultar empleados");
            System.out.println("4. Buscar empleado");
            System.out.println("5. Modificar empleado");
            System.out.println("0. Regresar al menu principal");

            opcion = entrada.nextLine();

            switch (opcion) {

                case "1":
                    personal.registrarEmpleado(empleados, entrada);
                    break;

                case "2":
                    personal.eliminarEmpleado(empleados, entrada);
                    break;

                case "3":
                    personal.consultarEmpleados(empleados);
                    break;

                case "4":
                    personal.buscarEmpleado(empleados, entrada);
                    break;

                case "5":
                    personal.modificarEmpleado(empleados, entrada);
                    break;
                    
                case "0":
                    System.out.println("Regresando al menu principal...");
                    break;    

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

        } while (!opcion.equals("0"));
    }
}
