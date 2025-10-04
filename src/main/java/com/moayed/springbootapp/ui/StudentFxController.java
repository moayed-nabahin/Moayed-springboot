package com.moayed.springbootapp.ui;

import com.moayed.springbootapp.model.Student;
import com.moayed.springbootapp.service.StudentService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.springframework.stereotype.Component;

@Component
public class StudentFxController {

    private final StudentService service;

    public StudentFxController(StudentService service) {
        this.service = service;
    }

    @FXML
    private TextField nameField;
    @FXML
    private TextField majorField;
    @FXML
    private TextField gradeField;
    @FXML
    private TableView<Student> table;
    @FXML
    private TableColumn<Student, Long> colId;
    @FXML
    private TableColumn<Student, String> colName;
    @FXML
    private TableColumn<Student, String> colMajor;
    @FXML
    private TableColumn<Student, Double> colGrade;

    private final ObservableList<Student> data = FXCollections.observableArrayList();

    public void initialize() {
        colId.setCellValueFactory(c -> new javafx.beans.property.SimpleLongProperty(
                c.getValue().getId() == null ? 0L : c.getValue().getId()).asObject());
        colName.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getName()));
        colMajor.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getMajor()));
        colGrade.setCellValueFactory(c -> new javafx.beans.property.SimpleDoubleProperty(
                c.getValue().getGrade() == null ? 0.0 : c.getValue().getGrade()).asObject());

        table.setItems(data);
        refresh();
    }

    @FXML
    public void onSave() {
        try {
            String name = nameField.getText().trim();
            String major = majorField.getText().trim();
            double grade = Double.parseDouble(gradeField.getText().trim());
            if (name.isEmpty() || major.isEmpty()) {
                throw new IllegalArgumentException("name and mojor are requer");
            }

            Student saved = service.create(new Student(name, major, grade));
            data.add(saved);
            nameField.clear();
            majorField.clear();
            gradeField.clear();
            new Alert(Alert.AlertType.INFORMATION, "Added Sucsesfull").showAndWait();
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "The grade should be from 10 to 100ً").showAndWait();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
        }
    }

    @FXML
    public void onRefresh() {
        refresh();
    }

    @FXML
    public void onDelete() {
        try {
            Student selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) {
                throw new IllegalArgumentException("Please select a student to delete.");
            }
            service.delete(selected.getId());
            data.remove(selected);
            new Alert(Alert.AlertType.INFORMATION, "Student deleted successfully!").showAndWait();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
        }
    }

    @FXML
    public void onUpdate() {
        try {
            Student selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) {
                throw new IllegalArgumentException("Please select a student to update.");
            }

            String name = nameField.getText().trim();
            String major = majorField.getText().trim();
            double grade = Double.parseDouble(gradeField.getText().trim());

            if (name.isEmpty() || major.isEmpty()) {
                throw new IllegalArgumentException("Name and Major cannot be empty.");
            }

            Student patch = new Student(name, major, grade);

            Student updated = service.update(selected.getId(), patch);

            refresh();
            new Alert(Alert.AlertType.INFORMATION, "Student updated successfully!").showAndWait();

            nameField.clear();
            majorField.clear();
            gradeField.clear();

        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "The grade should be a number between 10 and 100.").showAndWait();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
        }
    }

    private void refresh() {
        data.setAll(service.list());
    }
}
