package com.example.ejemplofx.controller;

import com.example.ejemplofx.model.User;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;

public class HelloController {

    @FXML
    private TableView<User> tableUsers;
    @FXML
    private TableColumn<User, String> colName;
    @FXML
    private TableColumn<User, Integer> colAge;
    @FXML
    private TableColumn<User, String> colCourse;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtAge;
    @FXML
    private TextField txtCourse;

    private ObservableList<User> users;

    @FXML
    public void initialize() {
        //1. Decir que atributo es cada columna
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));
        colCourse.setCellValueFactory(new PropertyValueFactory<>("course"));
        //2. Set Items (Llenar la tabla )
        users = FXCollections.observableArrayList(
            new User(20, "pacho","calculo Tensorial"),
                new User(22, "Carlos", "calculo diferencial"),
                new User(18, "camila", "programacion I")
        );

        tableUsers.setItems(users);
    }

    @FXML
    private void handleButtonActionAddUser() {
        try {
            String nombre = txtName.getText();
            String curso = txtCourse.getText();
            int edad = Integer.parseInt(txtAge.getText());

            if (nombre.isEmpty() || curso.isEmpty()) {
                mostrarAlerta("Campos vacíos", "Por favor, completa todos los campos");
                return;
            }

            User nuevo = new User(edad, nombre, curso);
            users.add(nuevo);

            // Limpiar campos
            txtName.clear();
            txtAge.clear();
            txtCourse.clear();

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "La edad debe ser un número válido");
        }
    }


    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    public void agregarUser(String name, Integer age,String course) {
        users.add(new User(age,name,course));
    }
}