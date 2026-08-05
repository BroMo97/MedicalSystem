package G12;

/**
 * This class is for managing the doctors.
 */
public class Doctor {
    private int id;
    private String doctor_type;
    private String name;
    private String address;
    private String city;
    private String zip;
    private String opening_times;
    private Coordinates coordinates;


    public void setId(int id) {
        this.id = id;
    }
    public void setDoctor_type(String doctor_type) {
        this.doctor_type = doctor_type;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setOpening_times(String opening_times) {
        this.opening_times = opening_times;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public void setZip(String zip) {
        this.zip = zip;
    }
    public void setCoordinates(Coordinates coordinates) {
        this.coordinates = coordinates;
    }


    public int getId() {
        return id;
    }
    public String getDoctor_type() {
        return doctor_type;
    }
    public String getName() {
        return name;
    }
    public String getAddress() {
        return address;
    }
    public String getOpening_times() {
        return opening_times;
    }
    public String getCity() {return city;}
    public String getZip() {return zip;}
    public double getLat() {
        return coordinates.lat;
    }
    public double getLon() {
        return coordinates.lon;
    }

    @Override
    public String toString(){
        return (doctor_type + ", " + name + ", " + address + ", " + city);
    }
}
