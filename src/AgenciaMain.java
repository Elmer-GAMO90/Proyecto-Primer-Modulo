public class AgenciaMain {

    public static void main(String[] args) {
        //Mensaje inicial del sistema
        System.out.println("\n SISTEMA DE AGENCIA DE VEHÍCULOS");
        System.out.println("==================================");
        System.out.println("Ven y disfruta de esta aventura... \n");

        //Creación de objetos
        Agencia agencia = new Agencia("Rental Car");

        //POLIMORFISMO: Diferentes tipos de items, todos tratados como ItemVehiculo
        //También se aprecia distintos constructores (sobrecarga de constructores)
        System.out.println("Creando items del catálogo...");
        ItemVehiculo carro1 = new Auto("TOYOTA", "YARIS", "HJM-435", 863, "987-84-376-0494-7");
        ItemVehiculo carro2 = new Auto("NISSAN", "WINGROUD", "DFE-4R4");
        ItemVehiculo carro3 = new Auto("HYUNDAI", "CRETA", "DIU-3R4");
        ItemVehiculo moto1 = new Motocicleta("YAMAHA", "R-15", "RTG-H6Y", 149);
        ItemVehiculo moto2 = new Motocicleta("SUZUKI", "GIXXER 150", "ABK-5T5-H6Y", 155);
        ItemVehiculo moto3 = new Motocicleta("KAWASAKI", "VERSYS 300", "KWR-G67", 299);
        ItemVehiculo moto4 = new Motocicleta("HONDA", "CB500X", "AJR-76J", 473);


        // AGREGACIÓN: Agregar ítems a la agencia
        //Cada auto se agrega al catálogo interno de la agencia (mapa de marca → vehículo).
        agencia.agregarItem(carro1);
        agencia.agregarItem(carro2);
        agencia.agregarItem(carro3);
        agencia.agregarItem(moto1);
        agencia.agregarItem(moto2);
        agencia.agregarItem(moto3);
        agencia.agregarItem(moto4);

        //Creación de usuarios
        System.out.println("\n👥 Registrando usuarios...");
        Usuario arrendatario1 = new Usuario("12345678","Ana García", "ana@email.com", "Arequipa","555-0123");
        Usuario arrendatario2 = new Usuario("87654321", "Carlos López", "carlos@email.com", "Tacna","555-0456");
        //Registrar usuarios
        agencia.registrarUsuario(arrendatario1);
        agencia.registrarUsuario(arrendatario2);

        // MOSTRAR ESTADO INICIAL
        agencia.mostrarCatalogo(); //catálogo de vehículos disponibles.
        agencia.mostrarUsuarios(); //lista de usuarios registrados.
        agencia.mostrarEstadisticas(); //Estadísticas iniciales


        // DEMOSTRACIÓN DE PRÉSTAMOS (POLIMORFISMO EN ACCIÓN)
        System.out.println("\n🔄 REALIZANDO ALQUILERES");
        System.out.println("=======================");

        // POLIMORFISMO: Cada tipo de item maneja el alquiler de forma diferente
        agencia.prestarItem("TOYOTA", "12345678"); // Auto
        agencia.prestarItem("HONDA", "87654321"); // Moto


        // MOSTRAR ESTADO DESPUÉS DE ALQUILERES
        System.out.println("\n📊 Estado después de los alquileres:");
        agencia.mostrarCatalogo();
        agencia.mostrarEstadisticas();

        // DEMOSTRACIÓN DE DEVOLUCIONES
        System.out.println("\n↩️  REALIZANDO DEVOLUCIONES");
        System.out.println("==========================");

        agencia.devolverItem("TOYOTA");
        agencia.devolverItem("HONDA");

        // ESTADO FINAL
        System.out.println("\n📊 Estado final:");
        agencia.mostrarCatalogo();
        agencia.mostrarEstadisticas();

    }
}
