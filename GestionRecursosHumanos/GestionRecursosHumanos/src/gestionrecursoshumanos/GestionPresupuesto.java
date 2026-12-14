package gestionrecursoshumanos;

import java.util.ArrayList; // Para usar listas dinamicas (ArrayList)
import java.util.Scanner;   // Para leer datos del teclado

// Clase encargada de administrar el presupuesto
public class GestionPresupuesto {

    // Atributos del presupuesto
    private double presupuestoInicial;    // Monto con el que se empezo
    private double presupuestoDisponible; // Monto que queda despues de los gastos

    // Lista donde se guardan todos los gastos registrados
    private ArrayList<Gasto> gastos = new ArrayList<>();

    // Constructor: el presupuesto empieza en 0
    public GestionPresupuesto() {
        presupuestoInicial = 0;
        presupuestoDisponible = 0;
    } // Fin constructor

    // Metodo que lee un numero entero del teclado y valida que sea correcto
    private int leerEntero(Scanner entrada, String mensaje) {

        int numero = 0;         // Numero que se va a devolver
        boolean valido = false; // Indica si lo que escribio el usuario es un numero

        // Ciclo que repite la pregunta hasta que el usuario escriba un numero valido
        do {
            System.out.print(mensaje);

            // try: intenta convertir el texto a numero entero
            try {
                numero = Integer.parseInt(entrada.nextLine().trim());
                valido = true; // Si no hubo error, el dato es valido
            } catch (NumberFormatException e) {
                // catch: se ejecuta si el usuario escribio letras o simbolos
                System.out.println("Error: debe ingresar un numero valido.");
            } // Fin try-catch
        } while (!valido); // Fin do-while

        return numero;
    } // Fin leerEntero

    // Metodo que lee un numero decimal del teclado y valida que sea correcto
    private double leerDecimal(Scanner entrada, String mensaje) {

        double numero = 0;      // Numero que se va a devolver
        boolean valido = false; // Indica si lo que escribio el usuario es un numero

        // Ciclo que repite la pregunta hasta que el usuario escriba un numero valido
        do {
            System.out.print(mensaje);

            // try: intenta convertir el texto a numero decimal
            try {
                numero = Double.parseDouble(entrada.nextLine().trim());

                // Se rechazan valores raros como NaN o Infinity
                if (Double.isNaN(numero) || Double.isInfinite(numero)) {
                    System.out.println("Error: debe ingresar un numero valido.");
                } else {
                    valido = true; // Si no hubo error, el dato es valido
                } // Fin if-else
            } catch (NumberFormatException e) {
                // catch: se ejecuta si el usuario escribio letras o simbolos
                System.out.println("Error: debe ingresar un numero valido.");
            } // Fin try-catch
        } while (!valido); // Fin do-while

        return numero;
    } // Fin leerDecimal

    // Asignar el presupuesto inicial de la empresa
    public void asignarPresupuesto(Scanner entrada) {

        // Se lee el monto con el metodo que valida que sea un numero
        double monto = leerDecimal(entrada, "Ingrese el presupuesto inicial: L ");

        // El presupuesto debe ser mayor que cero
        if (monto > 0) {
            presupuestoInicial = monto;
            presupuestoDisponible = monto;

            System.out.println("Presupuesto asignado correctamente.");
            System.out.println("Presupuesto disponible: L "
                    + presupuestoDisponible);

        } else {
            System.out.println("El presupuesto debe ser mayor que cero.");
        } // Fin if-else
    } // Fin asignarPresupuesto

    // Registrar un gasto y descontarlo del presupuesto
    public void registrarGasto(ArrayList<Empleado> empleados,
            Scanner entrada) {

        // No se puede registrar un gasto si todavia no hay presupuesto
        if (presupuestoInicial == 0) {
            System.out.println("Primero debe asignar un presupuesto.");
            return;
        } // Fin if

        // Menu con los tipos de gasto
        System.out.println("\n--- REGISTRAR GASTO ---");
        System.out.println("1. Sueldo");
        System.out.println("2. Bonificacion");
        System.out.println("3. Horas extras");
        System.out.println("4. Otros gastos");

        // Se lee la opcion con el metodo que valida que sea un numero
        int opcion = leerEntero(entrada, "Seleccione el tipo de gasto: ");

        String tipo = "";                 // Nombre del tipo de gasto elegido
        String idEmpleado = "No aplica";  // ID del empleado (si el gasto lo requiere)

        // Switch que convierte el numero elegido en el nombre del gasto
        switch (opcion) {
            case 1:
                tipo = "Sueldo";
                break;
            case 2:
                tipo = "Bonificacion";
                break;
            case 3:
                tipo = "Horas extras";
                break;
            case 4:
                tipo = "Otros gastos";
                break;
            default:
                System.out.println("Opcion no valida.");
                return;
        } // Fin switch

        // Los gastos de tipo 1, 2 y 3 pertenecen a un empleado, por eso se pide su ID
        if (opcion >= 1 && opcion <= 3) {

            System.out.print("Ingrese el ID del empleado: ");
            idEmpleado = entrada.nextLine();

            boolean encontrado = false; // Indica si el empleado existe

            // Ciclo que busca el empleado en la lista
            for (int i = 0; i < empleados.size(); i++) {
                if (empleados.get(i).getId().equalsIgnoreCase(idEmpleado)) {
                    encontrado = true;
                    break;
                } // Fin if
            } // Fin for

            // Si el empleado no existe se cancela el gasto
            if (!encontrado) {
                System.out.println("No se encontro el empleado.");
                return;
            } // Fin if
        } // Fin if

        System.out.print("Ingrese una descripcion: ");
        String descripcion = entrada.nextLine();

        // Se lee el monto con el metodo que valida que sea un numero
        double monto = leerDecimal(entrada, "Ingrese el monto: L ");

        // El monto debe ser mayor que cero
        if (monto <= 0) {
            System.out.println("El monto debe ser mayor que cero.");
            return;
        } // Fin if

        // El monto no puede ser mayor que lo que queda de presupuesto
        if (monto > presupuestoDisponible) {
            System.out.println("No hay suficiente presupuesto disponible.");
            return;
        } // Fin if

        // Se crea el objeto gasto con los datos ingresados
        Gasto nuevoGasto = new Gasto(tipo, idEmpleado, descripcion, monto);

        gastos.add(nuevoGasto);          // Se guarda en la lista de gastos
        presupuestoDisponible -= monto;  // Se descuenta del presupuesto

        System.out.println("Gasto registrado correctamente.");
        System.out.println("Presupuesto disponible: L "
                + presupuestoDisponible);
    } // Fin registrarGasto

    // Consultar los gastos registrados
    public void consultarGastos() {

        System.out.println("\n--- GASTOS REGISTRADOS ---");

        // Si no hay gastos se muestra un mensaje
        if (gastos.isEmpty()) {
            System.out.println("No hay gastos registrados.");
            return;
        } // Fin if

        // Ciclo que recorre la lista y muestra cada gasto
        for (int i = 0; i < gastos.size(); i++) {

            System.out.println("\nGasto #" + (i + 1));
            System.out.println("Tipo: " + gastos.get(i).getTipo());
            System.out.println("ID del empleado: "
                    + gastos.get(i).getIdEmpleado());
            System.out.println("Descripcion: "
                    + gastos.get(i).getDescripcion());
            System.out.println("Monto: L "
                    + gastos.get(i).getMonto());
        } // Fin for
    } // Fin consultarGastos

    // Consultar el resumen del presupuesto
    public void consultarPresupuesto() {

        System.out.println("\n--- RESUMEN DEL PRESUPUESTO ---");

        System.out.println("Presupuesto inicial: L "
                + presupuestoInicial);

        // El total gastado es el presupuesto inicial menos lo que queda
        System.out.println("Total gastado: L "
                + (presupuestoInicial - presupuestoDisponible));

        System.out.println("Presupuesto disponible: L "
                + presupuestoDisponible);
    } // Fin consultarPresupuesto
    
    
    // Metodo que devuelve el presupuesto inicial (lo usa GestionArchivos para guardar)
    public double getPresupuestoInicial() {
        return presupuestoInicial;
    } // Fin getPresupuestoInicial

    // Metodo que devuelve el presupuesto disponible (lo usa GestionArchivos para guardar)
    public double getPresupuestoDisponible() {
        return presupuestoDisponible;
    } // Fin getPresupuestoDisponible

    // Metodo que devuelve la lista de gastos (para guardarlos o cargarlos desde el archivo)
    public ArrayList<Gasto> getGastos() {
        return gastos;
    } // Fin getGastos

    // Metodo que restaura los montos del presupuesto al cargar el archivo
    public void restaurarPresupuesto(double inicial, double disponible) {
        presupuestoInicial = inicial;
        presupuestoDisponible = disponible;
    } // Fin restaurarPresupuesto

} // Fin Class