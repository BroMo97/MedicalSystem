package G12;

import com.github.lgooddatepicker.components.DatePicker;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import static G12.TimeMap.timeSlots;

public class AdminWindow implements ActionListener {
    private final DBconnection connection = new DBconnection();
    private final JFrame aFrame = new JFrame();
    private JPanel mainPanel;
    private JPanel rightSide;
    private JButton doctorButton;
    private JButton logOutButton;
    private JButton userButton;
    private JPanel doctorPanel;
    private JPanel userPanel;
    private JButton doctorDeleteButton;
    private JButton doctorAddButton;
    private JScrollPane doctorScrollPanel;
    private JButton userDeleteButton;
    private JScrollPane userScrollPanel;
    private JButton doctorEditButton;
    private JPanel addDoctorPanel;
    private JButton addDoctorAddButton;
    private JButton addDoctorCancelButton;
    private JComboBox<String> addDoctorTypeComboBox;
    private JTextField addDoctorNameTextField;
    private JTextField addDoctorAddressTextField;
    private JTextField addDoctorCityTextField;
    private JTextField addDoctorZipTextField;
    private JButton editProfileButton;
    private JPanel editProfilePanel;
    private JTextField cityTextField;
    private JTextField firstnameTextField;
    private JTextField streetTextField;
    private JComboBox<String> insuranceTypeComboBox;
    private JTextField lastnameTextField;
    private JTextField zipTextField;
    private JTextField insuranceNameTextField;
    private JTextField numberTextField;
    private JTextField emailTextField;
    private JCheckBox asthmaCheckBox;
    private JCheckBox diabetesCheckBox;
    private JTextField otherTextField;
    private JCheckBox copdCheckBox;
    private JCheckBox thrombosisCheckBox;
    private JButton cancelButton;
    private JButton saveButton;
    private JTextField medicamentsTextField;
    private JTextField allergiesTextField;
    private DatePicker editDatePicker;
    private JComboBox<String> comboBox11;
    private JComboBox<String> comboBox12;
    private JComboBox<String> comboBox13;
    private JComboBox<String> comboBox14;
    private JComboBox<String> comboBox21;
    private JComboBox<String> comboBox22;
    private JComboBox<String> comboBox23;
    private JComboBox<String> comboBox24;
    private JComboBox<String> comboBox31;
    private JComboBox<String> comboBox32;
    private JComboBox<String> comboBox33;
    private JComboBox<String> comboBox34;
    private JComboBox<String> comboBox41;
    private JComboBox<String> comboBox42;
    private JComboBox<String> comboBox43;
    private JComboBox<String> comboBox44;
    private JComboBox<String> comboBox51;
    private JComboBox<String> comboBox52;
    private JComboBox<String> comboBox53;
    private JComboBox<String> comboBox54;
    private JButton saveEdits;
   private final JComboBox[][] jComboBoxes = {
            {comboBox11,comboBox12,comboBox13,comboBox14},
            {comboBox21,comboBox22,comboBox23,comboBox24},
            {comboBox31,comboBox32,comboBox33,comboBox34},
            {comboBox41,comboBox42,comboBox43,comboBox44},
            {comboBox51,comboBox52,comboBox53,comboBox54}};
    private JList<Doctor> allDoctorsList;
    private JList<NormalUser> allUsersList;
    private final Admin admin = new Admin();

    AdminWindow(){
        aFrame.setSize(950, 700);
        aFrame.setResizable(true);
        aFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        aFrame.add(mainPanel);
        aFrame.setVisible(true);

        try {
            allDoctorsList = new JList<>(connection.loadAllDoctors());
            allUsersList = new JList<>(connection.loadAllUsers());
        } catch (SQLException e){
            e.printStackTrace();
        }
        doctorScrollPanel.setViewportView(allDoctorsList);

        String[] healthProblems = {"All","Radiologists", "Anesthesiologists", "Pediatricians", "Cardiologists", "Allergists",
                "Dermatologists", "Gynecologists", "Urologists"};
        for (String i: healthProblems) {
            addDoctorTypeComboBox.addItem(i);
            addDoctorTypeComboBox.addItem(i);
        }


        for (int i=0; i<5; i++) {
            for (int j=0; j<4; j++) {
        for (String slot: timeSlots) {
            jComboBoxes[i][j].addItem(slot);
        }
            }
        }


        doctorButton.addActionListener(this);
        userButton.addActionListener(this);
        doctorAddButton.addActionListener(this);
        doctorEditButton.addActionListener(this);
        doctorDeleteButton.addActionListener(this);
        addDoctorCancelButton.addActionListener(this);
        logOutButton.addActionListener(this);
        addDoctorAddButton.addActionListener(this);
        userDeleteButton.addActionListener(this);
        saveEdits.addActionListener(this);

        //edit-profile-page:
        String[] insuranceTypes = {"Private", "Public"};
        editProfileButton.addActionListener(this);
        cancelButton.addActionListener(this);
        saveButton.addActionListener(this);
        firstnameTextField.setVisible(false);
        lastnameTextField.setVisible(false);
        emailTextField.setVisible(false);
        editDatePicker.setVisible(false);
        streetTextField.setVisible(false);
        zipTextField.setVisible(false);
        cityTextField.setVisible(false);
        insuranceNameTextField.setVisible(false);
        for (String i: insuranceTypes) { insuranceTypeComboBox.addItem(i); }
        insuranceTypeComboBox.setVisible(false);
        numberTextField.setVisible(false);
        otherTextField.setVisible(false);
        medicamentsTextField.setVisible(false);
        allergiesTextField.setVisible(false);

        diabetesCheckBox.setEnabled(false);
        asthmaCheckBox.setEnabled(false);
        copdCheckBox.setEnabled(false);
        thrombosisCheckBox.setEnabled(false);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == doctorButton) {
            rightSide.removeAll();
            rightSide.add(doctorPanel);
            rightSide.repaint();
            rightSide.revalidate();
            try{
                allDoctorsList = new JList<>(connection.loadAllDoctors());
            }
            catch(SQLException ex){
                System.out.println("connection failed");
            }
                doctorScrollPanel.setViewportView(allDoctorsList);
        }

        if(e.getSource() == userButton) {
            rightSide.removeAll();
            rightSide.add(userPanel);
            rightSide.repaint();
            rightSide.revalidate();
            try{
                allUsersList = new JList<>(connection.loadAllUsers());
            }
            catch(SQLException ex){
                System.out.println("connection failed");
            }
            userScrollPanel.setViewportView(allUsersList);
        }

        if(e.getSource() == cancelButton){
            rightSide.removeAll();
            rightSide.add(userPanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if(e.getSource() == editProfileButton){

            NormalUser selectedUser = allUsersList.getSelectedValue();
            try {
                selectedUser.setHealthProblem();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            firstnameTextField.setVisible(true);
            lastnameTextField.setVisible(true);
            emailTextField.setVisible(true);
            editDatePicker.setVisible(true);
            streetTextField.setVisible(true);
            zipTextField.setVisible(true);
            cityTextField.setVisible(true);
            insuranceNameTextField.setVisible(true);
            String[] insuranceTypes = {"Private", "Public"};
            for (String i: insuranceTypes) { insuranceTypeComboBox.addItem(i); }
            insuranceTypeComboBox.setVisible(true);
            numberTextField.setVisible(true);
            otherTextField.setVisible(true);
            medicamentsTextField.setVisible(true);
            allergiesTextField.setVisible(true);
            diabetesCheckBox.setEnabled(true);
            asthmaCheckBox.setEnabled(true);
            copdCheckBox.setEnabled(true);
            thrombosisCheckBox.setEnabled(true);

            firstnameTextField.setText(selectedUser.getFirstname());
            lastnameTextField.setText(selectedUser.getLastname());
            emailTextField.setText(selectedUser.getEmail());
            editDatePicker.setText(selectedUser.getBirthday());
            streetTextField.setText(selectedUser.getStreet());
            zipTextField.setText(selectedUser.getZip());
            cityTextField.setText(selectedUser.getCity());
            insuranceNameTextField.setText(selectedUser.getInsurance_name());
            insuranceTypeComboBox.setSelectedItem(selectedUser.getInsurance_type());
            numberTextField.setText(selectedUser.getNumber());
            otherTextField.setText(selectedUser.getHealthProblem().getOther());
            medicamentsTextField.setText(selectedUser.getHealthProblem().getMedicament());
            allergiesTextField.setText(selectedUser.getHealthProblem().getAllergies());
            diabetesCheckBox.setSelected(selectedUser.getHealthProblem().isDiabetes());
            asthmaCheckBox.setSelected(selectedUser.getHealthProblem().isAsthma());
            copdCheckBox.setSelected(selectedUser.getHealthProblem().isCopd());
            thrombosisCheckBox.setSelected(selectedUser.getHealthProblem().isThrombosis());

            rightSide.removeAll();
            rightSide.add(editProfilePanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if(e.getSource() == saveButton){
            NormalUser selectedUser = allUsersList.getSelectedValue();

            selectedUser.setFirstname(firstnameTextField.getText());
            selectedUser.setLastname(lastnameTextField.getText());
            selectedUser.setEmail(emailTextField.getText());
            selectedUser.setBirthday(editDatePicker.getText());
            selectedUser.setStreet(streetTextField.getText());
            selectedUser.setZip(zipTextField.getText());
            selectedUser.setCity(cityTextField.getText());
            selectedUser.setInsurance_name(insuranceNameTextField.getText());
            selectedUser.setInsurance_type((String)insuranceTypeComboBox.getSelectedItem());
            selectedUser.setNumber(numberTextField.getText());
            selectedUser.getHealthProblem().setOther(otherTextField.getText());
            selectedUser.getHealthProblem().setMedicament(medicamentsTextField.getText());
            selectedUser.getHealthProblem().setAllergies(allergiesTextField.getText());
            selectedUser.getHealthProblem().setDiabetes(diabetesCheckBox.isSelected());
            selectedUser.getHealthProblem().setAsthma(asthmaCheckBox.isSelected());
            selectedUser.getHealthProblem().setCopd(copdCheckBox.isSelected());
            selectedUser.getHealthProblem().setThrombosis(thrombosisCheckBox.isSelected());

            boolean editSuccess = admin.editUser(selectedUser);

            if(editSuccess){
                JOptionPane.showMessageDialog(aFrame,"User was edited!");
            }
            else{
                JOptionPane.showMessageDialog(aFrame,"Could not edit!");
            }

            rightSide.removeAll();
            rightSide.add(userPanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if(e.getSource() == doctorAddButton) {
            saveEdits.setVisible(false);
            addDoctorAddButton.setVisible(true);
            
            rightSide.removeAll();
            rightSide.add(addDoctorPanel);
            rightSide.repaint();
            rightSide.revalidate();

            addDoctorTypeComboBox.setSelectedItem("");
            addDoctorNameTextField.setText("");
            addDoctorAddressTextField.setText("");
            addDoctorCityTextField.setText("");
            addDoctorZipTextField.setText("");
        }

        if(e.getSource() == userDeleteButton){
            NormalUser selectedUser = allUsersList.getSelectedValue();

            int input = JOptionPane.showConfirmDialog(null, "Are you sure?","",JOptionPane.YES_NO_OPTION);

            if(input == 0){
                boolean deleteSuccess = admin.deleteUser(selectedUser);

                if(deleteSuccess){
                    JOptionPane.showMessageDialog(aFrame,"user was deleted!");
                }
                else{
                    JOptionPane.showMessageDialog(aFrame,"Could not delete!");
                }
            }
            rightSide.removeAll();
            rightSide.add(userPanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if(e.getSource() == addDoctorAddButton){
            boolean insertSuccess;

            String opTimes = null;
            for (int i=0;i<5;i++) {

             char keyFrom = TimeMap.timeSlotsTimeMap.get(jComboBoxes[i][0].getSelectedItem()).toCharArray()[0];
             char keyBrakeFrom = TimeMap.timeSlotsTimeMap.get(jComboBoxes[i][2].getSelectedItem()).toCharArray()[0];
             char keyBrakeTill = TimeMap.timeSlotsTimeMap.get(jComboBoxes[i][3].getSelectedItem()).toCharArray()[0];
             char keyTill = TimeMap.timeSlotsTimeMap.get(jComboBoxes[i][1].getSelectedItem()).toCharArray()[0];

             opTimes = opTimes + String.valueOf(i+1);

             for (char c=keyFrom; c<keyBrakeFrom; c++)
                {
                    opTimes=opTimes+c;
                }
                for (char c=keyBrakeTill; c<keyTill; c++)
                {
                    opTimes=opTimes+c;
                }

            }
            // Save Values in Database!
            Doctor doctor = new Doctor();
            doctor.setName(addDoctorNameTextField.getText());
            doctor.setCity(addDoctorCityTextField.getText());
            doctor.setDoctor_type((String) addDoctorTypeComboBox.getSelectedItem());
            doctor.setZip(addDoctorZipTextField.getText());
            doctor.setAddress(addDoctorAddressTextField.getText());
            doctor.setOpening_times(opTimes);

            insertSuccess = admin.addDoctor(doctor);

            if (insertSuccess){
                JOptionPane.showMessageDialog(aFrame,"Doctor was created!");

            }else{
                JOptionPane.showMessageDialog(aFrame,"Could not submit!");
            }

            rightSide.removeAll();
            rightSide.add(doctorPanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if(e.getSource() == doctorEditButton) {
            Doctor selectedDoctor = allDoctorsList.getSelectedValue();

            saveEdits.setVisible(true);
            addDoctorAddButton.setVisible(false);

            rightSide.removeAll();
            rightSide.add(addDoctorPanel);
            rightSide.repaint();
            rightSide.revalidate();

            addDoctorTypeComboBox.setSelectedItem(selectedDoctor.getDoctor_type());
            addDoctorNameTextField.setText(selectedDoctor.getName());
            addDoctorAddressTextField.setText(selectedDoctor.getAddress());
            addDoctorCityTextField.setText(selectedDoctor.getCity());
            addDoctorZipTextField.setText(selectedDoctor.getZip());

        }

        if (e.getSource() == saveEdits){
            boolean insertSuccess;

            String opTimes = null;
            for (int i=0;i<5;i++) {

                opTimes = opTimes + String.valueOf(i+1);

                char keyFrom = TimeMap.timeSlotsTimeMap.get(jComboBoxes[i][0].getSelectedItem()).toCharArray()[0];
                char keyBrakeFrom = TimeMap.timeSlotsTimeMap.get(jComboBoxes[i][2].getSelectedItem()).toCharArray()[0];
                char keyBrakeTill = TimeMap.timeSlotsTimeMap.get(jComboBoxes[i][3].getSelectedItem()).toCharArray()[0];
                char keyTill = TimeMap.timeSlotsTimeMap.get(jComboBoxes[i][1].getSelectedItem()).toCharArray()[0];
                for (char c=keyFrom; c<keyBrakeFrom; c++)
                {
                    opTimes=opTimes+c;
                }
                for (char c=keyBrakeTill; c<keyTill; c++)
                {
                    opTimes=opTimes+c;
                }

            }
            // Save Values in Database!

            Doctor selectedDoctor = allDoctorsList.getSelectedValue();
            selectedDoctor.setName(addDoctorNameTextField.getText());
            selectedDoctor.setCity(addDoctorCityTextField.getText());
            selectedDoctor.setDoctor_type((String) addDoctorTypeComboBox.getSelectedItem());
            selectedDoctor.setZip(addDoctorZipTextField.getText());
            selectedDoctor.setAddress(addDoctorAddressTextField.getText());
            selectedDoctor.setOpening_times(opTimes);

            insertSuccess = admin.editDoctor(selectedDoctor);

            if (insertSuccess){
                JOptionPane.showMessageDialog(aFrame,"Doctor was edited!");

            }else{
                JOptionPane.showMessageDialog(aFrame,"Could not edit!");
            }

            rightSide.removeAll();
            rightSide.add(doctorPanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if(e.getSource() == doctorDeleteButton){
            Doctor selectedDoc = allDoctorsList.getSelectedValue();

            int input = JOptionPane.showConfirmDialog(null, "Are you sure?","",JOptionPane.YES_NO_OPTION);

            if(input == 0){
                boolean deleteSuccess = admin.deleteDoctor(selectedDoc);

                if(deleteSuccess){
                    JOptionPane.showMessageDialog(aFrame,"Doctor was deleted!");
                }
                else{
                    JOptionPane.showMessageDialog(aFrame,"Could not delete!");
                }
            }
            rightSide.removeAll();
            rightSide.add(doctorPanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if(e.getSource() == addDoctorCancelButton){
            rightSide.removeAll();
            rightSide.add(doctorPanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if (e.getSource() == logOutButton){
            aFrame.dispose();
            new LoginPage();
        }
    }

}
