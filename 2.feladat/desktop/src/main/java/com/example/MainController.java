package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private Label Category;

    @FXML
    private TextField categoryField;

    @FXML
    private TableView<?> chefExpenses;

    @FXML
    private TableColumn<?, ?> colCategory;

    @FXML
    private TableColumn<?, ?> colChafe;

    @FXML
    private TableColumn<?, ?> colDate;

    @FXML
    private TableColumn<?, ?> colId;

    @FXML
    private TableColumn<?, ?> colNote;

    @FXML
    private TableColumn<?, ?> colPrice;

    @FXML
    private DatePicker dateField;

    @FXML
    private TextField nameField;

    @FXML
    private Label note;

    @FXML
    private TextField noteField;

    @FXML
    private Label price;

    @FXML
    private TextField priceField;

    @FXML
    void onClickButton(ActionEvent event) {

    }

    @FXML
    void onClickCalkButton(ActionEvent event) {

    }

}
