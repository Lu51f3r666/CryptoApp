import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

/**
 * AESEncryption - AES Encryption Implementation
 * Advanced Encryption Standard - One of the strongest symmetric encryption algorithms
 * 
 * AES Encryption Implementation
 * Advanced Encryption Standard - One of the strongest symmetric encryption algorithms
 */
public class AESEncryption {
    
    private static final String ALGORITHM = "AES";
    
    /**
     * Encrypt text using AES
     * Encrypt text using AES
     * 
     * @param text Text to encrypt
     * @param key Secret key (must be 16 characters)
     * @return Encrypted text in Base64
     * @throws Exception If an error occurs
     */
    public static String encrypt(String text, String key) throws Exception {
        // Ensure key is 16 characters
        String paddedKey = padKey(key);
        
        // Create AES key
        SecretKeySpec secretKey = new SecretKeySpec(paddedKey.getBytes("UTF-8"), ALGORITHM);
        
        // Create cipher object
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        
        // Encrypt text
        byte[] encryptedBytes = cipher.doFinal(text.getBytes("UTF-8"));
        
        // Convert to Base64 for easy display
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }
    
    /**
     * Decrypt text using AES
     * Decrypt text using AES
     * 
     * @param encryptedText Encrypted text in Base64
     * @param key Secret key (same as used in encryption)
     * @return Original text
     * @throws Exception If an error occurs
     */
    public static String decrypt(String encryptedText, String key) throws Exception {
        // Ensure key is 16 characters
        String paddedKey = padKey(key);
        
        // Create AES key
        SecretKeySpec secretKey = new SecretKeySpec(paddedKey.getBytes("UTF-8"), ALGORITHM);
        
        // Create cipher object
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        
        // Convert from Base64
        byte[] encryptedBytes = Base64.getDecoder().decode(encryptedText);
        
        // Decrypt
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        
        return new String(decryptedBytes, "UTF-8");
    }
    
    /**
     * Pad or trim key to exactly 16 characters
     * Pad or trim key to exactly 16 characters
     * 
     * @param key Original key
     * @return 16-character key
     */
    private static String padKey(String key) {
        if (key.length() >= 16) {
            return key.substring(0, 16);
        } else {
            // Pad with zeros to reach 16 characters
            StringBuilder paddedKey = new StringBuilder(key);
            while (paddedKey.length() < 16) {
                paddedKey.append("0");
            }
            return paddedKey.toString();
        }
    }
    
    /**
     * Demo program
     */
    public static void main(String[] args) {
        System.out.println("=== AES Encryption Demo ===\n");
        
        try {
            String originalText = "Hello World! This is a secret message.";
            String secretKey = "MySecretKey12345";
            
            System.out.println("Original: " + originalText);
            System.out.println("Secret Key: " + secretKey);
            
            String encrypted = encrypt(originalText, secretKey);
            System.out.println("\nEncrypted: " + encrypted);
            
            String decrypted = decrypt(encrypted, secretKey);
            System.out.println("Decrypted: " + decrypted);
            
            // Another example
            System.out.println("\n--- Another Example ---");
            String text2 = "Java Programming!";
            String key2 = "SuperSecret";
            
            System.out.println("Original: " + text2);
            System.out.println("Secret Key: " + key2);
            
            String enc2 = encrypt(text2, key2);
            System.out.println("\nEncrypted: " + enc2);
            
            String dec2 = decrypt(enc2, key2);
            System.out.println("Decrypted: " + dec2);
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
