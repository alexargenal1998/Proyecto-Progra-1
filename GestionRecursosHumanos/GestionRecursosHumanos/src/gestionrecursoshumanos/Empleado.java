package gestionrecursoshumanos;

// Clase que guarda la informacion de un empleado
public class Empleado {

    // Atributos: son los datos que guarda cada empleado
    private String nombre; // Nombre del empleado
    private String id;     // ID unico del empleado
    private String correo; // Correo electronico del empleado
    private double sueldo; // Sueldo del empleado

    // Constructor: recibe nombre, id y correo; el sueldo inicia en 0
    public Empleado(String nombre, String id, String correo) {
        this.nombre = nombre;
        this.id = id;
        this.correo = correo;
        this.sueldo = 0;
    } // Fin constructor

    // Metodo que devuelve el nombre
    public String getNombre() {
        return nombre;
    } // Fin getNombre

    // Metodo que devuelve el ID
    public String getId() {
        return id;
    } // Fin getId

    // Metodo que devuelve el correo
    public String getCorreo() {
        return correo;
    } // Fin getCorreo

    // Metodo que devuelve el sueldo
    public double getSueldo() {
        return sueldo;
    } // Fin getSueldo

    // Metodo que cambia el sueldo del empleado
    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    } // Fin setSueldo

    // Metodo que cambia el nombre del empleado
    public void setNombre(String nombre) {
        this.nombre = nombre;
    } // Fin setNombre

    // Metodo que cambia el correo del empleado
    public void setCorreo(String correo) {
        this.correo = correo;
    } // Fin setCorreo
}// Fin Class