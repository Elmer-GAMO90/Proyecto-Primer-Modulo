import java.time.LocalDate;

//Como ItemVehiculo es abstracta, Motocicleta está obligada a implementar el método abstracto getDiasAlquiler().
public class Motocicleta extends ItemVehiculo implements Alquilable{

    //Creación de variables
    private String placa;
    private int cilindrada;

    //Constructor (sobrecarga)
    //protected, lo que significa que solo puede usarse dentro del mismo paquete o en clases hijas.
    protected Motocicleta(String marca, String modelo, String placa) {
        super(marca, modelo);
        this.placa = placa;
        this.cilindrada = 0;
    }

    public Motocicleta(String marca, String modelo, String placa, int cilindrada) {
        super(marca, modelo);
        this.placa = placa;
        this.cilindrada = cilindrada;
    }

    // Métodos de la clase abstracta ItemVehiculo
    @Override
    public int getDiasAlquiler() {
        return 8;
    }

    //Métodos de la Interface
    @Override
    public boolean alquilar(Usuario usuario) {
        if (!puedeSerAlquilado()){
            return false;
        }
        setEstado(EstadoVehiculo.ALQUILADO);
        setFechaAlquiler(LocalDate.now());
        setUsuarioPrestamo(usuario);
        usuario.agregarItemAlquilado(this);
        System.out.println("Motocicleta alquilada: " + getMarca() + " a " + usuario.getNombreCompleto());
        return true;
    }


    @Override
    public boolean devolver() {
        if (getEstado() != EstadoVehiculo.ALQUILADO) {
            return false; }
        getUsuarioPrestamo().removerItemAlquilado(this);
        setEstado(EstadoVehiculo.DISPONIBLE);
        setFechaAlquiler(null);
        setUsuarioPrestamo(null);
        System.out.println("Motocicleta devuelta: " + getMarca());
        return true;
    }


    @Override
    public boolean puedeSerAlquilado() {
        return getEstado() == EstadoVehiculo.DISPONIBLE;
    }

    @Override
    public double calcularMulta() {
        long diasRetraso = getDiasRetraso();
        return diasRetraso > 0 ? diasRetraso * 0.30 : 0.0;
    }

    //Getters and Setters

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }
}
