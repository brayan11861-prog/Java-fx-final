package co.edu.poli.controlador;

import co.edu.poli.modelo.Obra;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.HashMap;
import java.util.Map;

public class Controladorformulario {

    @FXML private Button btt1; // Agregar
    @FXML private Button btt2; // Eliminar
    @FXML private Button btt3; // Editar
    @FXML private Button btt4; // Buscar

    @FXML private TableColumn<Obra, Integer> columna1; // ID
    @FXML private TableColumn<Obra, String> columna2;  // Título
    @FXML private TableColumn<Obra, Integer> columna3; // Año
    @FXML private TableColumn<Obra, String> columna4;  // Autor
    @FXML private TableColumn<Obra, String> columna5;  // Técnica
    @FXML private TableColumn<Obra, String> columna6;  // Accesorio (Sí/No)

    @FXML private TableView<Obra> table;

    @FXML private TextField txt1; // ID (en tu FXML aparece "Serial...")
    @FXML private TextField txt2; // Título (en tu FXML aparece "Nombre de obra...")
    @FXML private TextField txt3; // Año  (en tu FXML aparece "Catalogo...")
    @FXML private TextField txt4; // Autor
    @FXML private TextField txt5; // Técnica (en tu FXML aparece "Ubicacion...")

    @FXML private RadioButton opc1; // Sí
    @FXML private RadioButton opc2; // No

    private final ObservableList<Obra> listaObras = FXCollections.observableArrayList();
    private final Map<Obra, String> accesorioTemporal = new HashMap<>();
    private ToggleGroup grupoAccesorio;

    @FXML
    public void initialize() {
        // ToggleGroup para radio buttons
        grupoAccesorio = new ToggleGroup();
        opc1.setToggleGroup(grupoAccesorio);
        opc2.setToggleGroup(grupoAccesorio);

        // Columnas: ligar con getters de Obra
        columna1.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getId()).asObject());
        columna2.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        columna3.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getAnio()).asObject());
        columna4.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAutor()));
        columna5.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTecnica()));

        // Columna accesorio: calculada desde el Map (sin tocar Obra)
        columna6.setCellValueFactory(cellData -> {
            Obra obra = cellData.getValue();
            String v = accesorioTemporal.getOrDefault(obra, ""); // si no existe muestra vacío
            return new SimpleStringProperty(v);
        });

        table.setItems(listaObras);

        // Cuando se selecciona una fila, llenar los campos para editar
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                txt1.setText(String.valueOf(newSel.getId()));
                txt2.setText(newSel.getTitulo());
                txt3.setText(String.valueOf(newSel.getAnio()));
                txt4.setText(newSel.getAutor());
                txt5.setText(newSel.getTecnica());

                String acc = accesorioTemporal.getOrDefault(newSel, "");
                if ("Sí".equals(acc)) {
                    opc1.setSelected(true);
                } else if ("No".equals(acc)) {
                    opc2.setSelected(true);
                } else {
                    grupoAccesorio.selectToggle(null);
                }
            }
        });
    }

    @FXML
    void click(ActionEvent event) {
        Object source = event.getSource();
        if (source == btt1) agregarObra();
        else if (source == btt2) eliminarObra();
        else if (source == btt3) editarObra();
        else if (source == btt4) buscarObra();
    }

    private void agregarObra() {
        // Validación básica
        if (txt1.getText().isEmpty() || txt2.getText().isEmpty() || txt3.getText().isEmpty()
                || txt4.getText().isEmpty() || txt5.getText().isEmpty()
                || (!opc1.isSelected() && !opc2.isSelected())) {
            mostrarAlerta("Todos los campos son obligatorios y debe elegir Sí o No.");
            return;
        }

        try {
            int id = Integer.parseInt(txt1.getText().trim());
            int anio = Integer.parseInt(txt3.getText().trim());
            String titulo = txt2.getText().trim();
            String autor = txt4.getText().trim();
            String tecnica = txt5.getText().trim();
            String accesorio = opc1.isSelected() ? "Sí" : "No";

            Obra nueva = new Obra(id, titulo, autor, anio, tecnica);

            // Guardamos accesorio en el Map usando la referencia del objeto
            accesorioTemporal.put(nueva, accesorio);

            listaObras.add(nueva);
            table.refresh();
            limpiarCampos();
        } catch (NumberFormatException e) {
            mostrarAlerta("ID y Año deben ser números enteros válidos.");
        }
    }

    private void eliminarObra() {
        Obra seleccionada = table.getSelectionModel().getSelectedItem();
        if (seleccionada != null) {
            listaObras.remove(seleccionada);
            accesorioTemporal.remove(seleccionada);
            limpiarCampos();
        } else {
            mostrarAlerta("Seleccione una obra para eliminar.");
        }
    }

    private void editarObra() {
        Obra seleccionada = table.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta("Seleccione una obra para editar.");
            return;
        }

        // Validación
        if (txt1.getText().isEmpty() || txt2.getText().isEmpty() || txt3.getText().isEmpty()
                || txt4.getText().isEmpty() || txt5.getText().isEmpty()
                || (!opc1.isSelected() && !opc2.isSelected())) {
            mostrarAlerta("Todos los campos son obligatorios y debe elegir Sí o No.");
            return;
        }

        try {
            seleccionada.setId(Integer.parseInt(txt1.getText().trim()));
            seleccionada.setTitulo(txt2.getText().trim());
            seleccionada.setAnio(Integer.parseInt(txt3.getText().trim()));
            seleccionada.setAutor(txt4.getText().trim());
            seleccionada.setTecnica(txt5.getText().trim());
            String accesorio = opc1.isSelected() ? "Sí" : "No";
            accesorioTemporal.put(seleccionada, accesorio);

            table.refresh();
            limpiarCampos();
        } catch (NumberFormatException e) {
            mostrarAlerta("ID y Año deben ser números enteros válidos.");
        }
    }

    private void buscarObra() {
        String texto = txt1.getText().trim();
        if (texto.isEmpty()) {
            mostrarAlerta("Ingrese el ID de la obra a buscar.");
            return;
        }
        try {
            int idBuscar = Integer.parseInt(texto);
            for (Obra o : listaObras) {
                if (o.getId() == idBuscar) {
                    table.getSelectionModel().select(o);
                    table.scrollTo(o);
                    return;
                }
            }
            mostrarAlerta("No se encontró una obra con ese ID.");
        } catch (NumberFormatException e) {
            mostrarAlerta("El ID debe ser un número entero.");
        }
    }

    private void limpiarCampos() {
        txt1.clear();
        txt2.clear();
        txt3.clear();
        txt4.clear();
        txt5.clear();
        grupoAccesorio.selectToggle(null);
        table.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Información");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
