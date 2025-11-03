package co.edu.poli.servicios;

import co.edu.poli.modelo.Actividad;

public interface OperacionCRUD {

    boolean create(Actividad a);

    Actividad read(String serial);

    boolean update(String serial, Actividad nueva);

    boolean delete(String serial);

    void listar();
}
