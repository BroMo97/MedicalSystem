package G12;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.text.ParseException;
import javax.swing.*;

/**
 * This class is for the login GUI.
 */
public class LoginPage implements ActionListener{
    
    JFrame frame = new JFrame();
    JButton loginButton = new JButton("Login");
    JButton resetButton = new JButton("Reset");
    JButton registrationButton = new JButton("Register");
    JTextField userIDField = new JTextField();
    JPasswordField userPasswordField = new JPasswordField();
    JLabel userIDLabel = new JLabel("UserID:");
    JLabel userPasswordLabel = new JLabel("Password:");
    JLabel messageLabel = new JLabel("Welcome to e-Health Consulting");
    
    LoginPage(){

        userIDLabel.setBounds(50, 100, 75, 25);
        userPasswordLabel.setBounds(50, 150, 75, 25);
       
        userIDField.setBounds(150, 100, 200, 25);
        userPasswordField.setBounds(150, 150, 200, 25);
        
        messageLabel.setBounds(25, 25, 420, 35);
        messageLabel.setFont(new Font(null, Font.ITALIC, 25));
        
        loginButton.setBounds(125, 200, 100, 25);
        loginButton.setFocusable(false);
        loginButton.addActionListener(this);
        
        resetButton.setBounds(225, 200, 100, 25);
        resetButton.setFocusable(false);
        resetButton.addActionListener(this);

        registrationButton.setBounds(172, 235, 100, 25);
        registrationButton.setFocusable(false);
        registrationButton.addActionListener(this);
        
        frame.add(userIDLabel);
        frame.add(userPasswordLabel);
        frame.add(messageLabel);
        frame.add(userIDField);
        frame.add(userPasswordField);
        frame.add(loginButton);
        frame.add(resetButton);
        frame.add(registrationButton);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 350);
        frame.setLayout(null);
        frame.setResizable(false);
        frame.setVisible(true);
        
    }

    
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == resetButton){
            userIDField.setText("");
            userPasswordField.setText("");
        }
        
        if(e.getSource() == registrationButton){
            frame.dispose();
            new RegisterPage();
        }
        
        if(e.getSource() == loginButton){
            String userID = userIDField.getText();
            String password = String.valueOf(userPasswordField.getPassword());
            boolean userInDB = false;
            boolean admin = false;

            DBconnection con = new DBconnection();
            try {
               userInDB = con.loginCheck(userID, password);
               admin = con.adminCheck(userID);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            if(userInDB){
                frame.dispose();
                if (admin){
                    new AdminWindow();
                } else {
                    try {
                        new UserWindow((NormalUser) con.loadUser(userID));
                    } catch (SQLException | ParseException ex) {
                        ex.printStackTrace();
                    }
                }
            }
        }
        }
    }
    

