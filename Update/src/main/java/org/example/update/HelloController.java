package org.example.update;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtApellido;

    @FXML
    private TextField txtCedula;

    private Credenciales seleccionado;

    @FXML
    private TableView<Credenciales> tableView;

    @FXML
    private TextField txtId;

    private void limpiarCampos() {
        txtNombre.clear();
        txtApellido.clear();
        txtCedula.clear();
        seleccionado = null;
    }

    @FXML
    void guardar() {

        Credenciales credenciales = new Credenciales();

        credenciales.setNombre(txtNombre.getText());
        credenciales.setApellido(txtApellido.getText());
        credenciales.setCedula(Integer.parseInt(txtCedula.getText()));

        CredencialesDAO dao = new CredencialesDAOImpl();

        if (dao.guardar(credenciales)) {

            System.out.println("Guardado correctamente");

            limpiarCampos();

        } else {

            System.out.println("Error al guardar");
        }
    }

    @FXML
    void actualizar() {

        Credenciales credenciales = new Credenciales();

        credenciales.setId(Integer.parseInt(txtId.getText()));
        credenciales.setNombre(txtNombre.getText());
        credenciales.setApellido(txtApellido.getText());
        credenciales.setCedula(Integer.parseInt(txtCedula.getText()));

        CredencialesDAO dao = new CredencialesDAOImpl();

        if (dao.actualizar(credenciales)) {

            System.out.println("Actualizado correctamente");

            txtId.clear();
            txtNombre.clear();
            txtApellido.clear();
            txtCedula.clear();

        } else {

            System.out.println("Error al actualizar");
        }
    }
}
