package bank;

//MessageDigest is a class of the java.security package that provides cryptographic hashing functionality, which we implement.

import java.security.MessageDigest; 	

public class HashUtil {

	//hashPin() may give an error if it doesn't get the SHA-256 algorithm — this is considered a checked exception.
	//If we declared throws here, other classes like Login would be mandatory to handle it with try-catch, making things complex.
    public static String hashPin(String pin) {
        try {
        	//getInstance("SHA-256") is a static method of the MessageDigest class that gives an object and tells it to use the SHA-256 algorithm.
            MessageDigest md = MessageDigest.getInstance("SHA-256");	//SHA-256 is a hashing algorithm that always gives a 256-bit (32-byte) fixed-length output,
            
            //getBytes() this convert String into byte[] (byte array)
            //because SHA-256 works on mathematical binary/byte data — it operates directly at the binary level, not the text level
            byte[] hash = md.digest(pin.getBytes());		// digest() needs input in binary, which is why we use getBytes()

            StringBuilder hex = new StringBuilder();
         // for (byte b : hash iterates through the hash array, entering one by one into b
            for (byte b : hash) {
                hex.append(String.format("%02x", b));	//%02x format specifier — 02 means at least two digits in that string; 
                										//if there's only one digit, it adds a 0 at the start.
            }
            return hex.toString();			//converts the StringBuilder (hex) into a String, using toString()

        } catch (Exception e) {						//instead, we handle it inside hashPin() using try-catch, and inside the catch block,
            throw new RuntimeException(e);			// we convert that checked exception into a RuntimeException (unchecked)
        }											//so calling classes aren't forced to handle it
    }
}

/*throws just tells a warning — meaning a possibility that an error may occur in the future, so handle it when the method is called. 
It's always with the method signature line. 

throw tells that this error is happening here — so we create an object with the new keyword and wrap the error/exception, 
which is caught by catch(Exception), and tell to handle this at runtime (unchecked) when the method is called. 
throw is always with the new keyword — it creates an object to wrap the exception.

*/