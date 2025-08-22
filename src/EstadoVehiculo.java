//Es un tipo especial de clase que representa un conjunto fijo y limitado de valores.
public enum EstadoVehiculo {
    //Valores posibles para el estado de un vehículo
    DISPONIBLE("Disponible para alquilar", "1"),
    ALQUILADO("Actualmente alquilado", "2");

    //Declaracion de variables del enum, final porque no cambian nunca después de ser asignados.
    private final String descripcion;
    private final String idDescrip;

    //Crear un constructor
    EstadoVehiculo(String descripcion, String idDescrip) {
        this.descripcion = descripcion;
        this.idDescrip = idDescrip;
    }

    //Getters
    public String getDescripcion() {
        return descripcion;
    }

    public String getIdDescrip() {
        return idDescrip;
    }

}
