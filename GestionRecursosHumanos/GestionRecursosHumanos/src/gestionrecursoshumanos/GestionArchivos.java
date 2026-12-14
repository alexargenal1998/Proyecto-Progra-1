package gestionrecursoshumanos;

import java.io.BufferedReader; // Para leer un archivo de texto linea por linea
import java.io.File;           // Para revisar si un archivo existe
import java.io.FileReader;     // Para abrir un archivo y leerlo
import java.io.FileWriter;     // Para abrir un archivo y escribir en el
import java.io.IOException;    // Error que puede ocurrir al leer o escribir archivos
import java.io.PrintWriter;    // Para escribir texto en el archivo con println
import java.util.ArrayList;    // Para usar listas dinamicas (ArrayList)

// Clase encargada de guardar y recuperar los datos en archivos de texto
public class GestionArchivos {

    // Nombres de los archivos donde se guardan los datos
    private final String ARCHIVO_EMPLEADOS = "empleados.txt";
    private final String ARCHIVO_ACCIONES = "acciones.txt";
    private final String ARCHIVO_PRESUPUESTO = "presupuesto.txt";

    // Metodo que quita el simbolo | de un texto, porque se usa para separar los datos
    private String limpiar(String texto) {
        return texto.replace("|", " ");
    } // Fin limpiar

    // Guardar todos los empleados en el archivo empleados.txt
    public void guardarEmpleados(ArrayList<Empleado> empleados) {

        // try: intenta abrir el archivo y escribir en el
        try {
            // FileWriter crea (o reemplaza) el archivo y PrintWriter permite usar println
            PrintWriter escritor = new PrintWriter(new FileWriter(ARCHIVO_EMPLEADOS));

            // Ciclo que escribe una linea por cada empleado: id|nombre|correo|sueldo
            for (int i = 0; i < empleados.size(); i++) {
                escritor.println(limpiar(empleados.get(i).getId()) + "|"
                        + limpiar(empleados.get(i).getNombre()) + "|"
                        + limpiar(empleados.get(i).getCorreo()) + "|"
                        + empleados.get(i).getSueldo());
            } // Fin for

            escritor.close(); // Se cierra el archivo para que se guarden los datos

        } catch (IOException e) {
            // catch: se ejecuta si no se pudo escribir en el archivo
            System.out.println("Error al guardar los empleados.");
        } // Fin try-catch
    } // Fin guardarEmpleados

    // Cargar los empleados desde el archivo empleados.txt
    public void cargarEmpleados(ArrayList<Empleado> empleados) {

        File archivo = new File(ARCHIVO_EMPLEADOS);

        // Si el archivo no existe (primera vez que se ejecuta) no hay nada que cargar
        if (!archivo.exists()) {
            return;
        } // Fin if

        try {
            BufferedReader lector = new BufferedReader(new FileReader(archivo));
            String linea; // Guarda cada linea leida del archivo

            // Ciclo que lee el archivo hasta que ya no queden lineas (null)
            while ((linea = lector.readLine()) != null) {

                // split separa la linea en partes usando el simbolo | (queda en un arreglo)
                String[] partes = linea.split("\\|", -1);

                // Solo se carga la linea si tiene las 4 partes esperadas
                if (partes.length == 4) {
                    Empleado nuevo = new Empleado(partes[1], partes[0], partes[2]);
                    nuevo.setSueldo(Double.parseDouble(partes[3]));
                    empleados.add(nuevo);
                } // Fin if
            } // Fin while

            lector.close(); // Se cierra el archivo

        } catch (IOException e) {
            System.out.println("Error al cargar los empleados.");
        } catch (NumberFormatException e) {
            // Se ejecuta si el sueldo en el archivo no es un numero
            System.out.println("El archivo de empleados tiene datos danados.");
        } // Fin try-catch
    } // Fin cargarEmpleados

    // Guardar todas las acciones correctivas en el archivo acciones.txt
    public void guardarAcciones(ArrayList<AccionCorrectiva> acciones) {

        try {
            PrintWriter escritor = new PrintWriter(new FileWriter(ARCHIVO_ACCIONES));

            // Ciclo que escribe una linea por cada accion: id|tipo|motivo|fecha
            for (int i = 0; i < acciones.size(); i++) {
                escritor.println(limpiar(acciones.get(i).getIdEmpleado()) + "|"
                        + limpiar(acciones.get(i).getTipo()) + "|"
                        + limpiar(acciones.get(i).getMotivo()) + "|"
                        + limpiar(acciones.get(i).getFecha()));
            } // Fin for

            escritor.close();

        } catch (IOException e) {
            System.out.println("Error al guardar las acciones correctivas.");
        } // Fin try-catch
    } // Fin guardarAcciones

    // Cargar las acciones correctivas desde el archivo acciones.txt
    public void cargarAcciones(ArrayList<AccionCorrectiva> acciones) {

        File archivo = new File(ARCHIVO_ACCIONES);

        // Si el archivo no existe no hay nada que cargar
        if (!archivo.exists()) {
            return;
        } // Fin if

        try {
            BufferedReader lector = new BufferedReader(new FileReader(archivo));
            String linea;

            // Ciclo que lee el archivo linea por linea
            while ((linea = lector.readLine()) != null) {

                String[] partes = linea.split("\\|", -1);

                // Solo se carga la linea si tiene las 4 partes esperadas
                if (partes.length == 4) {
                    acciones.add(new AccionCorrectiva(
                            partes[0], partes[1], partes[2], partes[3]));
                } // Fin if
            } // Fin while

            lector.close();

        } catch (IOException e) {
            System.out.println("Error al cargar las acciones correctivas.");
        } // Fin try-catch
    } // Fin cargarAcciones

    // Guardar el presupuesto y los gastos en el archivo presupuesto.txt
    public void guardarPresupuesto(GestionPresupuesto presupuesto) {

        try {
            PrintWriter escritor = new PrintWriter(new FileWriter(ARCHIVO_PRESUPUESTO));

            // Primera linea: PRESUPUESTO|inicial|disponible
            escritor.println("PRESUPUESTO|" + presupuesto.getPresupuestoInicial()
                    + "|" + presupuesto.getPresupuestoDisponible());

            // Se obtiene la lista de gastos para guardarlos
            ArrayList<Gasto> gastos = presupuesto.getGastos();

            // Ciclo que escribe una linea por gasto: GASTO|tipo|id|descripcion|monto
            for (int i = 0; i < gastos.size(); i++) {
                escritor.println("GASTO|"
                        + limpiar(gastos.get(i).getTipo()) + "|"
                        + limpiar(gastos.get(i).getIdEmpleado()) + "|"
                        + limpiar(gastos.get(i).getDescripcion()) + "|"
                        + gastos.get(i).getMonto());
            } // Fin for

            escritor.close();

        } catch (IOException e) {
            System.out.println("Error al guardar el presupuesto.");
        } // Fin try-catch
    } // Fin guardarPresupuesto

    // Cargar el presupuesto y los gastos desde el archivo presupuesto.txt
    public void cargarPresupuesto(GestionPresupuesto presupuesto) {

        File archivo = new File(ARCHIVO_PRESUPUESTO);

        // Si el archivo no existe no hay nada que cargar
        if (!archivo.exists()) {
            return;
        } // Fin if

        try {
            BufferedReader lector = new BufferedReader(new FileReader(archivo));
            String linea;

            // Ciclo que lee el archivo linea por linea
            while ((linea = lector.readLine()) != null) {

                String[] partes = linea.split("\\|", -1);

                // Si la linea empieza con PRESUPUESTO se restauran los montos
                if (partes[0].equals("PRESUPUESTO") && partes.length == 3) {
                    presupuesto.restaurarPresupuesto(
                            Double.parseDouble(partes[1]),
                            Double.parseDouble(partes[2]));

                // Si la linea empieza con GASTO se agrega el gasto a la lista
                } else if (partes[0].equals("GASTO") && partes.length == 5) {
                    presupuesto.getGastos().add(new Gasto(
                            partes[1], partes[2], partes[3],
                            Double.parseDouble(partes[4])));
                } // Fin if-else
            } // Fin while

            lector.close();

        } catch (IOException e) {
            System.out.println("Error al cargar el presupuesto.");
        } catch (NumberFormatException e) {
            // Se ejecuta si un monto en el archivo no es un numero
            System.out.println("El archivo de presupuesto tiene datos danados.");
        } // Fin try-catch
    } // Fin cargarPresupuesto

} // Fin Class