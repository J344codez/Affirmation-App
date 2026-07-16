import javax.swing.*;

import java.awt.event.*;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Random;


public class affVisual extends JFrame{

    private String selectedItem;

    private JComboBox<String> dropdown;

    private JPanel panel;

    private JPanel panel2;

    private JLabel messageLabel;

    private JTextField nameTextField;

    private JButton viewButton;



    public affVisual() {

        //creating the frame

        JFrame window = new JFrame("Affirmation Central");

        window.setSize(450, 350);

        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //create panel

        JPanel panel = new JPanel();

        //buildPanel
        // Create label to display instructions
        messageLabel = new JLabel("Enter your name love");

        //Create a text field 10 characters wide
        nameTextField = new JTextField(10);

        //Create a button with the caption "View Affirmation";
        viewButton = new JButton("View Affirmation");

        //add action listener to the button
        viewButton.addActionListener(new ViewButtonListener());

        //add the label, text field, and button to the panel
        panel.add(messageLabel);
        panel.add(nameTextField);
        panel.add(viewButton);

        //create array for different issues

        String[] options = {"", "Self-Confidence", "Growth", "Gratitude", "Peace"};

        //create dropdown

        dropdown = new JComboBox<>(options);

        //add action listener

        dropdown.addActionListener(new DropListener());

        //add dropdown to panel

        panel.add(dropdown);

        //add panel to frame
        window.add(panel);

        //make frame visible
        window.setVisible(true);
    }
    private class DropListener implements ActionListener{
        public void actionPerformed(ActionEvent e){
            selectedItem = (String) dropdown.getSelectedItem();

            System.out.println(selectedItem);
        }
    }

    private class ViewButtonListener implements ActionListener{

        public void actionPerformed(ActionEvent e){
            String input = nameTextField.getText().trim();// trim() method removes spaces
            //holds users input

            if(input.isEmpty()){
                JOptionPane.showMessageDialog(null, "Please enter your name.");
            }else{
                System.out.println("Hello " + ". I am glad to help!");
            }


            //polymorphism
            Topic topic = null;
            //Display the result
            switch(selectedItem){
                case "Self-Confidence":
                    topic = new sConfidence();
                    break;
                case "Growth":
                    topic = new Growth();
                    break;
                case "Gratitude":
                    topic = new Gratitude();
                    break;
                case "Peace":
                    topic = new Peace();
                    break;
                case "":
                    JOptionPane.showMessageDialog(null, "Invalid, Please Choose a Topic");
                    return;
            }

            //give affirmation
            String affirmation = topic.affirm();
            JOptionPane.showMessageDialog(null, input + " repeat after me: " + affirmation);
        }
    }

}
