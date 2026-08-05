package G12;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * This class is for managing the health information of a user.
 */
public class HealthProblem {
    private int id;
    private int user_id;
    private boolean diabetes;
    private boolean asthma;
    private boolean copd;
    private boolean thrombosis;
    private String other;
    private String medicament;
    private String allergies;

    HealthProblem(){}

    /**
     * This constructor loads the health information from the given user.
     * @param user_id for searching  the health information in the database
     * @throws SQLException because an database connection is created.
     */
    HealthProblem(int user_id) throws SQLException{
        DBconnection con = new DBconnection();
        String query = "SELECT * FROM `health_problem` WHERE `user_id` =?";

        PreparedStatement ps = con.getCon().prepareStatement(query);
        ps.setString(1, String.valueOf(user_id));
        ResultSet result = ps.executeQuery();
        result.next();

        setId(result.getInt(1));
        setUser_id(Integer.parseInt(result.getString(2)));
        setDiabetes(result.getBoolean(3));
        setAsthma(result.getBoolean(4));
        setCopd(result.getBoolean(5));
        setThrombosis(result.getBoolean(6));
        setOther(result.getString(7));
        setMedicament(result.getString(8));
        setAllergies(result.getString(9));
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }
    public void setDiabetes(boolean diabetes) {
        this.diabetes = diabetes;
    }
    public void setAsthma(boolean asthma) {
        this.asthma = asthma;
    }
    public void setCopd(boolean copd) {
        this.copd = copd;
    }
    public void setThrombosis(boolean thrombosis) {
        this.thrombosis = thrombosis;
    }
    public void setOther(String other) {
        this.other = other;
    }
    public void setMedicament(String medicament) {
        this.medicament = medicament;
    }
    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public int getId() {
        return id;
    }
    public int getUser_id() {
        return user_id;
    }
    public boolean isDiabetes() {
        return diabetes;
    }
    public boolean isCopd() {
        return copd;
    }
    public boolean isAsthma() {
        return asthma;
    }
    public boolean isThrombosis() {
        return thrombosis;
    }
    public String getOther() {
        return other;
    }
    public String getMedicament() {
        return medicament;
    }
    public String getAllergies() {
        return allergies;
    }

    /**
     * This method saves the new created health information in the database.
     * @return returns a boolean value to let the system know if the insertion was successfully.
     */
    public Boolean insertHealthProblem(){
        DBconnection con = new DBconnection();

        String query = "insert into health_problem(user_id, diabetes, asthma, copd, thrombosis, other, medicaments, allergies)\n" +
                "values(?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = con.getCon().prepareStatement(query);

            ps.setString(1, String.valueOf(user_id));
            ps.setString(2, boolToInt(diabetes));
            ps.setString(3, boolToInt(asthma));
            ps.setString(4, boolToInt(copd));
            ps.setString(5, boolToInt(thrombosis));
            ps.setString(6, other);
            ps.setString(7, medicament);
            ps.setString(8, allergies);

            ps.execute();
            return true;
        } catch (SQLException e){
            return false;
        }
    }

    /**
     * This method is used for updating changes in existing health information and saving the changes in the database.
     * @throws SQLException because a database connection is created.
     */
    public void updateHealthProblem() throws SQLException {
        DBconnection con = new DBconnection();

        String query = "UPDATE health_problem\n" +
                "SET diabetes = ?, asthma = ?, copd = ?, thrombosis = ?, other = ?, medicaments = ?, allergies = ?" +
                "WHERE id = ?;";

        PreparedStatement ps =  con.getCon().prepareStatement(query);

        ps.setString(1, boolToInt(diabetes));
        ps.setString(2, boolToInt(asthma));
        ps.setString(3, boolToInt(copd));
        ps.setString(4, boolToInt(thrombosis));
        ps.setString(5, other);
        ps.setString(6, medicament);
        ps.setString(7, allergies);
        ps.setString(8, String.valueOf(this.id));

        ps.execute();

    }

    public String boolToInt(boolean bool){
        if (bool){
            return "1";
        } else {
            return "0";
        }
    }
}
