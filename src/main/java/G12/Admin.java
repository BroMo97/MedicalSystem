package G12;

import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * This class extends the User class and contains all methods that the Admin should be able to do.
 */
public class Admin extends User{
    /**
     * The constructor of the Admin class sets the attribute admin to the value true.
     */
    public Admin(){
        this.setAdmin(true);
    }

    /**
     * This method is used for creating new doctors and saving them in the database.
     * @param doctor the new created doctor.
     * @return returns a boolean value to let the system know if the creation was successfully.
     */
    public boolean addDoctor(Doctor doctor){
        DBconnection con = new DBconnection();

        doctor.setCoordinates(DistanceChecker.setCoordinates(doctor.getAddress(), doctor.getCity(), doctor.getZip()));
        String query = "INSERT INTO doctors (doctor_type, name, address, city, zip, opening_times, lat, lon)\n" +
                "VALUES(?, ?, ?, ?, ?, ?, ?, ?);";
        try {
            PreparedStatement ps = con.getCon().prepareStatement(query);

            ps.setString(1, doctor.getDoctor_type());
            ps.setString(2, doctor.getName());
            ps.setString(3, doctor.getAddress());
            ps.setString(4, doctor.getCity());
            ps.setString(5, doctor.getZip());
            ps.setString(6, doctor.getOpening_times());
            ps.setString(7, String.valueOf(doctor.getLat()));
            ps.setString(8, String.valueOf(doctor.getLon()));

            ps.execute();
            return true;
        } catch (SQLException e){
            return false;
        }
    }

    /**
     * This method is used for editing existing doctors and saving the changes in the database.
     * @param doctor the selected doctor which is going to be edited.
     * @return returns a boolean value to let the system know if the editing was successfully.
     */
    public boolean editDoctor(Doctor doctor){
        DBconnection con = new DBconnection();

        doctor.setCoordinates((DistanceChecker.setCoordinates(doctor.getAddress(), doctor.getCity(), doctor.getZip())));
        String query = "UPDATE doctors\n" +
                "SET doctor_type = ?, name = ?, address = ?, city = ?, zip = ?, opening_times = ?, lat = ?, lon = ?" +
                "WHERE id = ?;";
        try{
            PreparedStatement ps = con.getCon().prepareStatement(query);

            ps.setString(1, doctor.getDoctor_type());
            ps.setString(2, doctor.getName());
            ps.setString(3, doctor.getAddress());
            ps.setString(4, doctor.getCity());
            ps.setString(5, doctor.getZip());
            ps.setString(6, doctor.getOpening_times());
            ps.setString(7, String.valueOf(doctor.getLat()));
            ps.setString(8, String.valueOf(doctor.getLon()));
            ps.setString(9, String.valueOf(doctor.getId()));

            ps.execute();
            return true;
        } catch (SQLException e){
            return false;
        }
    }

    /**
     * This method is used for deleting existing doctors from the database.
     * @param doctor the selected doctor which is going to be deleted.
     * @return returns a boolean value to let the system know if the deleting was successfully.
     */
    public boolean deleteDoctor(Doctor doctor){
        DBconnection con = new DBconnection();

        String query = "DELETE FROM doctors\n"+
                "WHERE id = ?;";

        try {
            PreparedStatement ps = con.getCon().prepareStatement(query);

            ps.setString(1, String.valueOf(doctor.getId()));

            ps.execute();
            return true;
        } catch (SQLException e){
            return false;
        }
    }

    /**
     * This method is used for editing existing users and saving the changes in the database.
     * @param user the selected user which is going to be edited.
     * @return returns a boolean value to let the system know if the editing was successfully.
     */
    public boolean editUser(NormalUser user){
        DBconnection con = new DBconnection();

        String query = "UPDATE user\n" +
                "SET firstname = ?, lastname = ?, email = ?, birthday = ?, street = ?, zip = ?, city = ?, number = ?, insurance_name = ?, insurance_type = ?, gender = ?" +
                "WHERE id = ?;";

        try{
            PreparedStatement ps = con.getCon().prepareStatement(query);

            ps.setString(1, user.getFirstname());
            ps.setString(2, user.getLastname());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getBirthday());
            ps.setString(5, user.getStreet());
            ps.setString(6, user.getZip());
            ps.setString(7, user.getCity());
            ps.setString(8, user.getNumber());
            ps.setString(9, user.getInsurance_name());
            ps.setString(10, user.getInsurance_type());
            ps.setString(11, user.getGender());
            ps.setString(12, String.valueOf(user.getId()));

            ps.execute();
            user.getHealthProblem().updateHealthProblem();
            return true;
        } catch (SQLException e){
            return false;
        }
    }

    /**
     * This method is used for deleting existing users from the database.
     * @param user the selected user which is going to be deleted.
     * @return returns a boolean value to let the system know if the deleting was successfully.
     */
    public boolean deleteUser(NormalUser user){
        DBconnection con = new DBconnection();
        String query = "DELETE FROM user\n"+
                "WHERE id = ?;";
        try {
            PreparedStatement ps = con.getCon().prepareStatement(query);

            ps.setString(1, String.valueOf(user.getId()));

            ps.execute();
            return true;
        } catch (SQLException e){
            return false;
        }

    }
}
