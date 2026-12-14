package gestionrecursoshumanos;

import java.util.ArrayList; // Para usar listas dinamicas (ArrayList)
import java.util.Scanner;   // Para leer datos del teclado

// Clase encargada de administrar a los empleados
public class GestionPersonal {

    // Registrar un nuevo empleado
    public void registrarEmpleado(ArrayList<Empleado> empleados, Scanner entrada) {

        System.out.println("\n--- REGISTRO DE EMPLEADO ---");

        // Se piden el nombre y el ID del nuevo empleado
        System.out.print("Ingrese el nombre: ");
        String nombre = entrada.nextLine();

        System.out.print("Ingrese el ID: ");
        String id = entrada.nextLine();

        // Verificar que el ID no esté repetido
        boolean existe = false;

        // Ciclo que recorre la lista comparando el ID ingresado con los existentes
        for (int i = 0; i < empleados.size(); i++) {
            if (empleados.get(i).getId().equalsIgnoreCase(id)) {
                existe = true; // El ID ya esta registrado
                break;
            } // Fin if
        } // Fin for

        // Si el ID ya existe se cancela el registro
        if (existe) {
            System.out.println("Error: Empleado ya existe.");
            return;
        } // Fin if

        System.out.print("Ingrese el direccin correo: ");
        String correo = entrada.nextLine();

        // Validar que los datos no estén vacíos
        if (nombre.isEmpty() || id.isEmpty() || correo.isEmpty()) {
            System.out.println("Error: todos los campos son obligatorios.");
            return;
        } // Fin if

        // Validar el formato básico del correo (debe tener @ y punto)
        if (!correo.contains("@") || !correo.contains(".")) {
            System.out.println("Error: el correo ingresado no es valido.");
            return;
        } // Fin if

        // Se crea el objeto empleado con los datos ingresados
        Empleado nuevoEmpleado = new Empleado(nombre, id, correo);

        // Se agrega el empleado a la lista
        empleados.add(nuevoEmpleado);

        System.out.println("Empleado registrado correctamente.");
    } // Fin registrarEmpleado

    // Eliminar un empleado mediante su ID
    public void eliminarEmpleado(ArrayList<Empleado> empleados, Scanner entrada) {

        System.out.println("\n--- ELIMINAR EMPLEADO ---");

        // Si la lista esta vacia no hay nada que eliminar
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        } // Fin if

        System.out.print("Ingrese el ID del empleado que desea eliminar: ");
        String id = entrada.nextLine();

        // Ciclo que busca el empleado por ID para eliminarlo
        for (int i = 0; i < empleados.size(); i++) {

            if (empleados.get(i).getId().equalsIgnoreCase(id)) {

                empleados.remove(i); // Se elimina el empleado de la lista

                System.out.println("Empleado eliminado correctamente.");
                return; // Se sale porque ya se elimino
            } // Fin if
        } // Fin for

        // Si el ciclo termina sin eliminar, el ID no existe
        System.out.println("Empleado no encontrado.");
    } // Fin eliminarEmpleado

    // Consultar todos los empleados registrados
    public void consultarEmpleados(ArrayList<Empleado> empleados) {

        System.out.println("\n--- LISTADO DE EMPLEADOS ---");

        // Si no hay empleados se muestra un mensaje
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        } // Fin if

        // Ciclo que recorre la lista y muestra los datos de cada empleado
        for (int i = 0; i < empleados.size(); i++) {

            System.out.println("\nEmpleado #" + (i + 1));
            System.out.println("Nombre: " + empleados.get(i).getNombre());
            System.out.println("ID: " + empleados.get(i).getId());
            System.out.println("Correo: " + empleados.get(i).getCorreo());
        } // Fin for
    } // Fin consultarEmpleados

    // Buscar un empleado mediante su ID
    public void buscarEmpleado(ArrayList<Empleado> empleados, Scanner entrada) {

        System.out.println("\n--- BUSCAR EMPLEADO ---");

        System.out.print("Ingrese el ID del empleado: ");
        String id = entrada.nextLine();

        // Variable que indica si se encontro el empleado
        boolean encontrado = false;

        // Ciclo que recorre la lista buscando el ID
        for (int i = 0; i < empleados.size(); i++) {

            if (empleados.get(i).getId().equalsIgnoreCase(id)) {

                // Si lo encuentra, muestra sus datos
                System.out.println("\nEmpleado encontrado:");
                System.out.println("Nombre: " + empleados.get(i).getNombre());
                System.out.println("ID: " + empleados.get(i).getId());
                System.out.println("Correo: " + empleados.get(i).getCorreo());

                encontrado = true;
                break;
            } // Fin if
        } // Fin for

        // Si no lo encontro se muestra un mensaje
        if (!encontrado) {
            System.out.println("No se encontro ningun empleado con ese ID.");
        } // Fin if
    } // Fin buscarEmpleado

    // Modificar los datos de un empleado
    public void modificarEmpleado(ArrayList<Empleado> empleados, Scanner entrada) {

        System.out.println("\n--- MODIFICAR EMPLEADO ---");

        System.out.print("Ingrese el ID del empleado: ");
        String id = entrada.nextLine();

        // Variable que indica si se encontro el empleado
        boolean encontrado = false;

        // Ciclo que busca el empleado que se quiere modificar
        for (int i = 0; i < empleados.size(); i++) {

            if (empleados.get(i).getId().equalsIgnoreCase(id)) {

                System.out.println("Empleado encontrado: "
                        + empleados.get(i).getNombre());

                // Se piden los nuevos datos
                System.out.print("Ingrese el nuevo nombre: ");
                String nombre = entrada.nextLine();

                System.out.print("Ingrese el nuevo correo: ");
                String correo = entrada.nextLine();

                // Validacion: los campos no pueden quedar vacios
                if (nombre.isEmpty() || correo.isEmpty()) {
                    System.out.println("Los campos no pueden estar vacios.");
                    return;
                } // Fin if

                // Validacion: el correo debe tener @ y punto
                if (!correo.contains("@") || !correo.contains(".")) {
                    System.out.println("El correo ingresado no es valido.");
                    return;
                } // Fin if

                // Se actualizan los datos del empleado con los metodos set
                empleados.get(i).setNombre(nombre);
                empleados.get(i).setCorreo(correo);

                System.out.println("Empleado modificado correctamente.");

                encontrado = true;
                break;
            } // Fin if
        } // Fin for

        // Si no lo encontro se muestra un mensaje
        if (!encontrado) {
            System.out.println("No se encontro ningun empleado con ese ID.");
        } // Fin if
    } // Fin modificarEmpleado
} // Fin class