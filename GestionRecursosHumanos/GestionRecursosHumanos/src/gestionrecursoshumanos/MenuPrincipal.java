package gestionrecursoshumanos;

import java.util.ArrayList; // Para usar listas dinamicas (ArrayList)
import java.util.Scanner;   // Para leer datos del teclado

// Clase principal: aqui inicia el programa y se muestran los menus
public class MenuPrincipal {

    // Metodo main: es donde empieza a ejecutarse el programa
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in); // Objeto para leer del teclado

        // Listas que utilizaran los diferentes modulos
        ArrayList<Empleado> empleados = new ArrayList<>();
        ArrayList<AccionCorrectiva> acciones = new ArrayList<>();

        // Objetos de las clases que contienen las funciones de cada modulo
        GestionPersonal personal = new GestionPersonal();
        GestionAcciones gestionAcciones = new GestionAcciones();
        GestionPresupuesto presupuesto = new GestionPresupuesto();
        GestionArchivos archivos = new GestionArchivos(); // Guarda y carga los datos en archivos

        // Al iniciar el programa se recuperan los datos guardados en los archivos de texto
        archivos.cargarEmpleados(empleados);
        archivos.cargarAcciones(acciones);
        archivos.cargarPresupuesto(presupuesto);

        String opcion; // Guarda la opcion que elige el usuario

        // Ciclo que muestra el menu principal hasta que el usuario elija salir (0)
        do {
            System.out.println("\n===== SISTEMA DE GESTION DE RECURSOS HUMANOS =====");
            System.out.println("1. Gestion de personal");
            System.out.println("2. Registrar accion correctiva");
            System.out.println("3. Consultar historial de acciones");
            System.out.println("4. Gestion de presupuesto");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextLine();

            // Switch que ejecuta la opcion elegida en el menu principal
            switch (opcion) {

                case "1":
                    // Abre el submenu de personal
                    menuPersonal(personal, empleados, entrada);
                    break;

                case "2":
                    // Registra una accion correctiva
                    gestionAcciones.registrarAccion(
                            empleados, acciones, entrada);
                    break;

                case "3":
                    // Muestra el historial de acciones correctivas
                    gestionAcciones.consultarHistorial(empleados, acciones);
                    break;

                case "4":
                    // Abre el submenu de presupuesto
                    menuPresupuesto(presupuesto, empleados, entrada);
                    break;

                case "0":
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            } // Fin switch

            // Despues de cada opcion del menu principal (incluida Salir) se guardan los datos
            archivos.guardarEmpleados(empleados);
            archivos.guardarAcciones(acciones);
            archivos.guardarPresupuesto(presupuesto);

        } while (!opcion.equals("0")); // Fin do-while

        entrada.close(); // Se cierra el Scanner al terminar el programa
    } // Fin main

    // Menu para administrar empleados
    public static void menuPersonal(GestionPersonal personal,
            ArrayList<Empleado> empleados, Scanner entrada) {

        String opcion; // Guarda la opcion que elige el usuario

        // Ciclo que muestra el submenu hasta que el usuario elija regresar (0)
        do {
            System.out.println("1. Registrar empleado");
            System.out.println("2. Eliminar empleado");
            System.out.println("3. Consultar empleados");
            System.out.println("4. Buscar empleado");
            System.out.println("5. Modificar empleado");
            System.out.println("0. Regresar al menu principal");

            opcion = entrada.nextLine();

            // Switch que ejecuta la opcion elegida en el submenu de personal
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
            } // Fin switch

        } while (!opcion.equals("0")); // Fin do-while
    } // Fin menuPersonal

    // Menu para administrar el presupuesto
    public static void menuPresupuesto(GestionPresupuesto presupuesto,
            ArrayList<Empleado> empleados, Scanner entrada) {

        String opcion; // Guarda la opcion que elige el usuario

        // Ciclo que muestra el submenu hasta que el usuario elija regresar (0)
        do {
            System.out.println("\n===== GESTION DE PRESUPUESTO =====");
            System.out.println("1. Asignar presupuesto inicial");
            System.out.println("2. Registrar gasto");
            System.out.println("3. Consultar gastos registrados");
            System.out.println("4. Consultar presupuesto disponible");
            System.out.println("0. Regresar al menu principal");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextLine();

            // Switch que ejecuta la opcion elegida en el submenu de presupuesto
            switch (opcion) {

                case "1":
                    presupuesto.asignarPresupuesto(entrada);
                    break;

                case "2":
                    presupuesto.registrarGasto(empleados, entrada);
                    break;

                case "3":
                    presupuesto.consultarGastos();
                    break;

                case "4":
                    presupuesto.consultarPresupuesto();
                    break;

                case "0":
                    System.out.println("Regresando al menu principal...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            } // Fin switch

        } while (!opcion.equals("0")); // Fin do-while
    } // Fin menuPresupuesto

} // Fin Class