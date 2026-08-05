package G12;
import java.math.BigInteger;
import java.security.*;

/**
 * This class is used to encrypt the password of the user.
 */
public class DataEncryptor {
    /**
     * This method encrypts the password.
     * @param pass the password which should be encrypted.
     * @param salt the salt which is needed for the encryption
     * @return return the encrypted password.
     */
    public String encryptPass(String pass, byte salt) throws NoSuchAlgorithmException{

        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(salt);
        byte[] messageDigest = md.digest(pass.getBytes());
        BigInteger bigInt = new BigInteger(1,messageDigest);

        return bigInt.toString(16);
    }

    /**
     * This method creates a random salt.
     * @return returns the salt.
     */
    public byte createSalt(){
        byte[] bytes = new byte[150];
        SecureRandom randomNum = new SecureRandom();
        randomNum.nextBytes(bytes);

        return bytes[100];

    }
}