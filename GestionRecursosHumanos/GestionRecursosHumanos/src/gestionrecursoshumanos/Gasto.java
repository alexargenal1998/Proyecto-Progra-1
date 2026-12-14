package gestionrecursoshumanos;

// Clase para almacenar la información de los gastos
public class Gasto {

    // Atributos: son los datos que guarda cada gasto
    private String tipo;        // Tipo de gasto: Sueldo, Bonificacion, etc.
    private String idEmpleado;  // ID del empleado relacionado (o "No aplica")
    private String descripcion; // Descripcion breve del gasto
    private double monto;       // Monto del gasto en lempiras

    // Constructor: recibe los datos y los guarda en los atributos del objeto
    public Gasto(String tipo, String idEmpleado,
            String descripcion, double monto) {
        this.tipo = tipo;
        this.idEmpleado = idEmpleado;
        this.descripcion = descripcion;
        this.monto = monto;
    } // Fin constructor

    // Métodos para consultar los datos
    // Metodo que devuelve el tipo de gasto
    public String getTipo() {
        return tipo;
    } // Fin getTipo

    // Metodo que devuelve el ID del empleado
    public String getIdEmpleado() {
        return idEmpleado;
    } // Fin getIdEmpleado

    // Metodo que devuelve la descripcion
    public String getDescripcion() {
        return descripcion;
    } // Fin getDescripcion

    // Metodo que devuelve el monto
    public double getMonto() {
        return monto;
    } // Fin getMonto
} // Fin Class