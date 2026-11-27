package com.example.module06;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class StudentController {
    @FXML
    private TableView<Student> studentTable;

    @FXML
    private TableColumn<Student,String> studentIdCol;

    @FXML
    private TableColumn<Student, String> nameCol;

    @FXML
    public void initialize(){
        studentIdCol.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        ObservableList<Student> studentlist = FXCollections.observableArrayList(
            new Student(1, "john", "2510810001"),
            new Student(2, "johnny joestar", "2510810002"),
            new Student(3, "jotaro", "2510810003"),
            new Student(4, "josuke", "2510810004"),
            new Student(5, "gyro", "2510810005"),
            new Student(6, "DIO", "2510810006"),
            new Student(7, "Joseph", "2510810007"),
            new Student(8, "Ceaser", "2510810008"),
            new Student(9, "Jono", "2510810009"),
            new Student(10, "Johannatahn", "2510810010")

        );

        studentTable.setItems(studentlist);
    }

}
