import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

//Creacion de una clase abstracta (no se puede crear un objeto directamente de esta clase)
//Solo se pueden crear objetos de sus clases hijas, Se usa cuando quieres definir un modelo general, algunos métodos sin implementar (cada hijo los implementa a su manera
public abstract class ItemVehiculo {
    //Declaracion de variables
    private String marca;
    private String modelo;
    private EstadoVehiculo estado;
    private LocalDate fechaAlquiler;
    private Usuario usuarioPrestamo; //Objeto de tipo Usuario

    //Creación de un constructor protegido, solo las clases hijas pueden llamarlo, o dentro del mismo paquete
    protected ItemVehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.estado = EstadoVehiculo.DISPONIBLE; //Cuando se crea un vehículo, siempre comienza en estado DISPONIBLE
        this.fechaAlquiler = null;
        this.usuarioPrestamo = null;
    }

    // Metodo abstracto, las clases hijas están obligadas a implementar.
    public abstract int getDiasAlquiler();

    // Define el algoritmo general en la clase padre, calcula si el usuario se pasó del tiempo límite de alquiler
    public long getDiasRetraso(){
        if (fechaAlquiler == null){
            return 0;
        }

        LocalDate fechaLimite = fechaAlquiler.plusDays(getDiasAlquiler()); //calcula la fecha máxima en la que debía devolver el vehículo.
        LocalDate hoy = LocalDate.now(); //Hoy es la fecha actual

        if (hoy.isAfter(fechaLimite)){ //Si la fecha actual (hoy) es posterior a esa fecha límite
            return ChronoUnit.DAYS.between(fechaLimite, hoy); //devuelve los días de retraso.
        }
        return 0; //Si no hay retraso, devuelve 0
    }

    //Creación de los Getters and Setters (no exponer directamente las variables, encapsulamiento)
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public EstadoVehiculo getEstado() {
        return estado;
    }

    public void setEstado(EstadoVehiculo estado) {
        this.estado = estado;
    }

    public LocalDate getFechaAlquiler() {
        return fechaAlquiler;
    }

    public void setFechaAlquiler(LocalDate fechaAlquiler) {
        this.fechaAlquiler = fechaAlquiler;
    }

    public Usuario getUsuarioPrestamo() {
        return usuarioPrestamo;
    }

    public void setUsuarioPrestamo(Usuario usuarioPrestamo) {
        this.usuarioPrestamo = usuarioPrestamo;
    }

    //Método toString, Se usa para mostrar el objeto en forma de texto legible
    @Override
    public String toString() {
        return String.format("%s: %s; [%s]", marca, modelo, estado.getDescripcion());
        }
}
