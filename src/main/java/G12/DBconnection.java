package G12;

import javax.swing.*;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.util.Objects;
import java.util.Vector;

/**
 * This class is used for creating a connection to the database.
 */
public class DBconnection {
    private Connection con = null;
    private String encpass;
    private byte salt;

    /**
     * The constructor creates the connections to the database by using the credentials for the database.
     */
    DBconnection(){
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        try {
            con = DriverManager.getConnection(url, user, password);
        } catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public Connection getCon() {
        return con;
    }

    /**
     * This method checks if the credentials of the user are correct.
     * @param user_id the username of the user.
     * @param pass the password of the user.
     * @return returns a boolean value. True if the credentials are correct and false if they are not.
     * @throws SQLException because a database connection is created.
     */
    public boolean loginCheck(String user_id, String pass) throws SQLException {
        String query = "SELECT * FROM `user` WHERE `user_id` =?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, user_id);
        ResultSet result = ps.executeQuery();


        if (result.next()){
            if (user_id.equals("Admin")) {
                return result.getString(3).equals(pass);
            } else {
                DataEncryptor passcomp = new DataEncryptor();
                salt = getSalt(user_id);

                try {
                    encpass = passcomp.encryptPass(pass, salt);
                } catch (NoSuchAlgorithmException e) {
                    e.printStackTrace();
                }
            }

            if (!result.getString(3).equals(encpass)){
                JOptionPane.showMessageDialog(null,"Incorrect Password");
            }

            return result.getString(2).equals(user_id) && result.getString(3).equals(encpass);
        } else {
            JOptionPane.showMessageDialog(null,"User does not exist!");
            return false;
        }

    }

    /**
     * This method loads the salt value from the given user.
     * @param user_id the username.
     * @return returns the salt value.
     * @throws SQLException because a database connection is created.
     */
    public byte getSalt(String user_id) throws SQLException{
        String query = "SELECT salt FROM `user` WHERE `user_id` =?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, user_id);
        ResultSet result = ps.executeQuery();
        result.next();
        salt = result.getByte(1);

        return salt;
    }

    /**
     * This method is used to check if the user who wants to login is an Admin or a normal user.
     * @param user_id the Username.
     * @return returns a boolean value. True if the user is an admin and false if not.
     * @throws SQLException because a database connection is created.
     */
    public boolean adminCheck(String user_id) throws SQLException {
        String query = "SELECT * FROM `user` WHERE `user_id` =?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, user_id);
        ResultSet result = ps.executeQuery();

        if (result.next()){
            return Objects.equals(result.getString(15), "1");
        } else {
            return false;
        }
    }

    /**
     * This method is used to load all information of the user, who wants to login, from the database.
     * @param user_id the username.
     * @return returns a instance of NormalUser.
     * @throws SQLException because a database connection is created.
     */
    public User loadUser(String user_id) throws SQLException{
        NormalUser user = new NormalUser();
        String query = "SELECT * FROM `user` WHERE `user_id` =?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, user_id);
        ResultSet result = ps.executeQuery();
        result.next();

        user.setId(Integer.parseInt(result.getString(1)));
        user.setUsername(result.getString(2));
        user.setPassword(result.getString(3));
        user.setGender(result.getString(4));
        user.setFirstname(result.getString(5));
        user.setLastname(result.getString(6));
        user.setEmail(result.getString(7));
        user.setBirthday(result.getString(8));
        user.setStreet(result.getString(9));
        user.setZip(result.getString(10));
        user.setCity(result.getString(11));
        user.setNumber(result.getString(12));
        user.setInsurance_name(result.getString(13));
        user.setInsurance_type(result.getString(14));
        user.setCoordinates(Double.parseDouble(result.getString(16)), Double.parseDouble(result.getString(17)));

        return user;
    }

    /**
     * This method loads all users from the database.
     * @return returns a Vector with all users.
     * @throws SQLException because a database connection is created.
     */
    public Vector<NormalUser> loadAllUsers() throws SQLException{
        Vector<NormalUser> users = new Vector<>();
        String query = "SELECT * FROM user";

        PreparedStatement ps = con.prepareStatement(query);
        ResultSet result = ps.executeQuery();

        while (result.next()){
            NormalUser normalUser = new NormalUser();

            normalUser.setId(result.getInt(1));
            normalUser.setUsername(result.getString(2));
            normalUser.setPassword(result.getString(3));
            normalUser.setGender(result.getString(4));
            normalUser.setFirstname(result.getString(5));
            normalUser.setLastname(result.getString(6));
            normalUser.setEmail(result.getString(7));
            normalUser.setBirthday(result.getString(8));
            normalUser.setStreet(result.getString(9));
            normalUser.setZip(result.getString(10));
            normalUser.setCity(result.getString(11));
            normalUser.setNumber(result.getString(12));
            normalUser.setInsurance_name(result.getString(13));
            normalUser.setInsurance_type(result.getString(14));

            users.add(normalUser);
        }

        return users;
    }

    /**
     * This method loads all doctors from the database.
     * @return returns a Vector with all doctors.
     * @throws SQLException because a database connection is created.
     */
    public Vector<Doctor> loadAllDoctors() throws SQLException{
        Vector<Doctor> doctors = new Vector<>();
        String query = "SELECT * FROM `doctors`";

        PreparedStatement ps = con.prepareStatement(query);
        ResultSet result = ps.executeQuery();

        while (result.next()){
            Doctor doc = new Doctor();
            doc.setId(result.getInt(1));
            doc.setDoctor_type(result.getString(2));
            doc.setName(result.getString(3));
            doc.setAddress(result.getString(4));
            doc.setCity(result.getString(5));
            doc.setZip(result.getString(6));
            doc.setOpening_times(result.getString(7));
            Coordinates coordinatesDoc = new Coordinates();
            coordinatesDoc.lat = Double.parseDouble(result.getString(8));
            coordinatesDoc.lon = Double.parseDouble(result.getString(9));
            doc.setCoordinates(coordinatesDoc);

            doctors.add(doc);
        }

        return doctors;
    }

    /**
     * This method is used to load all information of the doctor.
     * @param doctor_id the doctor id.
     * @return returns a instance of Doctor.
     * @throws SQLException because a database connection is created.
     */
    public Doctor loadDoctor(int doctor_id) throws SQLException{
        Doctor doctor = new Doctor();
        String query = "SELECT * FROM `doctors` WHERE `id` = ?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, String.valueOf(doctor_id));
        ResultSet result = ps.executeQuery();

        while (result.next()) {
            doctor.setId(result.getInt(1));
            doctor.setDoctor_type(result.getString(2));
            doctor.setName(result.getString(3));
            doctor.setAddress(result.getString(4));
            doctor.setCity(result.getString(5));
            doctor.setZip(result.getString(6));
            doctor.setOpening_times(result.getString(7));
            Coordinates coordinates = new Coordinates();
            coordinates.lat = Double.parseDouble(result.getString(8));
            coordinates.lon = Double.parseDouble(result.getString(9));
            doctor.setCoordinates(coordinates);
        }

        return doctor;
    }

    /**
     * This method is used to check if the selected date and time is by a doctor for an appointment is still available.
     * @param doctorId the doctor id.
     * @param date the selected date for the appointment.
     * @return returns a boolean value. True if the appointment is already taken and false if not.
     * @throws SQLException because a database connection is created.
     */
    Vector<String> validateAppointment(String doctorId, String date, Vector <String> schedule) throws SQLException
    {
        String query = "SELECT * FROM `appointments` WHERE `doctor_id` = ? AND `date` = ?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, String.valueOf(doctorId));
        ps.setString(2, String.valueOf(date));
        ResultSet result = ps.executeQuery();

        while (result.next())
        {
            schedule.remove(result.getString(5));
        }

        return schedule;

    }
    }
