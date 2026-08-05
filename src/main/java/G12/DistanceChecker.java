package G12;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import static java.lang.Math.cos;
import static java.lang.Math.sin;

/**
 * This class is for calculating coordinates and loading doctors which are in a given radius.
 */
public class DistanceChecker {

    /**
     * This method is used for determining coordinates.
     * @param street the street name and house number.
     * @param city the city name.
     * @param zipcode the zip code of the city.
     * @return returns the coordinates of the given address.
     */
     public static Coordinates setCoordinates (String street, String city, String zipcode)
     {
         Coordinates coordinates = new Coordinates();
         street = street.replace(" ","+");
         street = street.replace(",", "");
         city = city.replace(" ","+");
         city = city.replace(",", "");
         String apiKey = System.getenv("GEOAPIFY_API_KEY");
         String GEOAPIFY_URL = "https://api.geoapify.com/v1/geocode/search" +
         "?text=street=" + street + "&postcode=" + zipcode + "&city=" + city + "&country=Germany" +
         "&apiKey=" + apiKey;

         HttpClient client = HttpClient.newHttpClient();
         HttpRequest request = HttpRequest.newBuilder()
                 .GET()
                 .header("accept", "application/json")
                 .uri(URI.create(GEOAPIFY_URL))
                 .build();

         try
         {
             HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
             JsonNode parent = new ObjectMapper().readTree(response.body());
             coordinates.lat = parent.findValue("lat").asDouble();
             coordinates.lon = parent.findValue("lon").asDouble();
         }
         catch (Exception e)
         {
             System.out.println("http request failed");
         }

         return coordinates;
     }

    /**
     * This method is used to filter the doctors which are in a given radius.
     * @param normalUser to get the coordinates of the user.
     * @param radius the radius in which the doctor should be.
     * @return returns a vector with doctors which are in the given radius.
     */
     public static Vector<Doctor> getDoctoresFilteredByRadius(NormalUser normalUser, String radius) throws SQLException {
         Vector <Doctor> doctors = new Vector<>();

         //for using the formula of orthodomic distance we compute some coefficients sinLat1 cosLat1 and delta
         double delta = Double.parseDouble(radius) / 71.8;
         double sinLat1 = sin(normalUser.getCoordinates().lat);
         double cosLat1 = cos(normalUser.getCoordinates().lat);

         DBconnection con = new DBconnection();

         String query = "SELECT * FROM doctors WHERE (?) > ACOS((?)*SIN(lat)+(?)*COS(lat)*COS(lon-(?)))";
         PreparedStatement ps = con.getCon().prepareStatement(query);
         ps.setString(1, String.valueOf(delta));
         ps.setString(2, String.valueOf(sinLat1));
         ps.setString(3, String.valueOf(cosLat1));
         ps.setString(4, String.valueOf(normalUser.getCoordinates().lon));
         ResultSet result = ps.executeQuery();

         while (result.next()) {
             Doctor doc = new Doctor();
             doc.setId(Integer.parseInt(result.getString(1)));
             doc.setDoctor_type(result.getString(2));
             doc.setName(result.getString(3));
             doc.setAddress(result.getString(4));
             doc.setCity(result.getString(5));
             doc.setZip(result.getString(6));
             doc.setOpening_times(result.getString(7));
             Coordinates coordinates = new Coordinates();
             coordinates.lat = Double.parseDouble(result.getString(8));
             coordinates.lon = Double.parseDouble(result.getString(9));
             doc.setCoordinates(coordinates);

             doctors.add(doc);
         }

         return doctors;
     }
}
