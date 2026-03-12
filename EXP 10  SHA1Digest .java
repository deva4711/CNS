CNS LAB EXP 10  SHA1Digest 

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import java.util.Scanner;
public class SHA1Digest {

    public static void main(String[] args) {
        try {
// Get user input or use default message
            Scanner sc = new Scanner(System.in);
            System.out.print( & quot;
            Enter the message:
             & quot;
            );
String message = sc.nextLine();
// Create MessageDigest instance for SHA-1
            MessageDigest sha1 = MessageDigest.getInstance( & quot;SHA - 1 & quot;
            );
// Compute hash (message digest)
byte[] messageBytes = message.getBytes();
            byte[] digestBytes = sha1.digest(messageBytes);

// Convert byte array to hexadecimal string
            StringBuilder hexString = new StringBuilder();
            for (byte b : digestBytes) {
                hexString.append(String.format( & quot; % 02x & quot;, b
            
            ));
}
// Output

System.out.println( & quot;
            Message:
             & quot;+message
            );
System.out.println( & quot;SHA - 1 Digest:
             & quot;+hexString.toString() 
        );
} catch (NoSuchAlgorithmException e) {
            System.err.println( & quot;SHA - 1 algorithm not found!&quot;


    
        );
}
}
}
