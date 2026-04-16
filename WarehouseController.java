package ru.demo.pm02_3;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import ru.demo.pm02_3.repository.WarehouseDao;
import ru.demo.pm02_3.model.Warehouse;

import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class WarehouseController implements Initializable {

    @FXML
    public TableColumn<Warehouse, String> numberpp;
    @FXML
    public TableColumn<Warehouse, String> student_number;
    @FXML
    public TableColumn<Warehouse, String> f;
    @FXML
    public TableColumn<Warehouse, String> i;
    @FXML
    public TableColumn<Warehouse, String> o;
    @FXML
    public TableColumn<Warehouse,Double> storage_size;
    @FXML
    public TableView tableView;
    @FXML
    private TextField textFielStorageS;
    @FXML
    private TextField textFielStoragePO;
    @FXML
    private ComboBox<String> ComboBoxSort;
    @FXML
    private TextField textFielNumberStudent;

    private WarehouseDao warehouseDao = new WarehouseDao();
    private ObservableList<Warehouse> warehouseData = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setCell();
        initSordComboBox();
        setupListeners();
        filterData();
    }

    private void setCell(){
        numberpp.setCellValueFactory(new PropertyValueFactory<>("id"));
        student_number.setCellValueFactory(new PropertyValueFactory<>("tabNumber"));
        f.setCellValueFactory(new PropertyValueFactory<>("familia"));
        i.setCellValueFactory(new PropertyValueFactory<>("ima"));
        o.setCellValueFactory(new PropertyValueFactory<>("otchestvo"));
        storage_size.setCellValueFactory(new PropertyValueFactory<>("storageSize"));
    }

    private void initSordComboBox(){
        ComboBoxSort.getItems().addAll("Без сортировки","А -> Я","Я -> А");
        ComboBoxSort.setValue("Без сортировки");
    }

    private void setupListeners(){
        textFielNumberStudent.textProperty().addListener((obs,old,val) -> filterData());
        textFielStorageS.textProperty().addListener((obs,old,val) -> filterData());
        textFielStoragePO.textProperty().addListener((obs,old,val) -> filterData());
        ComboBoxSort.valueProperty().addListener((obs,old,val) -> filterData());
    }

    private void filterData(){
        List<Warehouse> warehouses = warehouseDao.findAll();

        String searchText = textFielNumberStudent.getText();
        if (searchText != null && !searchText.isEmpty()) {
            warehouses = warehouses.stream()
                    .filter(warehouse -> warehouse.getTabNumber() != null &&
                            warehouse.getTabNumber().contains(searchText))
                    .collect(Collectors.toList());
        }

        String sizeFromText = textFielStorageS.getText();
        if (sizeFromText != null && !sizeFromText.isEmpty()) {
            try {
                double sizeFrom = Double.parseDouble(sizeFromText);
                warehouses = warehouses.stream()
                        .filter(warehouse -> warehouse.getStorageSize() >= sizeFrom)
                        .collect(Collectors.toList());
            } catch (NumberFormatException e) {
                System.err.println("Ошибка: размер должен быть числом");
            }
        }

        String sizeToText = textFielStoragePO.getText();
        if (sizeToText != null && !sizeToText.isEmpty()) {
            try {
                double sizeTo = Double.parseDouble(sizeToText);
                warehouses = warehouses.stream()
                        .filter(warehouse -> warehouse.getStorageSize() <= sizeTo)
                        .collect(Collectors.toList());
            } catch (NumberFormatException e) {
                System.err.println("Ошибка: размер должен быть числом");
            }
        }

        String sortValue = ComboBoxSort.getValue();
        if (sortValue != null) {
            if (sortValue.equals("А -> Я")) {
                warehouses.sort((w1, w2) -> w1.getFullFio().compareToIgnoreCase(w2.getFullFio()));
            } else if (sortValue.equals("Я -> А")) {
                warehouses.sort((w1, w2) -> w2.getFullFio().compareToIgnoreCase(w1.getFullFio()));
            }
        }

        tableView.getItems().clear();
        tableView.getItems().addAll(warehouses);
    }

    public void onUpdateClick(ActionEvent event) {
        Warehouse selectedWarehouse = (Warehouse) tableView.getSelectionModel().getSelectedItem();
        if (selectedWarehouse == null) {
            showAlert("Ошибка", "Выберите запись для изменения", Alert.AlertType.ERROR);
            return;
        }
        showEditDialog(selectedWarehouse);
        filterData();
    }

    public void onRemoveClick(ActionEvent event) {
        Warehouse selectedWarehouse = (Warehouse) tableView.getSelectionModel().getSelectedItem();
        if (selectedWarehouse == null) {
            showAlert("Ошибка", "Выберите запись для удаления", Alert.AlertType.ERROR);
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Подтверждение удаления");
        alert.setHeaderText("Удаление записи");
        alert.setContentText("Вы действительно хотите удалить сотрудника \"" +
                selectedWarehouse.getFullFio() + "\"?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            warehouseDao.delete(selectedWarehouse);
            filterData();
            showAlert("Успех", "Запись успешно удалена", Alert.AlertType.INFORMATION);
        }
    }

    public void onAddClick(ActionEvent event) {
        showAddDialog();
        filterData();
    }

    private void showAddDialog() {
        Dialog<Warehouse> dialog = new Dialog<>();
        dialog.setTitle("Добавление сотрудника");
        dialog.setHeaderText("Введите данные сотрудника");

        TextField tabNumberField = new TextField();
        tabNumberField.setPromptText("Табельный номер");
        TextField familiaField = new TextField();
        familiaField.setPromptText("Фамилия");
        TextField imaField = new TextField();
        imaField.setPromptText("Имя");
        TextField otchestvoField = new TextField();
        otchestvoField.setPromptText("Отчество");
        TextField storageSizeField = new TextField();
        storageSizeField.setPromptText("Размер склада");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new javafx.geometry.Insets(20));
        grid.add(new Label("Табельный номер:"), 0, 0);
        grid.add(tabNumberField, 1, 0);
        grid.add(new Label("Фамилия:"), 0, 1);
        grid.add(familiaField, 1, 1);
        grid.add(new Label("Имя:"), 0, 2);
        grid.add(imaField, 1, 2);
        grid.add(new Label("Отчество:"), 0, 3);
        grid.add(otchestvoField, 1, 3);
        grid.add(new Label("Размер склада:"), 0, 4);
        grid.add(storageSizeField, 1, 4);

        dialog.getDialogPane().setContent(grid);

        ButtonType saveButton = new ButtonType("Сохранить", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveButton, ButtonType.CANCEL);

        dialog.setResultConverter(button -> {
            if (button == saveButton) {
                try {
                    String tabNumber = tabNumberField.getText();
                    String familia = familiaField.getText();
                    String ima = imaField.getText();
                    String otchestvo = otchestvoField.getText();
                    double storageSize = Double.parseDouble(storageSizeField.getText());

                    return new Warehouse(tabNumber, familia, ima, otchestvo, storageSize);
                } catch (NumberFormatException e) {
                    showAlert("Ошибка", "Размер склада должен быть числом", Alert.AlertType.ERROR);
                    return null;
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(warehouse -> {
            warehouseDao.save(warehouse);
            showAlert("Успех", "Сотрудник успешно добавлен", Alert.AlertType.INFORMATION);
        });
    }

    private void showEditDialog(Warehouse warehouse) {
        Dialog<Warehouse> dialog = new Dialog<>();
        dialog.setTitle("Редактирование сотрудника");
        dialog.setHeaderText("Измените данные сотрудника");

        TextField tabNumberField = new TextField(warehouse.getTabNumber());
        tabNumberField.setPromptText("Табельный номер");
        TextField familiaField = new TextField(warehouse.getFamilia());
        familiaField.setPromptText("Фамилия");
        TextField imaField = new TextField(warehouse.getIma());
        imaField.setPromptText("Имя");
        TextField otchestvoField = new TextField(warehouse.getOtchestvo());
        otchestvoField.setPromptText("Отчество");
        TextField storageSizeField = new TextField(String.valueOf(warehouse.getStorageSize()));
        storageSizeField.setPromptText("Размер склада");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new javafx.geometry.Insets(20));
        grid.add(new Label("Табельный номер:"), 0, 0);
        grid.add(tabNumberField, 1, 0);
        grid.add(new Label("Фамилия:"), 0, 1);
        grid.add(familiaField, 1, 1);
        grid.add(new Label("Имя:"), 0, 2);
        grid.add(imaField, 1, 2);
        grid.add(new Label("Отчество:"), 0, 3);
        grid.add(otchestvoField, 1, 3);
        grid.add(new Label("Размер склада:"), 0, 4);
        grid.add(storageSizeField, 1, 4);

        dialog.getDialogPane().setContent(grid);

        ButtonType saveButton = new ButtonType("Сохранить", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveButton, ButtonType.CANCEL);

        dialog.setResultConverter(button -> {
            if (button == saveButton) {
                try {
                    warehouse.setTabNumber(tabNumberField.getText());
                    warehouse.setFamilia(familiaField.getText());
                    warehouse.setIma(imaField.getText());
                    warehouse.setOtchestvo(otchestvoField.getText());
                    warehouse.setStorageSize(Double.parseDouble(storageSizeField.getText()));

                    return warehouse;
                } catch (NumberFormatException e) {
                    showAlert("Ошибка", "Размер склада должен быть числом", Alert.AlertType.ERROR);
                    return null;
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(updatedWarehouse -> {
            warehouseDao.update(updatedWarehouse);
            showAlert("Успех", "Сотрудник успешно обновлен", Alert.AlertType.INFORMATION);
        });
    }

    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
