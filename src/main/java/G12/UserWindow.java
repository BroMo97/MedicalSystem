package G12;

import com.github.lgooddatepicker.components.DatePicker;
import com.github.lgooddatepicker.optionalusertools.DateChangeListener;
import com.github.lgooddatepicker.zinternaltools.DateChangeEvent;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;
import java.util.Vector;

/**
 * This class is used for the user Window Gui.
 */
public class UserWindow extends Component implements ActionListener, DateChangeListener, ListSelectionListener {

    final private JFrame frame = new JFrame();
    private JLabel welcomeLabel;
    private JPanel mainPanel;
    private JPanel rightSide;
    private JButton homeButton;
    private JButton myAppointmentsButton;
    private JButton editProfileButton;
    private JButton logOut;
    private JPanel homePanel;
    private JPanel myAppointmentsPanel;
    private JButton newAppointmentButton;
    private JScrollPane appointmentsScrollPane;
    private JButton cancelAppointmentButton;
    private JButton shiftAppointmentButton;
    private JLabel firstnameLabel;
    private JLabel lastnameLabel;
    private JLabel addressLabel;
    private JLabel insuranceNameLabel;
    private JLabel insuranceTypeLabel;
    private JPanel editProfilePanel;
    private JPanel newAppointmentPanel;
    private JButton backButton;
    private JComboBox<String> healthProblemComboBox;
    private JTextField radiusTextField;
    private JButton newAppointmentSearchButton;
    private JScrollPane homeScrollPane;
    private JScrollPane newAppointmentScrollPane;
    private JButton makeAppointmentButton;
    private JPanel makeAppointmentPanel;
    private JButton backButton1;
    private JButton submitButton;
    private JLabel editFirstnameLabel;
    private JLabel editLastnameLabel;
    private JLabel editStreetLabel;
    private JLabel editInsuranceNameLabel;
    private JLabel editInsuranceTypeLabel;
    private JTextField firstnameTextField;
    private JTextField lastnameTextField;
    private JTextField streetTextField;
    private JTextField insuranceNameTextField;
    private JComboBox<String> insuranceTypeComboBox;
    private JLabel editZipLabel;
    private JTextField zipTextField;
    private JLabel editCityLabel;
    private JTextField cityTextField;
    private JLabel editNumberLabel;
    private JTextField numberTextField;
    private JCheckBox asthmaCheckBox;
    private JCheckBox diabetesCheckBox;
    private JTextField otherTextField;
    private JCheckBox copdCheckBox;
    private JLabel otherLabel;
    private JCheckBox thrombosisCheckBox;
    private JButton editButton;
    private JButton saveButton;
    private JTextField emailTextField;
    private JLabel editEmailLabel;
    private JLabel editBirthdayLabel;
    private JLabel doctorTypeLabel;
    private JLabel doctorNameLabel;
    private JLabel doctorAddressLabel;
    private JTextArea describeProblemTextArea;
    private DatePicker datePicker;
    private JButton showDetailsButton;
    private JPanel appointmentDetailsPanel;
    private JButton backButton2;
    private JLabel doctorTypeLabel1;
    private JLabel doctorNameLabel1;
    private JLabel doctorAddressLabel1;
    private JLabel appointmentDateLabel;
    private JLabel problemLabel;
    private JButton showDetailsButton1;
    private JTextField medicamentsTextField;
    private JTextField allergiesTextField;
    private JLabel medicamentLabel;
    private JLabel allergiesLabel;
    private JButton exportHealthDataButton;
    private JButton submitShiftButton;
    private JLabel shiftAppointmentsMsg;
    private JComboBox<String> genderComboBox;
    private JLabel genderLabel;
    private DatePicker birthdayDatePicker;
    private DatePicker shiftDatePicker;
    private JLabel shiftDateLabel;
    private JLabel shiftTimeLabel;
    private JComboBox<ReminderOptions> reminderComboBox;
    private JLabel shiftReminderLabel;
    private JComboBox<ReminderOptions> shiftReminderComboBox;
    private JComboBox<String> timePickerComboBox;
    private JComboBox<String> shiftTimePicker;
    private final DefaultListModel<Appointment> nextAppointmentListModel = new DefaultListModel<>();
    private final DefaultListModel<Appointment> allAppointmentListModel = new DefaultListModel<>();
    private final JList<Appointment> nextAppointmentsList;
    private final JList<Appointment> allAppointmentsList;
    private JList<Doctor> doctorsJList;
    private Doctor selectedDoc;
    private final NormalUser user;

    UserWindow(NormalUser normalUser) throws SQLException, ParseException {
        user = normalUser;
        user.setHealthProblem();
        frame.setSize(950, 700);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        welcomeLabel.setText(" Welcome " + normalUser.getFirstname() + " " + normalUser.getLastname());

        //home-page:
        homeButton.addActionListener(this);
        firstnameLabel.setText("Firstname: " + normalUser.getFirstname());
        lastnameLabel.setText("Lastname: " + normalUser.getLastname());
        addressLabel.setText("Address: " + normalUser.getStreet() + ", " + normalUser.getZip() + ", " + normalUser.getCity());
        insuranceNameLabel.setText("Insurance Name: " + normalUser.getInsurance_name());
        insuranceTypeLabel.setText("Insurance Type: " + normalUser.getInsurance_type());
        for (Appointment i : user.loadAppointments()) {
            allAppointmentListModel.addElement(i);
            Date date = new SimpleDateFormat("d. MMMM yyyy").parse(i.getDate());
            if(isDateInCurrentWeek(date)){
                nextAppointmentListModel.addElement(i);
            }
        }
        nextAppointmentsList = new JList<>(nextAppointmentListModel);
        homeScrollPane.setViewportView(nextAppointmentsList);
        showDetailsButton1.addActionListener(this);
        showDetailsButton1.setEnabled(false);
        nextAppointmentsList.addListSelectionListener(this);


        //new-appointment-page:
        newAppointmentButton.addActionListener(this);
        backButton.addActionListener(this);
        newAppointmentSearchButton.addActionListener(this);
        makeAppointmentButton.addActionListener(this);
        String[] healthProblems = {"All","Radiologists", "Anesthesiologists", "Pediatricians", "Cardiologists", "Allergists",
                "Dermatologists", "Gynecologists", "Urologists"};
        for (String i: healthProblems) { healthProblemComboBox.addItem(i); }
        newAppointmentScrollPane.setViewportView(doctorsJList);
        reminderComboBox.addItem(ReminderOptions.TenMin);
        reminderComboBox.addItem(ReminderOptions.OneHour);
        reminderComboBox.addItem(ReminderOptions.ThreeDays);
        reminderComboBox.addItem(ReminderOptions.OneWeek);
        makeAppointmentButton.setEnabled(false);

        //make-appointment-page:
        backButton1.addActionListener(this);
        submitButton.addActionListener(this);
        datePicker.setDateToToday();
        datePicker.addDateChangeListener(this);

        //my-appointments-page:
        myAppointmentsButton.addActionListener(this);
        cancelAppointmentButton.addActionListener(this);
        shiftAppointmentButton.addActionListener(this);
        showDetailsButton.addActionListener(this);
        backButton2.addActionListener(this);
        allAppointmentsList = new JList<>(allAppointmentListModel);
        appointmentsScrollPane.setViewportView(allAppointmentsList);
        showDetailsButton.setEnabled(false);
        shiftAppointmentButton.setEnabled(false);
        cancelAppointmentButton.setEnabled(false);
        allAppointmentsList.addListSelectionListener(this);

        //show-appointment-details-page:
        submitShiftButton.addActionListener(this);
        submitShiftButton.setVisible(false);
        shiftDatePicker.setVisible(false);
        shiftTimePicker.setVisible(false);
        shiftDateLabel.setVisible(false);
        shiftTimeLabel.setVisible(false);
        shiftAppointmentsMsg.setVisible(false);
        shiftReminderLabel.setVisible(false);
        shiftReminderComboBox.setVisible(false);
        shiftReminderComboBox.addItem(ReminderOptions.TenMin);
        shiftReminderComboBox.addItem(ReminderOptions.OneHour);
        shiftReminderComboBox.addItem(ReminderOptions.ThreeDays);
        shiftReminderComboBox.addItem(ReminderOptions.OneWeek);
        shiftDatePicker.addDateChangeListener(this);

        //edit-profile-page:
        String[] insuranceTypes = {"Private", "Public"};
        editProfileButton.addActionListener(this);
        editButton.addActionListener(this);
        saveButton.addActionListener(this);
        exportHealthDataButton.addActionListener(this);
        String[] gender = {"Female", "Male", "other"};
        for (String i: gender) {genderComboBox.addItem(i);}
        genderComboBox.setSelectedItem(normalUser.getGender());
        firstnameTextField.setText(normalUser.getFirstname());
        firstnameTextField.setVisible(false);
        lastnameTextField.setText(normalUser.getLastname());
        lastnameTextField.setVisible(false);
        emailTextField.setText(normalUser.getEmail());
        emailTextField.setVisible(false);
        birthdayDatePicker.setText(normalUser.getBirthday());
        birthdayDatePicker.setVisible(false);
        streetTextField.setText(normalUser.getStreet());
        streetTextField.setVisible(false);
        zipTextField.setText(normalUser.getZip());
        zipTextField.setVisible(false);
        cityTextField.setText(normalUser.getCity());
        cityTextField.setVisible(false);
        insuranceNameTextField.setText(normalUser.getInsurance_name());
        insuranceNameTextField.setVisible(false);
        for (String i: insuranceTypes) { insuranceTypeComboBox.addItem(i); }
        insuranceTypeComboBox.setSelectedItem(normalUser.getInsurance_type());
        insuranceTypeComboBox.setVisible(false);
        numberTextField.setText(normalUser.getNumber());
        numberTextField.setVisible(false);
        otherTextField.setVisible(false);
        otherTextField.setText(normalUser.getHealthProblem().getOther());
        medicamentsTextField.setVisible(false);
        medicamentsTextField.setText(normalUser.getHealthProblem().getMedicament());
        allergiesTextField.setVisible(false);
        allergiesTextField.setText(normalUser.getHealthProblem().getAllergies());
        saveButton.setVisible(false);

        genderLabel.setText("Gender: " + normalUser.getGender());
        editFirstnameLabel.setText("Firstname: " + normalUser.getFirstname());
        editLastnameLabel.setText("Lastname: " + normalUser.getLastname());
        editEmailLabel.setText("E-mail: " + normalUser.getEmail());
        editBirthdayLabel.setText("Date of birth: " + normalUser.getBirthday());
        editStreetLabel.setText("Street: " + normalUser.getStreet());
        editZipLabel.setText("zip: " + normalUser.getZip());
        editCityLabel.setText("City: " + normalUser.getCity());
        editInsuranceNameLabel.setText("Insurance Name: " + normalUser.getInsurance_name());
        editInsuranceTypeLabel.setText("Insurance Type: " + normalUser.getInsurance_type());
        editNumberLabel.setText("Number: " + normalUser.getNumber());
        diabetesCheckBox.setSelected(normalUser.getHealthProblem().isDiabetes());
        asthmaCheckBox.setSelected(normalUser.getHealthProblem().isAsthma());
        copdCheckBox.setSelected(normalUser.getHealthProblem().isCopd());
        thrombosisCheckBox.setSelected(normalUser.getHealthProblem().isThrombosis());
        otherLabel.setText("Other: " + normalUser.getHealthProblem().getOther());
        medicamentLabel.setText("Medicaments: " + normalUser.getHealthProblem().getMedicament());
        allergiesLabel.setText("Allergies: " + normalUser.getHealthProblem().getAllergies());

        genderComboBox.setVisible(false);
        diabetesCheckBox.setEnabled(false);
        asthmaCheckBox.setEnabled(false);
        copdCheckBox.setEnabled(false);
        thrombosisCheckBox.setEnabled(false);
        logOut.addActionListener(this);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if( e.getSource() == homeButton){
            nextAppointmentListModel.removeAllElements();
            try {
                for (Appointment i : user.loadAppointments()) {
                    Date date = new SimpleDateFormat("d. MMMM yyyy").parse(i.getDate());
                    if(isDateInCurrentWeek(date)){
                        nextAppointmentListModel.addElement(i);
                    }
                }
            } catch (SQLException | ParseException ex) {
                ex.printStackTrace();
            }

            rightSide.removeAll();
            rightSide.add(homePanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if (e.getSource() == showDetailsButton1){
            rightSide.removeAll();
            rightSide.add(appointmentDetailsPanel);
            rightSide.repaint();
            rightSide.revalidate();

            Appointment appointment = nextAppointmentsList.getSelectedValue();

            doctorTypeLabel1.setText(appointment.getDoctor().getDoctor_type());
            doctorNameLabel1.setText(appointment.getDoctor().getName());
            doctorAddressLabel1.setText(appointment.getDoctor().getAddress());
            appointmentDateLabel.setText(appointment.getDate() + ", " + appointment.getTime());
            problemLabel.setText(appointment.getProblem());
        }

        if( e.getSource() == myAppointmentsButton){
            allAppointmentListModel.removeAllElements();
            try {
                for (Appointment i: user.loadAppointments()) {
                    allAppointmentListModel.addElement(i);
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            rightSide.removeAll();
            rightSide.add(myAppointmentsPanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if(e.getSource() == showDetailsButton){
            submitShiftButton.setVisible(false);
            shiftAppointmentsMsg.setVisible(false);
            shiftDateLabel.setVisible(false);
            shiftDatePicker.setVisible(false);
            shiftTimeLabel.setVisible(false);
            shiftTimePicker.setVisible(false);
            shiftReminderLabel.setVisible(false);
            shiftReminderComboBox.setVisible(false);

            rightSide.removeAll();
            rightSide.add(appointmentDetailsPanel);
            rightSide.repaint();
            rightSide.revalidate();

            Appointment appointment = allAppointmentsList.getSelectedValue();

            doctorTypeLabel1.setText(appointment.getDoctor().getDoctor_type());
            doctorNameLabel1.setText(appointment.getDoctor().getName());
            doctorAddressLabel1.setText(appointment.getDoctor().getAddress() + ", " + appointment.getDoctor().getCity()
                    + ", " + appointment.getDoctor().getZip());
            appointmentDateLabel.setText(appointment.getDate() + ", " + appointment.getTime());
            problemLabel.setText(appointment.getProblem());
        }

        if (e.getSource() == shiftAppointmentButton){
            rightSide.removeAll();
            rightSide.add(appointmentDetailsPanel);
            rightSide.repaint();
            rightSide.revalidate();

            Appointment appointment = allAppointmentsList.getSelectedValue();

            doctorTypeLabel1.setText(appointment.getDoctor().getDoctor_type());
            doctorNameLabel1.setText(appointment.getDoctor().getName());
            doctorAddressLabel1.setText(appointment.getDoctor().getAddress() + ", " + appointment.getDoctor().getCity()
                    + ", " + appointment.getDoctor().getZip());
            appointmentDateLabel.setText(appointment.getDate() + ", " + appointment.getTime());
            problemLabel.setText(appointment.getProblem());
            submitShiftButton.setVisible(true);
            shiftAppointmentsMsg.setVisible(true);
            shiftDateLabel.setVisible(true);
            shiftDatePicker.setVisible(true);
            shiftTimeLabel.setVisible(true);
            shiftTimePicker.setVisible(true);
            shiftReminderLabel.setVisible(true);
            shiftReminderComboBox.setVisible(true);
        }

        if(e.getSource() == backButton2){
            rightSide.removeAll();
            rightSide.add(myAppointmentsPanel);
            rightSide.repaint();
            rightSide.revalidate();

            submitShiftButton.setVisible(false);
            shiftAppointmentsMsg.setVisible(false);
            shiftDateLabel.setVisible(false);
            shiftDatePicker.setVisible(false);
            shiftTimeLabel.setVisible(false);
            shiftTimePicker.setVisible(false);
        }

        if (e.getSource() == submitShiftButton){
            Appointment appointment = allAppointmentsList.getSelectedValue();
            nextAppointmentListModel.removeElement(appointment);

            appointment.setDate(shiftDatePicker.getText());
            appointment.setTime((String) shiftTimePicker.getSelectedItem());
            try {
                appointment.setReminder(user.calculateReminder(shiftDatePicker.getText(), (String) shiftTimePicker.getSelectedItem(), (ReminderOptions) shiftReminderComboBox.getSelectedItem()));
            } catch (ParseException ex) {
                ex.printStackTrace();
            }

            boolean shiftSuccess = user.shiftAppointment(appointment);
            Date date = null;

            try {
                date = new SimpleDateFormat("d. MMMM yyyy").parse(shiftDatePicker.getText());
            } catch (ParseException ex) {
                ex.printStackTrace();
            }

            if(shiftSuccess){
                if (isDateInCurrentWeek(date)) {
                    nextAppointmentListModel.addElement(appointment);
                }

                allAppointmentListModel.removeAllElements();
                try {
                    for (Appointment i: user.loadAppointments()) {
                        allAppointmentListModel.addElement(i);
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }

                new SendMailPrepare(user.getEmail(), user.getFirstname(), user.getLastname(), appointment.getDate(), appointment.getTime(), appointment.getDoctor_type(), 2);

                rightSide.removeAll();
                rightSide.add(myAppointmentsPanel);
                rightSide.repaint();
                rightSide.revalidate();
            }
        }

        if (e.getSource() == cancelAppointmentButton){
            Appointment appointment = allAppointmentsList.getSelectedValue();
            nextAppointmentListModel.removeElement(appointment);
            boolean cancelSuccess = user.cancelAppointment(appointment);
            Date date = null;

            try {
                date = new SimpleDateFormat("d. MMMM yyyy").parse(appointment.getDate());
            } catch (ParseException ex) {
                ex.printStackTrace();
            }

            if(cancelSuccess){
                if (isDateInCurrentWeek(date)) {
                    nextAppointmentListModel.addElement(appointment);
                }

                allAppointmentListModel.removeAllElements();
                try {
                    for (Appointment i: user.loadAppointments()) {
                        allAppointmentListModel.addElement(i);
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }

                new SendMailPrepare(user.getEmail(), user.getFirstname(), user.getLastname(), appointment.getDate(), appointment.getTime(), appointment.getDoctor_type(), 1);
                JOptionPane.showMessageDialog(null, "Appointment canceled!");
            } else {
                JOptionPane.showMessageDialog(null, "Error appointment not canceled!");
            }
        }

        if( e.getSource() == editProfileButton){
            rightSide.removeAll();
            rightSide.add(editProfilePanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if( e.getSource() == editButton){
            genderLabel.setText("Gender: ");
            editFirstnameLabel.setText("Firstname:");
            editLastnameLabel.setText("Lastname:");
            editEmailLabel.setText("E-mail:");
            editBirthdayLabel.setText("Date of birth:");
            editStreetLabel.setText("Street:");
            editZipLabel.setText("Zip:");
            editCityLabel.setText("City:");
            editInsuranceNameLabel.setText("Insurance Name:");
            editInsuranceTypeLabel.setText("Insurance Type:");
            editNumberLabel.setText("Number:");
            otherLabel.setText("Other:");
            medicamentLabel.setText("Medicaments: ");
            allergiesLabel.setText("Allergies: ");

            genderComboBox.setVisible(true);
            firstnameTextField.setVisible(true);
            lastnameTextField.setVisible(true);
            emailTextField.setVisible(true);
            birthdayDatePicker.setVisible(true);
            streetTextField.setVisible(true);
            editZipLabel.setVisible(true);
            zipTextField.setVisible(true);
            editCityLabel.setVisible(true);
            cityTextField.setVisible(true);
            insuranceNameTextField.setVisible(true);
            insuranceTypeComboBox.setVisible(true);
            numberTextField.setVisible(true);
            otherTextField.setVisible(true);
            medicamentsTextField.setVisible(true);
            allergiesTextField.setVisible(true);
            saveButton.setVisible(true);
            editButton.setVisible(false);

            diabetesCheckBox.setEnabled(true);
            asthmaCheckBox.setEnabled(true);
            copdCheckBox.setEnabled(true);
            thrombosisCheckBox.setEnabled(true);
        }

        if(e.getSource() == saveButton){
            genderLabel.setText("Gender: " + genderComboBox.getSelectedItem());
            editFirstnameLabel.setText("Firstname: " + firstnameTextField.getText());
            editLastnameLabel.setText("Lastname: " + lastnameTextField.getText());
            editEmailLabel.setText("E-mail: " + emailTextField.getText());
            editBirthdayLabel.setText("Date of birth: " + birthdayDatePicker.getText());
            editStreetLabel.setText("Street: " + streetTextField.getText());
            editZipLabel.setText("zip: " + zipTextField.getText());
            editCityLabel.setText("City: " + cityTextField.getText());
            editInsuranceNameLabel.setText("Insurance Name: " + insuranceNameTextField.getText());
            editInsuranceTypeLabel.setText("Insurance Type: " + insuranceTypeComboBox.getSelectedItem());
            editNumberLabel.setText("Number: " + numberTextField.getText());
            otherLabel.setText("Other: " + otherTextField.getText());
            medicamentLabel.setText("Medicaments: "+ medicamentsTextField.getText());
            allergiesLabel.setText("Allergies:" + allergiesTextField.getText());

            genderComboBox.setVisible(false);
            firstnameTextField.setVisible(false);
            lastnameTextField.setVisible(false);
            emailTextField.setVisible(false);
            birthdayDatePicker.setVisible(false);
            streetTextField.setVisible(false);
            zipTextField.setVisible(false);
            cityTextField.setVisible(false);
            insuranceNameTextField.setVisible(false);
            insuranceTypeComboBox.setVisible(false);
            numberTextField.setVisible(false);
            otherTextField.setVisible(false);
            medicamentsTextField.setVisible(false);
            allergiesTextField.setVisible(false);

            diabetesCheckBox.setEnabled(false);
            asthmaCheckBox.setEnabled(false);
            copdCheckBox.setEnabled(false);
            thrombosisCheckBox.setEnabled(false);
            saveButton.setVisible(false);
            editButton.setVisible(true);

            user.setGender((String) genderComboBox.getSelectedItem());
            user.setFirstname(firstnameTextField.getText());
            user.setLastname(lastnameTextField.getText());
            user.setEmail(emailTextField.getText());
            user.setBirthday(birthdayDatePicker.getText());
            user.setStreet(streetTextField.getText());
            user.setZip(zipTextField.getText());
            user.setCity(cityTextField.getText());
            user.setNumber(numberTextField.getText());
            user.setInsurance_name(insuranceNameTextField.getText());
            user.setInsurance_type((String) insuranceTypeComboBox.getSelectedItem());
            user.getHealthProblem().setDiabetes(diabetesCheckBox.isSelected());
            user.getHealthProblem().setAsthma(asthmaCheckBox.isSelected());
            user.getHealthProblem().setCopd(copdCheckBox.isSelected());
            user.getHealthProblem().setThrombosis(thrombosisCheckBox.isSelected());
            user.getHealthProblem().setOther(otherTextField.getText());
            user.getHealthProblem().setMedicament(medicamentsTextField.getText());
            user.getHealthProblem().setAllergies(allergiesTextField.getText());

            try {
                user.updateInformation();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }

        if (e.getSource() == exportHealthDataButton){
            int format = JOptionPane.showOptionDialog(null, "Export as .pdf or .txt ?", "Data format", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, new String[]{".pdf", ".txt"}, "Cancel");

            JFileChooser saveFileChooser = new JFileChooser();

            saveFileChooser.showSaveDialog(this);


            if(format == JOptionPane.YES_OPTION){

                try {
                    user.exportHealthData(false, String.valueOf(saveFileChooser.getSelectedFile()));
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }

            if(format == JOptionPane.NO_OPTION){

                try {
                    user.exportHealthData(true, String.valueOf(saveFileChooser.getSelectedFile()));
                } catch (IOException ex) {
                    ex.printStackTrace();
                }

            }
        }

        if( e.getSource() == newAppointmentButton){
            rightSide.removeAll();
            rightSide.add(newAppointmentPanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if( e.getSource() == backButton){
            rightSide.removeAll();
            rightSide.add(homePanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if (e.getSource() == newAppointmentSearchButton){
            Vector<Doctor> allDocs = new Vector<>();
            Vector<Doctor> selectedDocs = new Vector<>();
            String selectedDoctor = (String) healthProblemComboBox.getSelectedItem();

            if (Objects.equals(radiusTextField.getText(), "")){
                DBconnection con = new DBconnection();

                try {
                    allDocs = con.loadAllDoctors();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            } else {
                try {
                    allDocs = DistanceChecker.getDoctoresFilteredByRadius(user, radiusTextField.getText());
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

            if(Objects.equals(selectedDoctor, "All")){
                selectedDocs = allDocs;
            } else {
                for (Doctor doc: allDocs) {
                    if(Objects.equals(doc.getDoctor_type(), selectedDoctor)){
                        selectedDocs.add(doc);
                    }
                }
            }

            doctorsJList = new JList<>(selectedDocs);
            newAppointmentScrollPane.setViewportView(doctorsJList);
            doctorsJList.addListSelectionListener(this);
        }

        if( e.getSource() == makeAppointmentButton) {
            rightSide.removeAll();
            rightSide.add(makeAppointmentPanel);
            rightSide.repaint();
            rightSide.revalidate();

            selectedDoc = doctorsJList.getSelectedValue();
            doctorTypeLabel.setText(selectedDoc.getDoctor_type());
            doctorNameLabel.setText(selectedDoc.getName());
            doctorAddressLabel.setText(selectedDoc.getAddress());

        }

        if(e.getSource() == submitButton){
            Date date = null;
            boolean submitAppointment;
            Appointment appointment = new Appointment();

            appointment.setUser_id(user.getId());
            appointment.setDoctor(selectedDoc);
            appointment.setDate(datePicker.getText());
            appointment.setTime((String) timePickerComboBox.getSelectedItem());
            appointment.setProblem(describeProblemTextArea.getText());
            appointment.setDoctor_type(selectedDoc.getDoctor_type());
            try {
                appointment.setReminder(user.calculateReminder(datePicker.getText(), (String) timePickerComboBox.getSelectedItem(), (ReminderOptions) reminderComboBox.getSelectedItem()));
            } catch (ParseException ex) {
                ex.printStackTrace();
            }

            submitAppointment = user.makeAppointment(appointment);

            try {
                date = new SimpleDateFormat("d. MMMM yyyy").parse(datePicker.getText());
            } catch (ParseException ex) {
                ex.printStackTrace();
            }

            if(submitAppointment){
                if (isDateInCurrentWeek(date)) {
                    nextAppointmentListModel.addElement(appointment);
                }
                allAppointmentListModel.removeAllElements();
                try {
                    for (Appointment i: user.loadAppointments()) {
                        allAppointmentListModel.addElement(i);
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }

                rightSide.removeAll();
                rightSide.add(myAppointmentsPanel);
                rightSide.repaint();
                rightSide.revalidate();

                new SendMailPrepare(user.getEmail(), user.getFirstname(), user.getLastname(), appointment.getDate(), appointment.getTime(), appointment.getDoctor_type(), 3);
            }
        }

        if( e.getSource() == backButton1) {
            rightSide.removeAll();
            rightSide.add(newAppointmentPanel);
            rightSide.repaint();
            rightSide.revalidate();
        }

        if (e.getSource() == logOut){
            frame.dispose();
            new LoginPage();
        }
    }

    public static boolean isDateInCurrentWeek(Date date) {
        Calendar currentWeek = Calendar.getInstance();
        int week = currentWeek.get(Calendar.WEEK_OF_YEAR);
        int year = currentWeek.get(Calendar.YEAR);

        Calendar inputWeek = Calendar.getInstance();
        inputWeek.setTime(date);
        int targetWeek = inputWeek.get(Calendar.WEEK_OF_YEAR);
        int targetYear = inputWeek.get(Calendar.YEAR);

        return week == targetWeek && year == targetYear;
    }

    @Override
    public void dateChanged(DateChangeEvent dateChangeEvent) {
        if (dateChangeEvent.getSource() == datePicker){
            DBconnection con = new DBconnection();
            selectedDoc = doctorsJList.getSelectedValue();
            LocalDate appointmentDate = LocalDate.parse(datePicker.getText(), DateTimeFormatter.ofPattern("d. MMMM yyyy"));

            Vector<String> availableTimes = TimeMap.parseDoctorSchedule(selectedDoc.getOpening_times(), appointmentDate.getDayOfWeek().getValue());

            try {
                availableTimes = con.validateAppointment(String.valueOf(selectedDoc.getId()), datePicker.getText(), availableTimes);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            timePickerComboBox.removeAllItems();
            for (String i : availableTimes) {
                timePickerComboBox.addItem(i);
            }
        }

        if (dateChangeEvent.getSource() == shiftDatePicker){
            DBconnection con = new DBconnection();
            Appointment selectedAppointment = allAppointmentsList.getSelectedValue();
            LocalDate appointmentDate = LocalDate.parse(shiftDatePicker.getText(), DateTimeFormatter.ofPattern("d. MMMM yyyy"));

            Vector<String> availableTimes = TimeMap.parseDoctorSchedule(selectedAppointment.getDoctor().getOpening_times(), appointmentDate.getDayOfWeek().getValue());

            try {
                availableTimes = con.validateAppointment(String.valueOf(selectedAppointment.getDoctor().getId()), datePicker.getText(), availableTimes);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            shiftTimePicker.removeAllItems();
            for (String i : availableTimes) {
                shiftTimePicker.addItem(i);
            }
        }
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (e.getSource() == allAppointmentsList){
            showDetailsButton.setEnabled(true);
            shiftAppointmentButton.setEnabled(true);
            cancelAppointmentButton.setEnabled(true);
        }

        if (e.getSource() == nextAppointmentsList){
            showDetailsButton1.setEnabled(true);
        }
        if (e.getSource() == doctorsJList){
            makeAppointmentButton.setEnabled(true);
        }
    }
}
