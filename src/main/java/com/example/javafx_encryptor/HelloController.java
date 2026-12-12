package com.example.javafx_encryptor;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import java.util.function.Function;

public class HelloController {
    public static void showResult(TextFlow outputFlow, String inputStr) {
        outputFlow.getChildren().clear();
        outputFlow.getChildren().add(new Text(inputStr));
    }

    @FXML
    private Label welcomeText;
    @FXML
    private Label welcomeText1;
    @FXML
    private Label welcomeText11;
    @FXML
    private Label welcomeText111;
    @FXML
    private Label welcomeText1111;
    @FXML
    private Label welcomeText1112;
    @FXML
    private Label welcomeText1113;
    @FXML
    private Label welcomeText2;

    @FXML
    private TextField inputFirst;
    @FXML
    private TextField inputSecond;
    @FXML
    private TextField inputThird;
    @FXML
    private TextField inputFourth;
    @FXML
    private TextField inputFifth;
    @FXML
    private TextField inputSixth;

    @FXML
    private Label outputFirst;
    @FXML
    private Label outputSecond;
    @FXML
    private Label outputThird;
    @FXML
    private Label outputFourth;
    @FXML
    private Label outputFifth;
    @FXML
    private Label outputSixth;
    //
    //
    private final Encryption encryption = new Encryption();

    @FXML
    void onHelloButtonClick(ActionEvent event) {

        encryptAndDisplay(inputFirst, outputFirst,
                encryption::FirstMethod);

        encryptAndDisplay(inputSecond, outputSecond,
                encryption::SecondMethod);

        encryptAndDisplay(inputThird, outputThird,
                encryption::ThirdMethod);

        encryptAndDisplay(inputFourth, outputFourth,
                encryption::FourthMethod);

        encryptAndDisplay(inputFifth, outputFifth,
                encryption::FifthMethod);

        encryptAndDisplay(inputSixth, outputSixth,
                encryption::SixthMethod);
    }

    private void encryptAndDisplay(
            TextField input,
            Label output,
            Function<String, String> method) {

        try {
            String result = method.apply(input.getText());
            output.setText(result);
        } catch (IllegalArgumentException e) {
            output.setText(e.getMessage());
        }
    }

}