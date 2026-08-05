package G12;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HealthProblemRegister implements ActionListener {
    private JPanel panel1;
    private JCheckBox diabetesCheckBox;
    private JCheckBox asthmaCheckBox;
    private JCheckBox thrombosisCheckBox;
    private JCheckBox COPDCheckBox;
    private JTextField otherTextField;
    private JTextField medicamentTextField;
    private JTextField allergiesTextField;
    private JButton createAccountButton;
    private final JFrame frame;
    private final NormalUser user;


    HealthProblemRegister(NormalUser _user){
        frame = new JFrame();
        frame.setSize(450, 250);
        frame.add(panel1);

        user = _user;
        createAccountButton.addActionListener(this);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == createAccountButton){
            HealthProblem healthProblem = new HealthProblem();

            healthProblem.setUser_id(user.getId());
            healthProblem.setDiabetes(diabetesCheckBox.isSelected());
            healthProblem.setAsthma(asthmaCheckBox.isSelected());
            healthProblem.setCopd(COPDCheckBox.isSelected());
            healthProblem.setThrombosis(thrombosisCheckBox.isSelected());
            healthProblem.setOther(otherTextField.getText());
            healthProblem.setMedicament(medicamentTextField.getText());
            healthProblem.setAllergies(allergiesTextField.getText());

            if (healthProblem.insertHealthProblem()){
                new SendMailPrepare(user.getEmail(), user.getFirstname(), user.getLastname(), null, null, null, 0);
                JOptionPane.showMessageDialog(frame,"New User was created!");
                frame.dispose();
                new LoginPage();
            }else{
                JOptionPane.showMessageDialog(frame,"Could not submit!");
            }

        }
    }
}
