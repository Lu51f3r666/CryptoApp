import java.security.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import java.util.Base64;

/**
 * RSAEncryption - RSA Encryption Implementation
 * Asymmetric encryption algorithm - uses public key for encryption and private key for decryption
 * 
 * RSA Encryption Implementation
 * Asymmetric encryption algorithm - uses public key for encryption and private key for decryption
 */
public class RSAEncryption {
    
    private PrivateKey privateKey;
    private PublicKey publicKey;
    
    /**
     * Constructor - Generates key pair
     * Constructor - Generates key pair
     * 
     * @throws Exception If an error occurs
     */
    public RSAEncryption() throws Exception {
        generateKeyPair();
    }

    public RSAEncryption(String publicKeyBase64, String privateKeyBase64) throws Exception {
        if (publicKeyBase64 != null && !publicKeyBase64.isBlank()) {
            this.publicKey = parsePublicKey(publicKeyBase64);
        }
        if (privateKeyBase64 != null && !privateKeyBase64.isBlank()) {
            this.privateKey = parsePrivateKey(privateKeyBase64);
        }
        if (this.publicKey == null && this.privateKey == null) {
            throw new IllegalArgumentException("At least one key must be provided.");
        }
    }
    
    /**
     * Generate key pair (public and private)
     * Generate key pair (public and private)
     * 
     * @throws Exception If an error occurs
     */
    private void generateKeyPair() throws Exception {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048); // Key size
        
        KeyPair pair = keyGen.generateKeyPair();
        this.privateKey = pair.getPrivate();
        this.publicKey = pair.getPublic();
        
        System.out.println("Keys generated successfully!");
    }
    
    /**
     * Encrypt text using RSA
     * Encrypt text using RSA
     * 
     * @param text Text to encrypt
     * @return Encrypted text in Base64
     * @throws Exception If an error occurs
     */
    public String encrypt(String text) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        
        byte[] encryptedBytes = cipher.doFinal(text.getBytes("UTF-8"));
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }
    
    /**
     * Decrypt text using RSA
     * Decrypt text using RSA
     * 
     * @param encryptedText Encrypted text in Base64
     * @return Original text
     * @throws Exception If an error occurs
     */
    public String decrypt(String encryptedText) throws Exception {
        if (privateKey == null) {
            throw new IllegalStateException("Private key is required for decryption.");
        }
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        
        byte[] encryptedBytes = Base64.getDecoder().decode(encryptedText);
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        
        return new String(decryptedBytes, "UTF-8");
    }

    public String getPublicKeyBase64() {
        if (publicKey == null) {
            return null;
        }
        return Base64.getEncoder().encodeToString(publicKey.getEncoded());
    }

    public String getPrivateKeyBase64() {
        if (privateKey == null) {
            return null;
        }
        return Base64.getEncoder().encodeToString(privateKey.getEncoded());
    }
    
    /**
     * Get public key
     * Get public key
     * 
     * @return Public key
     */
    public PublicKey getPublicKey() {
        return publicKey;
    }
    
    /**
     * Get private key
     * Get private key
     * 
     * @return Private key
     */
    public PrivateKey getPrivateKey() {
        return privateKey;
    }

    private static PublicKey parsePublicKey(String base64) throws Exception {
        byte[] decoded = Base64.getDecoder().decode(base64);
        X509EncodedKeySpec spec = new X509EncodedKeySpec(decoded);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return keyFactory.generatePublic(spec);
    }

    private static PrivateKey parsePrivateKey(String base64) throws Exception {
        byte[] decoded = Base64.getDecoder().decode(base64);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(decoded);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return keyFactory.generatePrivate(spec);
    }
    
    /**
     * Demo program
     */
    public static void main(String[] args) {
        System.out.println("=== RSA Encryption Demo ===\n");
        
        try {
            // Create RSA object
            RSAEncryption rsa = new RSAEncryption();
            
            String originalText = "Hello RSA Encryption!";
            System.out.println("Original: " + originalText);
            
            // Encryption
            String encrypted = rsa.encrypt(originalText);
            System.out.println("\nEncrypted:");
            System.out.println(encrypted);
            
            // Decryption
            String decrypted = rsa.decrypt(encrypted);
            System.out.println("\nDecrypted: " + decrypted);
            
            // Another example
            System.out.println("\n--- Another Example ---");
            String text2 = "RSA is asymmetric encryption!";
            System.out.println("Original: " + text2);
            
            String enc2 = rsa.encrypt(text2);
            System.out.println("\nEncrypted:");
            System.out.println(enc2);
            
            String dec2 = rsa.decrypt(enc2);
            System.out.println("\nDecrypted: " + dec2);
            
            // Information about keys
            System.out.println("\n--- Key Information ---");
            System.out.println("Public Key Algorithm: " + rsa.getPublicKey().getAlgorithm());
            System.out.println("Private Key Algorithm: " + rsa.getPrivateKey().getAlgorithm());
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
