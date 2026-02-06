package controller;

import dao.EmployeeDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Employee;

public class EmployeeController {

    // ===== TextFields =====
    @FXML private TextField nameField;
    @FXML private TextField deptField;
    @FXML private TextField salaryField;

    // ===== TableView =====
    @FXML private TableView<Employee> tableView;
    @FXML private TableColumn<Employee, Integer> idCol;
    @FXML private TableColumn<Employee, String> nameCol;
    @FXML private TableColumn<Employee, String> deptCol;
    @FXML private TableColumn<Employee, Double> salaryCol;

    private ObservableList<Employee> empList;

    // ===== INITIALIZE =====
    @FXML
    public void initialize() {

        idCol.setCellValueFactory(
            data -> new javafx.beans.property.SimpleIntegerProperty(
                data.getValue().getId()
            ).asObject()
        );

        nameCol.setCellValueFactory(
            data -> new javafx.beans.property.SimpleStringProperty(
                data.getValue().getName()
            )
        );

        deptCol.setCellValueFactory(
            data -> new javafx.beans.property.SimpleStringProperty(
                data.getValue().getDepartment()
            )
        );

        salaryCol.setCellValueFactory(
            data -> new javafx.beans.property.SimpleDoubleProperty(
                data.getValue().getSalary()
            ).asObject()
        );

        loadEmployees();

        // Fill fields when row is selected
        tableView.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldVal, newVal) -> {
                if (newVal != null) {
                    nameField.setText(newVal.getName());
                    deptField.setText(newVal.getDepartment());
                    salaryField.setText(String.valueOf(newVal.getSalary()));
                }
            }
        );
    }

    // ===== LOAD DATA =====
    private void loadEmployees() {
        empList = FXCollections.observableArrayList(EmployeeDAO.getEmployees());
        tableView.setItems(empList);
    }

    // ===== ADD =====
    @FXML
    public void addEmployee() {
        EmployeeDAO.insertEmployee(
            nameField.getText(),
            deptField.getText(),
            Double.parseDouble(salaryField.getText())
        );
        loadEmployees();
        clearFields();
    }

    // ===== UPDATE =====
    @FXML
    public void updateEmployee() {
        Employee emp = tableView.getSelectionModel().getSelectedItem();
        if (emp != null) {
            EmployeeDAO.updateEmployee(
                emp.getId(),
                nameField.getText(),
                deptField.getText(),
                Double.parseDouble(salaryField.getText())
            );
            loadEmployees();
            clearFields();
        }
    }

    // ===== DELETE =====
    @FXML
    public void deleteEmployee() {
        Employee emp = tableView.getSelectionModel().getSelectedItem();
        if (emp != null) {
            EmployeeDAO.deleteEmployee(emp.getId());
            loadEmployees();
            clearFields();
        }
    }

    // ===== CLEAR =====
    private void clearFields() {
        nameField.clear();
        deptField.clear();
        salaryField.clear();
    }
}
