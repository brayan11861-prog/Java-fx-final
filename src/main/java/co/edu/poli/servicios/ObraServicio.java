package co.edu.poli.servicios;

import java.util.ArrayList;

import co.edu.poli.modelo.Obra;

public class ObraServicio {

    private ArrayList<Obra> obras = new ArrayList<>();

    // CREATE
    public void agregarObra(Obra obra) {
        obras.add(obra);
        System.out.println("✅ Obra agregada correctamente: " + obra.getTitulo());
    }

    // READ
    public void listarObras() {
        if (obras.isEmpty()) {
            System.out.println("📭 No hay obras registradas.");
        } else {
            System.out.println("📚 Lista de obras:");
            for (Obra o : obras) {
                System.out.println(o);
            }
        }
    }

    // UPDATE
    public boolean editarObra(int id, Obra nuevaObra) {
        for (int i = 0; i < obras.size(); i++) {
            if (obras.get(i).getId() == id) { // ✅ getId() correcto
                obras.set(i, nuevaObra);
                System.out.println("✏️ Obra editada correctamente.");
                return true;
            }
        }
        System.out.println("⚠️ No se encontró ninguna obra con ID " + id);
        return false;
    }

    // DELETE
    public boolean eliminarObra(int id) {
        for (Obra o : obras) {
            if (o.getId() == id) { // ✅ getId() correcto
                obras.remove(o);
                System.out.println("🗑️ Obra eliminada correctamente.");
                return true;
            }
        }
        System.out.println("⚠️ No se encontró ninguna obra con ID " + id);
        return false;
    }
}

