import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class MemberView {

    private VBox layout;
    private ObservableList<Person> people;

    public MemberView() {
        TextField firstNameField = new TextField();
        firstNameField.setPromptText("First Name e.g. Karl");

        TextField lastNameField = new TextField();
        lastNameField.setPromptText("Last Name e.g. Karlsson");

        TextField phoneNmrField = new TextField();
        phoneNmrField.setPromptText("Phone Number e.g. 070 1234567");

        TextField addressField = new TextField();
        addressField.setPromptText("Address e.g. Violet Road 15");

        firstNameField.setOnAction(e -> lastNameField.requestFocus());
        lastNameField.setOnAction(e -> phoneNmrField.requestFocus());
        phoneNmrField.setOnAction(e -> addressField.requestFocus());

        Label firstNameLabel = new Label("Enter your First Name");
        Label lastNameLabel = new Label("Enter your Last Name");
        Label phoneNmrLabel = new Label("Enter your Phone Number");
        Label addressLabel = new Label("Enter your Address");

        TableView<Person> table = new TableView<>();
        people = FXCollections.observableArrayList();

        TableColumn<Person, String> firstNameColumn = new TableColumn<>("First Name");
        firstNameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));

        TableColumn<Person, String> lastNameColumn = new TableColumn<>("Last Name");
        lastNameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));

        TableColumn<Person, String> phoneNmrColumn = new TableColumn<>("Phone Number");
        phoneNmrColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));

        TableColumn<Person, String> addressColumn = new TableColumn<>("Address");
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));

        table.getColumns().addAll(firstNameColumn, lastNameColumn, phoneNmrColumn, addressColumn);

        Button saveButton = new Button("Save Member");
        saveButton.setOnAction(e -> {
            String first = firstNameField.getText().trim();
            String last = lastNameField.getText().trim();
            String phone = phoneNmrField.getText().trim();
            String address = addressField.getText().trim();

            if (first.isEmpty() || last.isEmpty() || phone.isEmpty() || address.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING,
                        "Please fill in all fields before saving!");
                alert.showAndWait();
                return;
            }

            Person p = new Person(first, last, phone, address);
            people.add(p);
            table.setItems(people);

            firstNameField.clear();
            lastNameField.clear();
            phoneNmrField.clear();
            addressField.clear();
        });

        Button resetButton = new Button("Reset Members");
        resetButton.setOnAction(e -> {
            people.clear();
            firstNameField.clear();
            lastNameField.clear();
            phoneNmrField.clear();
            addressField.clear();
        });

        HBox buttonBox = new HBox(10, saveButton, resetButton);

        layout = new VBox(10,
                firstNameLabel, firstNameField, lastNameLabel, lastNameField,
                phoneNmrLabel, phoneNmrField, addressLabel, addressField,
                buttonBox, table);

    }

    public VBox getView() {
        return layout;
    }
}
