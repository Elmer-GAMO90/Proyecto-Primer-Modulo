//Una interfaz es como un contrato. Define qué métodos deben existir en una clase, pero no dice cómo se implementan.
//Cualquier clase que implemente Alquilable está obligada a escribir su propia versión de estos métodos.
public interface Alquilable {
    boolean alquilar(Usuario usuario);
    boolean devolver();
    boolean puedeSerAlquilado();
    double calcularMulta();
}
