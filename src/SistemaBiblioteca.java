
import java.util.*;

public class SistemaBiblioteca {

    private Map<String, Material> catalogo = new HashMap<>();

    private Map<String, List<String>> listasEspera = new HashMap<>();

    private Set<String> miembros = new HashSet<>();


    public void registrarMaterial(Material m) {
        catalogo.put(m.getCodigo(), m);
    }

    public Material buscarMaterial(String codigo) {
        return catalogo.get(codigo);
    }

    public void mostrarCatalogo() {
        System.out.println("\n--- Catálogo de la Biblioteca ---");
        for (Material m : catalogo.values()) {
            m.mostrarInfo();
        }
    }

    // 
    public void agregarEspera(String codigoMaterial, String usuario) {
        if (!listasEspera.containsKey(codigoMaterial)) {
            listasEspera.put(codigoMaterial, new ArrayList<>());
        }
        listasEspera.get(codigoMaterial).add(usuario);
        System.out.println("Usuario " + usuario + " agregado a la fila de: " + codigoMaterial);
    }

    public String siguienteEnEspera(String codigoMaterial) {
        List<String> fila = listasEspera.get(codigoMaterial);
        if (fila != null && !fila.isEmpty()) {
            return fila.remove(0); // Elimina y retorna el primero en llegar
        }
        return null;
    }

    //Membresía
    public boolean registrarMiembro(String usuario) {
        return miembros.add(usuario); // Retorna false si ya existe
    }

    public boolean tieneMembresia(String usuario) {
        return miembros.contains(usuario);
    }
}