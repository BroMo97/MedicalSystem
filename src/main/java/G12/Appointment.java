package G12;

/**
 * This class is for the appointment management.
 */
public class Appointment {
    private int id;
    private int user_id;
    private Doctor doctor;
    private String date;
    private String time;
    private String problem;
    private String doctor_type;
    private String reminder;

    public int getId() {
        return id;
    }
    public int getUser_id() {
        return user_id;
    }
    public Doctor getDoctor() {
        return doctor;
    }
    public String getDate() {
        return date;
    }
    public String getTime() {
        return time;
    }
    public String getProblem() {
        return problem;
    }
    public String getDoctor_type() {
        return doctor_type;
    }
    public String getReminder() {
        return reminder;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }
    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }
    public void setDate(String date) {
        this.date = date;
    }
    public void setTime(String time) {
        this.time = time;
    }
    public void setProblem(String problem) {
        this.problem = problem;
    }
    public void setDoctor_type(String doctor_type) {
        this.doctor_type = doctor_type;
    }
    public void setReminder(String reminder) {
        this.reminder = reminder;
    }

    @Override
    public String toString() {
        return (doctor_type + ", " + date + ", " + time);
    }
}
