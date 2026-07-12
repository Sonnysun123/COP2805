/**
 * Class: COP2805C Advanced Java Programming
 * Instructor: Brian Williamson
 * Description: A simple calculator with GUI
 * Due Date: June 27, 2026
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Hexuan Sun
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
package cop2805;

public class HW5{
    private static void constructUI() {
        JFrame.setDefaultLookAndFeelDecorated(true);
        JFrame frame = new JFrame("Homework 5");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(5, 2));
        //First Text Field
        frame.add(new JLabel("First number"));
        JTextField firstTextField = new JTextField();
        frame.add(firstTextField);
        //Second Text Field
        frame.add(new JLabel("Second number"));
        JTextField secondTextField = new JTextField();
        frame.add(secondTextField);
        //Combo Box
        frame.add(new JLabel(""));
        String[] options = {"Add", "Subtract", "Multiply", "Divide"};
        JComboBox<String> comboBox = new JComboBox<>(options);
        frame.add(comboBox);
        //Button
        frame.add(new JLabel(""));
        JButton button = new JButton("Calculate");
        frame.add(button);
        //Result Label
        JLabel result = new JLabel("Result: ");
        frame.add(result);
        //Listener
        MyButtonListener listener = new MyButtonListener(firstTextField, secondTextField, comboBox, result);
        button.addActionListener(listener);

        frame.setVisible(true);
    } // end of constructUI method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                constructUI();
            }
        });
    } //end of main method
} //end of HW5 class

class MyButtonListener implements ActionListener {
    private JTextField f1;
    private JTextField f2;
    private JComboBox<String> comboBox;
    private JLabel result;

    public MyButtonListener(JTextField f1, JTextField f2, JComboBox<String> comboBox, JLabel result) {
        this.f1 = f1;
        this.f2 = f2;
        this.comboBox = comboBox;
        this.result = result;
    } //end of MyButtonListener constructor
    @Override
    public void actionPerformed(ActionEvent e) {
        double num1 = Double.parseDouble(f1.getText());
        double num2 = Double.parseDouble(f2.getText());
        String operation = comboBox.getSelectedItem().toString();
        double calcResult = 0.0;
        switch (operation) {
            case "Add":
                calcResult = num1 + num2;
                break;
            case "Subtract":
                calcResult = num1 - num2;
                break;
            case "Multiply":
                calcResult = num1 * num2;
                break;
            case "Divide":
                calcResult = num1 / num2;
                break;
        }
        result.setText("Result: " + calcResult);
    } //end of actionPerformed Override method
} //end of MyButtonListener class
