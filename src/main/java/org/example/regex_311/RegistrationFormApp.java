package org.example.regex_311;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.regex.Pattern;
/**
 * registration form with regex validation
 *
 * @param input user input
 * @param pattern regex pattern
 * @param label message label
 * @return true if valid, false otherwise
 */


public class RegistrationFormApp extends Application {

    // regex patterns
    private final Pattern namePattern = Pattern.compile("^[A-Za-z]{2,25}$");
    private final Pattern dobPattern = Pattern.compile("^(0[1-9]|1[0-2])/(0[1-9]|[12][0-9]|3[01])/\\d{4}$");
    private final Pattern emailPattern = Pattern.compile("^[A-Za-z0-9._%+-]+@farmingdale\\.edu$");
    private final Pattern zipPattern = Pattern.compile("^\\d{5}$");

    // track valid fields
    private boolean validFirst = false;
    private boolean validLast = false;
    private boolean validEmail = false;
    private boolean validDOB = false;
    private boolean validZip = false;

    @Override
    public void start(Stage primaryStage) {

        // input fields
        TextField firstName = new TextField();
        TextField lastName = new TextField();
        TextField email = new TextField();
        TextField dob = new TextField();
        TextField zip = new TextField();

        // validation labels
        Label firstMsg = new Label();
        Label lastMsg = new Label();
        Label emailMsg = new Label();
        Label dobMsg = new Label();
        Label zipMsg = new Label();

        // submit button
        Button addButton = new Button("Add");
        addButton.setDisable(true);

        // layout setup
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(10);
        grid.setHgap(10);

        // add ui elements
        grid.add(new Label("First Name:"), 0, 0);
        grid.add(firstName, 1, 0);
        grid.add(firstMsg, 2, 0);

        grid.add(new Label("Last Name:"), 0, 1);
        grid.add(lastName, 1, 1);
        grid.add(lastMsg, 2, 1);

        grid.add(new Label("Email:"), 0, 2);
        grid.add(email, 1, 2);
        grid.add(emailMsg, 2, 2);

        grid.add(new Label("Date of Birth (MM/DD/YYYY):"), 0, 3);
        grid.add(dob, 1, 3);
        grid.add(dobMsg, 2, 3);

        grid.add(new Label("Zip Code:"), 0, 4);
        grid.add(zip, 1, 4);
        grid.add(zipMsg, 2, 4);

        grid.add(addButton, 1, 5);

        // validate on focus lost
        firstName.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) {
                validFirst = validateField(firstName.getText(), namePattern, firstMsg, "invalid");
                updateButton(addButton);
            }
        });

        lastName.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) {
                validLast = validateField(lastName.getText(), namePattern, lastMsg, "invalid");
                updateButton(addButton);
            }
        });

        email.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) {
                validEmail = validateField(email.getText(), emailPattern, emailMsg, "use farmingdale email");
                updateButton(addButton);
            }
        });

        dob.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) {
                validDOB = validateField(dob.getText(), dobPattern, dobMsg, "mm/dd/yyyy");
                updateButton(addButton);
            }
        });

        zip.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) {
                validZip = validateField(zip.getText(), zipPattern, zipMsg, "5 digits");
                updateButton(addButton);
            }
        });

        // go to next screen
        addButton.setOnAction(e -> {
            primaryStage.setScene(createSuccessScene());
        });

        primaryStage.setScene(new Scene(grid, 600, 300));
        primaryStage.setTitle("Registration Form");
        primaryStage.show();
    }

    // check input with regex
    private boolean validateField(String input, Pattern pattern, Label label, String errorMsg) {
        if (pattern.matcher(input).matches()) {
            label.setText("✔");
            label.setStyle("-fx-text-fill: green;");
            return true;
        } else {
            label.setText(errorMsg);
            label.setStyle("-fx-text-fill: red;");
            return false;
        }
    }

    // enable button only if all valid
    private void updateButton(Button btn) {
        btn.setDisable(!(validFirst && validLast && validEmail && validDOB && validZip));
    }

    // success screen
    private Scene createSuccessScene() {
        Label msg = new Label("registration successful!");
        msg.setStyle("-fx-font-size: 20px; -fx-text-fill: green;");

        GridPane pane = new GridPane();
        pane.setPadding(new Insets(50));
        pane.add(msg, 0, 0);

        return new Scene(pane, 400, 200);
    }

    public static void main(String[] args) {
        launch(args);
    }
}