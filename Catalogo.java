package astronomia;

import java.util.ArrayList;

public class Catalogo {
    // Atributo
    private ArrayList<CuerpoCeleste> cuerpos;

    // Constructor
    public Catalogo() {
        this.cuerpos = new ArrayList<>();
    }

    public void agregarCuerpo(CuerpoCeleste cuerpo) {
        cuerpos.add(cuerpo);
        System.out.println("Cuerpo agregado: " + cuerpo.getNombre());
    }

    public void eliminarCuerpo(String nombre) {
        for (int i = 0; i < cuerpos.size(); i++) {
            if (cuerpos.get(i).getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Eliminando: " + cuerpos.get(i).getNombre());
                cuerpos.remove(i);
                return;
            }
        }
        System.out.println("Cuerpo celeste no encontrado: " + nombre);
    }

    public CuerpoCeleste buscarCuerpo(String nombre) {
        for (CuerpoCeleste c : cuerpos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        System.out.println("Cuerpo no encontrado: " + nombre);
        return null;
    }

    public void listarCuerpos() {
        if (cuerpos.isEmpty()) {
            System.out.println("El catálogo está vacío.");
        } else {
            System.out.println("\n--- Catálogo de Cuerpos Celestes ---");
            for (CuerpoCeleste c : cuerpos) {
                System.out.println(c);
            }
            System.out.println("Total: " + cuerpos.size() + " cuerpos.\n");
        }
    }


    public ArrayList<CuerpoCeleste> getCuerpos() {
        return cuerpos;
    }
    @Override
    public String toString() {
        return "Catalogo{" +
                "cuerpos=" + cuerpos +
                '}';
    }
}