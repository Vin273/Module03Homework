package edu.farmingdale.module03homework;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class LoanCalculatorController {

    @FXML
    private TextField annualInterestRateTextField;

    @FXML
    private TextField numberOfYearsTextField;

    @FXML
    private TextField loanAmountTextField;

    @FXML
    private TextField monthlyPaymentTextField;

    @FXML
    private TextField totalPaymentTextField;

    @FXML
    private Button calculatorButton;

    //method to calculate monthly loan payment and total loan payment
    public void calculateLoan(ActionEvent actionEvent) {

        try {
            double annualInterestRate = Double.parseDouble(annualInterestRateTextField.getText());
            int numberOfYears = Integer.parseInt(numberOfYearsTextField.getText());
            double loanAmount = Double.parseDouble(loanAmountTextField.getText());

            //checks if inputted values are greater than zero
            if (annualInterestRate <= 0 || numberOfYears <= 0 || loanAmount < 0) {
                throw new Exception(
                        "Values must be larger than zero"
                );
            }

            double monthlyInterestRate = annualInterestRate / 100 / 12;
            int months = numberOfYears * 12;

            //calculates the monthly payment and total payment through the loan calculator formula
            double monthlyPayment = (loanAmount * monthlyInterestRate * Math.pow(1 + monthlyInterestRate, months)) / (Math.pow(1 + monthlyInterestRate, months) - 1);
            double totalPayment = monthlyPayment * months;

            //formats the monthly and total payment text fields
            monthlyPaymentTextField.setText(String.format("$%.2f", monthlyPayment));
            totalPaymentTextField.setText(String.format("$%.2f", totalPayment));

        } catch (NumberFormatException e) {     //catches exception if inputted value is not a numeric value
            errorMessage("Please enter a valid number");
            clearFields();
        } catch (Exception e) {     //catches exception if values are less than or equal to zero
            errorMessage("Values must be larger than zero");
            clearFields();
        }
    }
    //throws error message if an exception occurs
    private void errorMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Invalid Input");
        alert.setContentText(message);
        alert.showAndWait();
    }
    //clears all text fields
    private void clearFields() {
        annualInterestRateTextField.clear();
        numberOfYearsTextField.clear();
        loanAmountTextField.clear();
        monthlyPaymentTextField.clear();
        totalPaymentTextField.clear();
    }
}
