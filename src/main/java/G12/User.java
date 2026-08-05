package G12;

import java.security.NoSuchAlgorithmException;
/**
 * This class is an abstract class for the users of the app, which is divided in the normal user and the admin.
 */

public abstract class User {
    private int id;
    private  String username;
    private  String password;
    private boolean admin;
    private byte salt;

    //getter methods
    public int getId() {
        return id;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public boolean isAdmin() {
        return admin;
    }
    public byte getSalt() {
        return salt;
    }

    //setter methods
    public void setId(int id) {
        this.id = id;
    }
    public void setUsername(String user_id) {
        this.username = user_id;
    }
    public void setPassword(String password) {
        DataEncryptor de = new DataEncryptor();
        try {
            salt = de.createSalt();
            setSalt(salt);
            this.password = de.encryptPass(password, salt);
        } catch (NoSuchAlgorithmException ex) {
            ex.printStackTrace();
        }
    }
    public void setAdmin(boolean admin) {
        this.admin = admin;
    }
    public void setSalt(byte salt) {
        this.salt = salt;
    }
}
