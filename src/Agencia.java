import java.util.HashMap;
import java.util.Map;
//Esta Agencia es como el “centro de operaciones” que administra:
//vehículos (ItemVehiculo) y clientes (Usuario).
public class Agencia {
    //Variables de clase
    //Usamos Map porque permite búsquedas rápidas con la clave (marca o dni).
    private String nombre;
    private Map<String, ItemVehiculo> catalogo; //Map, donde la clave es la marca del vehículo y el valor es el objeto ItemVehiculo.
    private Map<String, Usuario> usuarios;

    //Constructor
    public Agencia(String nombre) {
        this.nombre = nombre;
        this.catalogo = new HashMap<>();
        this.usuarios = new HashMap<>(); //Inicializa los HashMap vacíos para guardar vehículos y usuarios.
    }
    //Agrega un vehículo al catálogo. La clave será la marca
    public void agregarItem(ItemVehiculo item){
        catalogo.put(item.getMarca(), item);
        System.out.println("Vehículo agregado al catálogo: " + item.getMarca());
    }
    //Busca un vehículo por marca.
    public ItemVehiculo buscarItem(String marca){
        return catalogo.get(marca);
    }
    //Registra un usuario en la agencia. La clave será el DNI.
    public void registrarUsuario(Usuario usuario){
        usuarios.put(usuario.getDni(), usuario);
        System.out.println("Usuario registrado: " + usuario.getNombreCompleto());
    }
    //Buscar un usuario por DNI.
    public Usuario buscarUsuario(String dni){
        return usuarios.get(dni);
    }


    public boolean prestarItem(String codigoItem, String dni){
        ItemVehiculo item = buscarItem(codigoItem);
        Usuario usuario = buscarUsuario(dni);

        if (item == null){
            System.out.println("Item no encontrado: " + codigoItem);
            return false;
        }
        if (usuario == null){
            System.out.println("Usuario no encontrado: " + dni);
            return false;
        }

        // POLIMORFISMO: Verificamos si el item implementa Alquilable
        if (item instanceof Alquilable){
            Alquilable alquilable = (Alquilable) item; //Casting
            return alquilable.alquilar(usuario);

        }else {
            System.out.println("Este ítem no se puede alquilar: " + item.getMarca());
            return false;
        }
    }


    public boolean devolverItem(String codigoItem){
        ItemVehiculo item = buscarItem(codigoItem);

        if (item == null){
            System.out.println("Item no encontrado: " + codigoItem);
            return false;
        }

        if (item instanceof Alquilable){
            Alquilable alquilable = (Alquilable) item; //Casting
            return alquilable.devolver();
        }else {
            System.out.println("Este vehículo no es alquilable: " + item.getMarca());
            return false;
        }
    }


    public void mostrarCatalogo(){
        System.out.println("\n Catálogo de la Agencia " + nombre.toUpperCase());
        System.out.println("=" + "=".repeat(nombre.length() + 25));

        if (catalogo.isEmpty()){
            System.out.println("El catálogo está vacío.");
            return;
        }
        // POLIMORFISMO: Cada item se muestra según su implementación específica de toString()
        catalogo.values().forEach(System.out::println);
    }


    public void mostrarUsuarios(){
        System.out.println("\n USUARIOS REGISTRADOS");
        System.out.println("=============================");

        if (usuarios.isEmpty()){
            System.out.println("No hay usuarios registrados.");
            return;
        }
        //Streams
        usuarios.values().forEach(System.out::println);

        //for (Usuario usuario : usuarios.values()){
            //System.out.println(usuario.getDni());
        //}
    }


    public void mostrarEstadisticas() {
        /*System.out.println("\n ESTADÍSTICAS DE LA AGENCIA");
        System.out.println("===================================");

        //Streams
        long itemsDisponibles = catalogo.values().stream()
                .filter(item -> item.getEstado() == EstadoVehiculo.ALQUILADO).count();

        System.out.println("Total de ítems: " + catalogo.size());
        System.out.println("Items disponibles: " + itemsDisponibles);
        //System.out.println("Items prestados: " + itemsPrestados);
        System.out.println("Usuarios registrados: " + usuarios.size());*/

        System.out.println("\n ESTADÍSTICAS DE LA AGENCIA");
        System.out.println("===================================");

        int totalItems = catalogo.size();

        // Contar cuántos están disponibles
        int disponibles = 0;
        for (ItemVehiculo item : catalogo.values()) {
            if (item.getEstado() == EstadoVehiculo.DISPONIBLE) {
                disponibles++;
            }
        }

        int totalUsuarios = usuarios.size();

        System.out.println("Total de ítems: " + totalItems);
        System.out.println("Items disponibles: " + disponibles);
        System.out.println("Usuarios registrados: " + totalUsuarios);


    }
}
