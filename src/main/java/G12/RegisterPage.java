package G12;

import com.github.lgooddatepicker.components.DatePicker;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * This class is for the Register GUI.
 */
public class RegisterPage implements ActionListener{
    
     JFrame frame = new JFrame();

     JLabel messageLabel = new JLabel("REGISTRATION:");
     JLabel userIDLabel = new JLabel("UserID:");
     JLabel userPasswordLabel = new JLabel("Password:");
     JLabel genderLabel = new JLabel("Gender:");
     JLabel firstnameLabel = new JLabel("Firstname:");
     JLabel lastnameLabel = new JLabel("Lastname:");
     JLabel addressLabel = new JLabel("Address:");
     JLabel birthdateLabel = new JLabel("Date of birth:");
     JLabel zipLabel = new JLabel("Zip:");
     JLabel cityLabel = new JLabel("city:");
     JLabel emailLabel = new JLabel("E-Mail:");
     JLabel numberLabel = new JLabel("Mobile Phone* :");
     JLabel insurancenameLabel = new JLabel("Insurance name:");
     JLabel insurancetypeLabel = new JLabel("Insurance type:");                  //private or public

     JTextField userIDField = new JTextField();
     JTextField userPasswordField = new JTextField();
     JTextField firstnameField = new JTextField();
     JTextField lastnameField = new JTextField();
     JTextField addressField = new JTextField();
     JTextField zipField = new JTextField();
     JTextField cityField = new JTextField();
     JTextField emailField = new JTextField();
     JTextField numberField = new JTextField();
     JTextField insurancenameField = new JTextField();

     JButton resetButton = new JButton("Reset");
     JButton submitButton = new JButton("Next");
     JButton backToLoginButton = new JButton("Back to Login");

     String[] gender = {"Female", "Male", "Other"};
     JComboBox<String > genderComboBox = new JComboBox<>(gender);

     DatePicker birthdate = new DatePicker();

     String[] insuranceOptions = {"Public", "Private"};
     JComboBox<String> getInsuranceType = new JComboBox<>(insuranceOptions);

    public static final Pattern VALID_EMAIL_ADDRESS_REGEX = Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$", Pattern.CASE_INSENSITIVE);
    
    // Enter Reset and Submit Buttons
    RegisterPage(){
        messageLabel.setBounds(50, 25, 400, 35);
        messageLabel.setFont(new Font(null, Font.ITALIC, 25));
        userIDLabel.setBounds(50, 100, 75, 25);
        userIDField.setBounds(180, 100, 200, 25);
        userPasswordLabel.setBounds(410, 100, 75, 25);
        userPasswordField.setBounds(530, 100, 200, 25);
        genderLabel.setBounds(50,150, 50, 25);
        genderComboBox.setBounds(100, 150, 95, 25);
        firstnameLabel.setBounds(220, 150, 75, 25);
        firstnameField.setBounds(300, 150, 150, 25);
        lastnameLabel.setBounds(500, 150, 75, 25);
        lastnameField.setBounds(580, 150, 150, 25);
        birthdateLabel.setBounds(410, 200, 95, 25);
        birthdate.setBounds(530, 200, 220, 25);
        emailLabel.setBounds(50, 200, 75, 25);
        emailField.setBounds(180, 200, 200, 25);
        addressLabel.setBounds(50, 250, 75, 25);
        addressField.setBounds(180, 250, 200, 25);
        zipLabel.setBounds(410, 250, 125, 25);
        zipField.setBounds(530, 250, 200, 25);
        cityLabel.setBounds(50, 300, 125, 25);
        cityField.setBounds(180, 300, 200, 25);
        numberLabel.setBounds(410, 300, 125, 25);
        numberField.setBounds(530,300, 200, 25);
        insurancenameLabel.setBounds(50, 350, 125, 25);
        insurancenameField.setBounds(180, 350, 200, 25);
        insurancetypeLabel.setBounds(410, 350, 125, 25);
        getInsuranceType.setBounds(530, 350, 140, 20);
        
        resetButton.setBounds(300, 450, 100, 25);
        resetButton.setFocusable(false);
        resetButton.addActionListener(this);
        
        submitButton.setBounds(400, 450, 100, 25);
        submitButton.setFocusable(false);
        submitButton.addActionListener(this);
        
        backToLoginButton.setBounds(335, 485, 130, 25);
        backToLoginButton.setFocusable(false);
        backToLoginButton.addActionListener(this);

        frame.add(messageLabel);
        frame.add(userIDLabel);
        frame.add(userIDField);
        frame.add(userPasswordLabel);
        frame.add(userPasswordField);
        frame.add(genderLabel);
        frame.add(genderComboBox);
        frame.add(firstnameLabel);
        frame.add(firstnameField);
        frame.add(lastnameLabel);
        frame.add(lastnameField);
        frame.add(birthdateLabel);
        frame.add(birthdate);
        frame.add(addressLabel);
        frame.add(addressField);
        frame.add(zipLabel);
        frame.add(zipField);
        frame.add(cityLabel);
        frame.add(cityField);
        frame.add(numberLabel);
        frame.add(numberField);
        frame.add(emailLabel);
        frame.add(emailField);
        frame.add(numberLabel);
        frame.add(numberField);
        frame.add(insurancenameLabel);
        frame.add(insurancenameField);
        frame.add(insurancetypeLabel);
        frame.add(getInsuranceType);
        
        frame.add(resetButton);
        frame.add(submitButton);
        frame.add(backToLoginButton);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(860, 620);
        frame.setLayout(null);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == resetButton){
            userIDField.setText("");
            userPasswordField.setText("");
            firstnameField.setText("");
            lastnameField.setText("");
            emailField.setText("");
            numberField.setText("");
            addressField.setText("");
            zipField.setText("");
            cityField.setText("");
            insurancenameField.setText("");
        }
        
        if(e.getSource() == backToLoginButton){
            frame.dispose();
            new LoginPage();
        }
        
        if(e.getSource() == submitButton) {
            boolean insertSuccess;
            DBconnection con = new DBconnection();

            // Save Values in Database!
            NormalUser user = new NormalUser();
            user.setUsername(userIDField.getText());
            if(checkPasswordComplexity(userPasswordField.getText())){
                user.setPassword(userPasswordField.getText());
            } else JOptionPane.showMessageDialog(frame,"Password not valid!");
            user.setGender((String) genderComboBox.getSelectedItem());
            user.setFirstname(firstnameField.getText());
            user.setLastname(lastnameField.getText());

            if (emailValidation(emailField.getText())){
                user.setEmail(emailField.getText());
            } else JOptionPane.showMessageDialog(frame,"Email not valid!");

            user.setBirthday(birthdate.getText());
            user.setZip(zipField.getText());
            if (StandardCharsets.US_ASCII.newEncoder().canEncode(cityField.getText())){
            user.setCity(cityField.getText());}
            else JOptionPane.showMessageDialog(frame,"Use only english alphabet");
            if (StandardCharsets.US_ASCII.newEncoder().canEncode(addressField.getText())){
                user.setStreet(addressField.getText());}
            else JOptionPane.showMessageDialog(frame,"Use only english alphabet");
            user.setNumber(numberField.getText());
            user.setInsurance_name(insurancenameField.getText());
            user.setInsurance_type((String)getInsuranceType.getSelectedItem());

            insertSuccess = user.register();

            if (insertSuccess){
                frame.dispose();
                try {
                    new HealthProblemRegister((NormalUser) con.loadUser(userIDField.getText()));
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }else{
                JOptionPane.showMessageDialog(frame,"Error!");
            }
        }
    }

    public boolean emailValidation(String email){

        Matcher matcher = VALID_EMAIL_ADDRESS_REGEX.matcher(email);
        return matcher.find();
    }


    public boolean checkPasswordComplexity(String pwd){
        int pwdLength = pwd.length();
        int lowercaseCounter = 0;
        int uppercaseCounter = 0;
        int numberCounter = 0;
        int specialCounter = 0;


        if(pwdLength > 7){
            for(int i=0; i < pwdLength; i++){
                if(pwd.charAt(i) > 96 && pwd.charAt(i) < 123){
                    lowercaseCounter = 1;
                }
                if(pwd.charAt(i) > 64 && pwd.charAt(i) < 123){
                    uppercaseCounter = 1;
                }
                if(pwd.charAt(i) > 47 && pwd.charAt(i) < 58){
                    numberCounter = 1;
                }

                if(pwd.charAt(i) > 32 && pwd.charAt(i) < 48 || pwd.charAt(i) > 57 && pwd.charAt(i) < 65 || pwd.charAt(i) > 90 && pwd.charAt(i) < 97){

                    specialCounter = 1;
                }
            }
        }

        return lowercaseCounter + uppercaseCounter + numberCounter + specialCounter == 4;
    }
    
}
