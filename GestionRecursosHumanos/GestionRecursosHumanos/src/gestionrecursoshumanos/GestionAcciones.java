package gestionrecursoshumanos;

import java.util.ArrayList; // Para usar listas dinamicas (ArrayList)
import java.util.Scanner;   // Para leer datos del teclado

// Clase encargada de registrar y consultar las acciones correctivas
public class GestionAcciones {

    // Metodo que registra una nueva accion correctiva a un empleado
    public void registrarAccion(ArrayList<Empleado> empleados,
            ArrayList<AccionCorrectiva> acciones, Scanner entrada) {

        System.out.println("\n--- REGISTRO DE ACCION CORRECTIVA ---");

        // Si no hay empleados registrados no se puede registrar ninguna accion
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return; // Sale del metodo
        } // Fin if

        // Se pide el ID del empleado al que se le aplicara la accion
        System.out.print("Ingrese el ID del empleado: ");
        String id = entrada.nextLine();

        // Variable que indica si el empleado fue encontrado en la lista
        boolean existe = false;

        // Ciclo que recorre la lista de empleados buscando el ID ingresado
        for (int i = 0; i < empleados.size(); i++) {
            if (empleados.get(i).getId().equalsIgnoreCase(id)) {
                existe = true; // Se encontro el empleado
                break;         // Se sale del ciclo porque ya no hace falta seguir
            } // Fin if
        } // Fin for

        // Si el empleado no existe se cancela el registro
        if (!existe) {
            System.out.println("No se encontro un empleado con ese ID.");
            return;
        } // Fin if

        // Menu para elegir el tipo de accion
        System.out.println("\nSeleccione el tipo de accion:");
        System.out.println("1. Verbal");
        System.out.println("2. Escrita");
        System.out.println("3. Suspension");
        System.out.print("Opcion: ");
        String tipo = entrada.nextLine();

        // Switch que convierte el numero elegido en el nombre del tipo de accion
        switch (tipo) {
            case "1":
                tipo = "Verbal";
                break;
            case "2":
                tipo = "Escrita";
                break;
            case "3":
                tipo = "Suspension";
                break;
            default:
                System.out.println("Opcion no valida.");
                return;
        } // Fin switch tipo

        // Menu para elegir el motivo de la accion
        System.out.println("\nSeleccione el motivo:");
        System.out.println("1. Desempeno");
        System.out.println("2. Comportamiento");
        System.out.println("3. Otro");
        System.out.print("Opcion: ");
        String motivo = entrada.nextLine();

        // Switch que convierte el numero elegido en el nombre del motivo
        switch (motivo) {
            case "1":
                motivo = "Desempeno";
                break;
            case "2":
                motivo = "Comportamiento";
                break;
            case "3":
                motivo = "Otro";
                break;
            default:
                System.out.println("Opcion no valida.");
                return;
        } // Fin switch motivo

        // Se pide la fecha en que se realizo la accion
        System.out.print("Ingrese la fecha de la accion: ");
        String fecha = entrada.nextLine();

        // Validacion: la fecha no puede quedar vacia
        if (fecha.isEmpty()) {
            System.out.println("Debe ingresar una fecha.");
            return;
        } // Fin if

        // Se crea el objeto con todos los datos de la accion
        AccionCorrectiva nuevaAccion =
                new AccionCorrectiva(id, tipo, motivo, fecha);

        // Se guarda la accion en la lista de acciones
        acciones.add(nuevaAccion);

        System.out.println("Accion correctiva registrada correctamente.");
    } // Fin registrarAccion

    // Consultar todas las acciones correctivas registradas
    public void consultarHistorial(ArrayList<Empleado> empleados,
            ArrayList<AccionCorrectiva> acciones) {

        System.out.println("\n--- HISTORIAL DE ACCIONES CORRECTIVAS ---");

        // Si no hay acciones se muestra un mensaje y se sale
        if (acciones.isEmpty()) {
            System.out.println("No hay acciones correctivas registradas.");
            return;
        } // Fin if

        // Ciclo que recorre todas las acciones y las muestra una por una
        for (int i = 0; i < acciones.size(); i++) {

            System.out.println("\nAccion #" + (i + 1));

            System.out.println("ID del empleado: "
                    + acciones.get(i).getIdEmpleado());

            // Ciclo que busca el nombre del empleado usando el ID de la accion
            for (int j = 0; j < empleados.size(); j++) {

                if (empleados.get(j).getId().equalsIgnoreCase(
                        acciones.get(i).getIdEmpleado())) {

                    System.out.println("Nombre: "
                            + empleados.get(j).getNombre());
                } // Fin if
            } // Fin for j

            System.out.println("Tipo: " + acciones.get(i).getTipo());
            System.out.println("Motivo: " + acciones.get(i).getMotivo());
            System.out.println("Fecha: " + acciones.get(i).getFecha());
        } // Fin for i
    } // Fin consultarHistorial
} // Fin Class