public class Main {
    public static void main(String[] args) {
        SistemaBiblioteca sistema = new SistemaBiblioteca();

        //El HashMap
        Material libro1 = new Libro("L001", "Clean Code", 2008, "Robert C. Martin", "978-0132350884");
        Material revista1 = new Revista("R001", "Tech Monthly", 2024, 15, "Tecnología");

        sistema.registrarMaterial(libro1);
        sistema.registrarMaterial(revista1);

        sistema.mostrarCatalogo();

        //El HashSet
        System.out.println("\nRegistrando miembros...");
        System.out.println("Angie: " + sistema.registrarMiembro("Angie Gamboa")); // true
        System.out.println("Angie (repetido): " + sistema.registrarMiembro("Angie Gamboa")); // false

        //ArrayList
        System.out.println("\n--- Prueba de Lista de Espera ---");
        libro1.setDisponible(false); // Prestamos el libro

        sistema.agregarEspera("L001", "Juan Perez");
        sistema.agregarEspera("L001", "Maria Lopez");
        sistema.agregarEspera("L001", "Carlos Ruiz");

        System.out.println("Siguiente en recibir el libro L001: " + sistema.siguienteEnEspera("L001"));
        System.out.println("Siguiente en recibir el libro L001: " + sistema.siguienteEnEspera("L001"));

        //Búsqueda
        System.out.println("\nBuscando material inexistente (X999): " + sistema.buscarMaterial("X999"));
    }
}