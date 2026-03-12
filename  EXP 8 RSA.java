import java.math.BigInteger;
import java.util.Scanner;

public class RSAExample {

public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

// Step 1: Choose two prime numbers
System.out.print(&quot;Enter prime number p: &quot;);
BigInteger p = sc.nextBigInteger();

System.out.print(&quot;Enter prime number q: &quot;);
BigInteger q = sc.nextBigInteger();

// Step 2: Calculate n and phi
BigInteger n = p.multiply(q);
BigInteger phi = (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));

// Step 3: Choose public key e
System.out.print(&quot;Enter public key e (1 &lt; e &lt; phi and gcd(e,phi)=1): &quot;);
BigInteger e = sc.nextBigInteger();

// Step 4: Calculate private key d
BigInteger d = e.modInverse(phi);

System.out.println(&quot;\nPublic Key (e, n): (&quot; + e + &quot;, &quot; + n + &quot;)&quot;);
System.out.println(&quot;Private Key (d, n): (&quot; + d + &quot;, &quot; + n + &quot;)&quot;);

// Message input
System.out.print(&quot;\nEnter message (number form): &quot;);
BigInteger message = sc.nextBigInteger();

// Encryption: C = M^e mod n
BigInteger cipher = message.modPow(e, n);
System.out.println(&quot;Encrypted message: &quot; + cipher);

// Decryption: M = C^d mod n
BigInteger decrypted = cipher.modPow(d, n);
System.out.println(&quot;Decrypted message: &quot; + decrypted);

sc.close();
}
}