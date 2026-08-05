package G12;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import javax.swing.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.util.*;

/**
 * This class extends the User class and contains all methods that the normal user should be able to do.
 */

public class NormalUser extends User {
    private  String gender;
    private  String firstname;
    private  String lastname;
    private  String email;
    private  String birthday;
    private  String street;
    private  String zip;
    private  String city;
    private  String number;
    private  String insurance_name;
    private  String insurance_type;
    private HealthProblem healthProblem;
    private Coordinates coordinates;

    /**
     * The constructor of the NormalUser class sets the attribute admin to the value false, because the normal user
     * is not the admin.
     */
    NormalUser(){
        this.setAdmin(false);
    }

    //getter methods
    public String getGender() {
        return gender;
    }
    public String getFirstname() {
        return firstname;
    }
    public String getLastname() {
        return lastname;
    }
    public String getEmail() {
        return email;
    }
    public String getBirthday() {
        return birthday;
    }
    public String getStreet() {
        return street;
    }
    public String getZip() {
        return zip;
    }
    public String getCity() {
        return city;
    }
    public String getNumber() {
        return number;
    }
    public String getInsurance_name() {
        return insurance_name;
    }
    public String getInsurance_type() {
        return insurance_type;
    }
    public HealthProblem getHealthProblem() {
        return healthProblem;
    }
    public Coordinates getCoordinates() {
        return coordinates;
    }

    //setter methods
    public void setGender(String gender) {
        this.gender = gender;
    }
    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }
    public void setStreet(String street) {
        this.street = street;
    }
    public void setZip(String zip) {
        this.zip = zip;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public void setNumber(String number) {
        this.number = number;
    }
    public void setInsurance_name(String insurance_name) {
        this.insurance_name = insurance_name;
    }
    public void setInsurance_type(String insurance_type) {
        this.insurance_type = insurance_type;
    }

    /**
     * This method sets the attribute health problem, by creating a new instance of the object HealthProblem and
     * passes the user_id as a parameter to the constructor of the HealthProblem class.
     * @throws SQLException because the values of the health problem are loaded from the database.
     */
    public void setHealthProblem() throws SQLException {
        this.healthProblem = new HealthProblem(getId());
    }
    public void setCoordinates(Double lat, Double lon) {
        this.coordinates = new Coordinates();
        this.coordinates.lat = lat;
        this.coordinates.lon = lon;
    }

    /**
     * This method is used for registering a new user and inserting the new user in the database.
     * @return returns a boolean value to let the system know if the insertion was successfully.
     */
    public boolean register(){
        DBconnection con = new DBconnection();

        coordinates=DistanceChecker.setCoordinates(street, city, zip);
        String query = "INSERT INTO user (user_id, password, gender, firstname, lastname, email, birthday, street, zip, city, " +
                "number, insurance_name, insurance_type, admin, lat, lon, salt)\n" +
                "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?);";
        try {
            PreparedStatement ps = con.getCon().prepareStatement(query);

            ps.setString(1, getUsername());
            ps.setString(2, getPassword());
            ps.setString(3, gender);
            ps.setString(4, firstname);
            ps.setString(5, lastname);
            ps.setString(6, email);
            ps.setString(7, birthday);
            ps.setString(8, street);
            ps.setString(9, zip);
            ps.setString(10, city);
            ps.setString(11, number);
            ps.setString(12, insurance_name);
            ps.setString(13, insurance_type);
            ps.setString(14, String.valueOf(coordinates.lat));
            ps.setString(15, String.valueOf(coordinates.lon));
            ps.setString(16, String.valueOf(getSalt()));

            ps.execute();
            return true;
        } catch (SQLException e){
            return false;
        }
    }

    /**
     * This method is used, when the user wants to change something about his personal information.
     * @throws SQLException because a database connection is created, for updating the changed information
     * in the database as well.
     */
    public void updateInformation() throws SQLException {
        DBconnection con = new DBconnection();

        Coordinates coordinates = DistanceChecker.setCoordinates(street, city, zip);
        setCoordinates(coordinates.lat, coordinates.lon);

        String query = "UPDATE user\n" +
                "SET firstname = ?, lastname = ?, email = ?, birthday = ?, street = ?, zip = ?, city = ?, number = ?, insurance_name = ?, insurance_type = ?, gender = ?, lat = ?, lon = ?" +
                "WHERE id = ?;";

        PreparedStatement ps =  con.getCon().prepareStatement(query);

        ps.setString(1, firstname);
        ps.setString(2, lastname);
        ps.setString(3, email);
        ps.setString(4, birthday);
        ps.setString(5, street);
        ps.setString(6, zip);
        ps.setString(7, city);
        ps.setString(8, number);
        ps.setString(9, insurance_name);
        ps.setString(10, insurance_type);
        ps.setString(11, gender);
        ps.setString(12, String.valueOf(coordinates.lat));
        ps.setString(13, String.valueOf(coordinates.lon));
        ps.setString(14, String.valueOf(this.getId()));

        ps.execute();

        healthProblem.updateHealthProblem();

        JOptionPane.showMessageDialog(null, "Edited!");

    }

    /**
     * This method is used to calculate the reminder of the chosen date and time of the appointment.
     * @param date the chosen date for the appointment.
     * @param time the chosen time for the appointment.
     * @param reminderOption the chosen reminderOption for the appointment.
     * @return returns a string which contains the date and time for the reminder.
     */
    public String calculateReminder(String date, String time, ReminderOptions reminderOption) throws ParseException{
        SimpleDateFormat format = new SimpleDateFormat("d. MMMM yyyy HH:mm");
        Date reminderDate = format.parse(date + " " + time);

        long millis = reminderDate.getTime();
        long selectedOption = switch (reminderOption) {
            case TenMin ->
                    // 10 Minutes
                    millis - 600000;
            case OneHour ->
                    // 1 hour
                    millis - 3600000;
            case ThreeDays ->
                    // 3 days
                    millis - 259200000;
            case OneWeek ->
                    // 1 week
                    millis - 604800000;
        };

        Date result = new Date(selectedOption);
        format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        return format.format(result);
    }

    /**
     * This method is used when the user wants to create a new appointment and saves the new created appointment
     * in the database.
     * @param appointment the new created appointment.
     * @return return a boolean value to let the system know if the creation was successfully.
     */
    public boolean makeAppointment(Appointment appointment)  {
        DBconnection con = new DBconnection();

        LocalDate today = LocalDate.now();
        LocalDate appointmentDate = LocalDate.parse(appointment.getDate(), DateTimeFormatter.ofPattern("d. MMMM yyyy"));

        if(appointmentDate.isBefore(today) || isWeekend(appointmentDate) ) {
            JOptionPane.showMessageDialog(null, "Please select a right Date!");
            return false;
        }

        String query = "INSERT INTO appointments (user_id, doctor_id, date, time, problem, doctor_type, reminder)\n" +
                "VALUES(?, ?, ?, ?, ?, ?, ?);";

        try {
            PreparedStatement ps = con.getCon().prepareStatement(query);

            ps.setString(1, String.valueOf(this.getId()));
            ps.setString(2, String.valueOf(appointment.getDoctor().getId()));
            ps.setString(3, appointment.getDate());
            ps.setString(4, appointment.getTime());
            ps.setString(5, appointment.getProblem());
            ps.setString(6, appointment.getDoctor_type());
            ps.setString(7, appointment.getReminder());

            ps.execute();

            JOptionPane.showMessageDialog(null, "Appointment submitted!");
            return true;
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Error appointment not submitted!");
            return false;
        }
    }

    /**
     * This method loads all appointments of the user.
     * @return returns a Vector of Appointment objects.
     * @throws SQLException because a database connection is created.
     */
    public Vector<Appointment> loadAppointments() throws SQLException{
        Vector<Appointment> appointments = new Vector<>();
        DBconnection con = new DBconnection();
        String query = "SELECT * FROM `appointments` WHERE user_id = ?";

        PreparedStatement ps = con.getCon().prepareStatement(query);
        ps.setString(1, String.valueOf(getId()));
        ResultSet result = ps.executeQuery();

        while (result.next()){
            Appointment appointment = new Appointment();
            Doctor doctor = con.loadDoctor(result.getInt(3));

            appointment.setId(result.getInt(1));
            appointment.setUser_id(result.getInt(2));
            appointment.setDoctor(doctor);
            appointment.setDate(result.getString(4));
            appointment.setTime(result.getString(5));
            appointment.setProblem(result.getString(6));
            appointment.setDoctor_type(result.getString(7));

            appointments.add(appointment);
        }

        return appointments;
    }

    /**
     * This method is used for shifting an existing appointment and also updating the changes in the database.
     * @param appointment the selected appointment which is going to be shifted.
     * @return return a boolean value to let the system know if the shifting was successfully.
     */
    public boolean shiftAppointment(Appointment appointment){
        DBconnection con = new DBconnection();

        LocalDate today = LocalDate.now();
        LocalDate appointmentDate = LocalDate.parse(appointment.getDate(), DateTimeFormatter.ofPattern("d. MMMM yyyy"));

        if(appointmentDate.isBefore(today) || isWeekend(appointmentDate) ) {
            JOptionPane.showMessageDialog(null, "Please select a right Date!");
            return false;
        }

        String query = "UPDATE appointments\n" +
                "SET date = ?, time = ?, reminder = ?" +
                "WHERE id = ?;";

        try {
            PreparedStatement ps = con.getCon().prepareStatement(query);

            ps.setString(1, appointment.getDate());
            ps.setString(2, appointment.getTime());
            ps.setString(3, appointment.getReminder());
            ps.setString(4, String.valueOf(appointment.getId()));

            ps.execute();
            return true;
        } catch (SQLException e){
            return false;
        }
    }

    /**
     * This method is used for canceling an existing appointment and deleting it from the database.
     * @param appointment the selected appointment which is going to be canceled.
     * @return return a boolean value to let the system know if the canceling was successfully.
     */
    public boolean cancelAppointment(Appointment appointment){
        DBconnection con = new DBconnection();

        String query = "DELETE FROM appointments\n" +
                "WHERE id = ?;";

        try {
            PreparedStatement ps = con.getCon().prepareStatement(query);
            ps.setString(1, String.valueOf(appointment.getId()));

            ps.execute();
            return true;
        } catch (SQLException e){
            return false;
        }
    }

    /**
     * This method is used for exporting the health information from the user as pdf or txt.
     * @param format the format of the file pdf or txt.
     * @param saveLocation the location where the file should be saved.
     */
    public void exportHealthData(boolean format, String saveLocation) throws IOException {
        String encoding = "UTF-8";

        // pdf
        PDDocument pdfdoc = new PDDocument();

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        String time = dtf.format(now);

        String filenamepdf = saveLocation + ".pdf";
        String filenametxt = saveLocation + ".txt";

        if(format) {

            PrintWriter writer = new PrintWriter(filenametxt, encoding);

            // Enter information from Database here
            writer.println("Firstname: " + firstname);
            writer.println("Lastname: " + lastname);
            writer.println("Birthday: " + birthday);
            writer.println("Email-Address: " + email);
            writer.println("");
            writer.println("< Health Information >");
            writer.println("Diabetes: " + healthProblem.isDiabetes());
            writer.println("Asthma: " + healthProblem.isAsthma());
            writer.println("COPD: " + healthProblem.isCopd());
            writer.println("Thromobosis: " + healthProblem.isThrombosis());
            writer.println("Other: " + healthProblem.getOther());
            writer.println("Medicaments: " + healthProblem.getMedicament());
            writer.println("Allergies: " + healthProblem.getAllergies());
            writer.println("\n\n\n\nCreated at: " + time);
            writer.close();

        }
        else{

            PDPage firstPage = new PDPage();
            pdfdoc.addPage(firstPage);

            try (PDPageContentStream cont = new PDPageContentStream(pdfdoc, firstPage)) {
                cont.beginText();

                cont.setFont(PDType1Font.TIMES_ROMAN, 12);
                cont.setLeading(14.5f);

                String creationtime = "Created at: " + time;
                cont.showText(creationtime);
                cont.newLine();

                cont.setFont(PDType1Font.TIMES_ROMAN, 24);
                cont.newLineAtOffset(200, 700);

                String headline = "E-Health Consulting";
                cont.showText(headline);
                cont.newLine();

                cont.setFont(PDType1Font.TIMES_ROMAN, 12);
                cont.newLineAtOffset(-100, -75);

                String line1 = "Firstname: " + firstname;
                cont.showText(line1);
                cont.newLine();

                String line2 = "Lastname: " + lastname;
                cont.showText(line2);
                cont.newLine();

                String line3 = "Birthday: " + birthday;
                cont.showText(line3);
                cont.newLine();

                String line4 = "E-Mail Address: " + email;
                cont.showText(line4);
                cont.newLine();

                cont.newLine();

                String line5 = "< Health Information >";
                cont.showText(line5);
                cont.newLine();

                String line6 = "Diabetes: " + healthProblem.isDiabetes();
                cont.showText(line6);
                cont.newLine();

                String line7 = "Asthma: " + healthProblem.isAsthma();
                cont.showText(line7);
                cont.newLine();

                String line8 = "COPD: " + healthProblem.isCopd();
                cont.showText(line8);
                cont.newLine();

                String line9 = "Thrombosis: " + healthProblem.isThrombosis();
                cont.showText(line9);
                cont.newLine();

                String line10 = "Other: " + healthProblem.getOther();
                cont.showText(line10);
                cont.newLine();

                String line11 = "Medicaments: " + healthProblem.getMedicament();
                cont.showText(line11);
                cont.newLine();

                String line12 = "Allergies: " + healthProblem.getAllergies();
                cont.showText(line12);
                cont.newLine();

                cont.endText();
            } catch (IOException e) {
                e.printStackTrace();
            }

            pdfdoc.save(filenamepdf);
            pdfdoc.close();

        }
    }

    /**
     * Tis method is in the makeAppointment and shift appointment method and checks if the selected date
     * is in the weekend.
     * @param date the date which should be checked.
     * @return return a boolean value. True if the date is in the weekend and false if it is not.
     */
    public static boolean isWeekend(final LocalDate date) {
        DayOfWeek day = DayOfWeek.of(date.get(ChronoField.DAY_OF_WEEK));
        return day == DayOfWeek.SUNDAY || day == DayOfWeek.SATURDAY;
    }

    @Override
    public String toString() {
        return (getUsername() + ", " + firstname + ", " + lastname);
    }
}
