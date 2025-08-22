import java.time.LocalDate;

//extends ItemVehiculo: hereda los atributos y métodos de ItemVehiculo (marca, modelo, etc.)
//implements Alquilable: está obligada a implementar los métodos de la interfaz Alquilable.
public class Auto extends ItemVehiculo implements Alquilable{
    private String placa;
    private int ruedas;
    private String vin;

    //Sobrecarga de constructores
    public Auto(String marca, String modelo, String placa) {
        super(marca, modelo);
        this.placa = placa;
        this.ruedas = 0;
        this.vin = "";
    }

    public Auto(String marca, String modelo, String placa, int ruedas, String vin) {
        super(marca, modelo);
        this.placa = placa;
        this.ruedas = ruedas;
        this.vin = vin;
    }

    //Métodos de la Interface
    @Override
    public boolean alquilar(Usuario usuario) {
        if (!puedeSerAlquilado()) {
            return false;
        }
        setEstado(EstadoVehiculo.ALQUILADO);
        setFechaAlquiler(LocalDate.now());
        setUsuarioPrestamo(usuario);
        usuario.agregarItemAlquilado(this);
        System.out.println("Auto alquilado: " + getMarca() + " a " + usuario.getNombreCompleto());
        return true;
    }

    @Override
    public boolean devolver() {
        if (getEstado() != EstadoVehiculo.ALQUILADO){
            return false;
        }
        double multa = calcularMulta();
        if(multa > 0){
            System.out.println("Multa por retraso: $" + String.format("%.2f", multa));
        }
        getUsuarioPrestamo().removerItemAlquilado(this);
        setEstado(EstadoVehiculo.DISPONIBLE);
        setFechaAlquiler(null);
        setUsuarioPrestamo(null);
        System.out.println("Auto devuelto: " + getMarca());
        return true;
    }


    @Override
    public boolean puedeSerAlquilado() {
        return getEstado() == EstadoVehiculo.DISPONIBLE;
    }
    //Usa getDiasRetraso() (heredado de ItemVehiculo)
    @Override
    public double calcularMulta() {
        long diasRetraso = getDiasRetraso();
        return diasRetraso > 0 ? diasRetraso * 0.50 : 0.0;
    }

    //Métodos de la clase abstracta ItemVehiculo
    @Override
    public int getDiasAlquiler() {
        return 10;
    }

    //Getters and Setters


    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public int getRuedas() {
        return ruedas;
    }

    public void setRuedas(int ruedas) {
        this.ruedas = ruedas;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }
}
