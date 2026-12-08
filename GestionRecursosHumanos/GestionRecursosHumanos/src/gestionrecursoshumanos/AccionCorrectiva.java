package gestionrecursoshumanos;

public class AccionCorrectiva {

    private String idEmpleado;
    private String tipo;
    private String motivo;
    private String fecha;

    public AccionCorrectiva(String idEmpleado, String tipo,
            String motivo, String fecha) {
        this.idEmpleado = idEmpleado;
        this.tipo = tipo;
        this.motivo = motivo;
        this.fecha = fecha;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public String getTipo() {
        return tipo;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getFecha() {
        return fecha;
    }
}
