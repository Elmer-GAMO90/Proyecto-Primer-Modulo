import java.util.ArrayList;
import java.util.List;

public class Usuario {
    //Variables de clase
    private String dni;
    private String nombreCompleto;
    private String email;
    private String direccion;
    private String celular;
    private List<ItemVehiculo> itemsAlquilados; //lista de los vehículos que tiene alquilados (es una lista de objetos ItemVehiculo).

    //Crear un constructor
    public Usuario(String dni, String nombreCompleto, String email, String direccion, String celular) {
        this.dni = dni;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
        this.direccion = direccion;
        this.celular = celular;
        this.itemsAlquilados = new ArrayList<>(); //Crea una lista vacía itemsAlquilados para almacenar los vehículos que alquile después.
    }

    //Metodo para gestionar items alquilados
    //Como ItemVehiculo es una clase abstracta, este parámetro puede recibir cualquier objeto que sea una subclase de ItemVehiculo (por ejemplo: Auto, Moto, etc.).
    //itemAlquilado → es el nombre de la variable que va a recibir ese objeto dentro del método.
    public void agregarItemAlquilado(ItemVehiculo itemAlquilado){
        itemsAlquilados.add(itemAlquilado);
    }

    //Método para eliminar
    public void removerItemAlquilado(ItemVehiculo itemAlquilado){
        itemsAlquilados.remove(itemAlquilado);
    }

    //Getters and Setters (métodos de acceso para leer y modificar los atributos privados)
    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public List<ItemVehiculo> getItemsAlquilados() {
        return itemsAlquilados;
    }

    public void setItemsAlquilados(List<ItemVehiculo> itemsAlquilados) {
        this.itemsAlquilados = itemsAlquilados;
    }

    //Método toString

    @Override
    public String toString() {
        return "Usuario{" +
                "dni='" + dni + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", email='" + email + '\'' +
                ", direccion='" + direccion + '\'' +
                ", celular='" + celular + '\'' +
                ", itemsAlquilados=" + itemsAlquilados.size() +
                '}';
    }
}
